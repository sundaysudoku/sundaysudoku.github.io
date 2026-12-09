package com.sundaysudoku.ahoj

import java.text.Normalizer
import kotlin.random.Random

sealed interface Exercise {
    /** Slovak text used to track mistakes for review, when the exercise drills one item. */
    val key: String? get() = null

    /** Slovak text read aloud after the answer is checked. */
    val say: String? get() = null

    val points: Int get() = 1
}

enum class ChoiceKind { SK_TO_VI, VI_TO_SK, LISTEN }

/** Pick one of several options. */
data class Choice(
    val item: Item,
    val kind: ChoiceKind,
    val options: List<String>,
) : Exercise {
    override val key: String get() = item.sk
    override val say: String get() = item.sk
    val answer: String get() = if (kind == ChoiceKind.SK_TO_VI) item.vi else item.sk
}

/** Match Slovak words to their meaning. */
data class Match(val pairs: List<Item>) : Exercise

/** Build the Slovak sentence from a word bank. */
data class Build(val item: Item, val tokens: List<String>) : Exercise {
    override val key: String get() = item.sk
    override val say: String get() = item.sk
}

/** Type the Slovak word. */
data class TypeIt(val item: Item) : Exercise {
    override val key: String get() = item.sk
    override val say: String get() = item.sk
}

/** A card to read: grammar explanation or exam advice. */
data class Info(val title: String, val body: String) : Exercise {
    override val points: Int get() = 0
}

/** Multiple choice with an optional reading [passage] or [audio] script read by text-to-speech. */
data class Quiz(
    val instruction: String,
    val prompt: String,
    val options: List<String>,
    val answer: String,
    val passage: String? = null,
    val audio: String? = null,
) : Exercise

/** Type a word or number, optionally after listening to [audio]. */
data class Gap(
    val instruction: String,
    val prompt: String,
    val accepted: List<String>,
    val audio: String? = null,
) : Exercise

/** Say a Slovak sentence aloud. */
data class Speak(val sk: String, val vi: String) : Exercise {
    override val say: String get() = sk
}

enum class OpenKind { WRITE, SPEAK }

/** Free writing or speaking, compared by the learner against a model answer. */
data class Open(
    val kind: OpenKind,
    val prompt: String,
    val model: String,
    val checklist: List<String>,
    val words: IntRange? = null,
    override val points: Int = 1,
) : Exercise

data class Verdict(val correct: Boolean, val note: String? = null, val fraction: Float = if (correct) 1f else 0f)

object Checker {
    fun normalize(text: String): String =
        text.lowercase().replace(Regex("[.,!?]"), " ").trim().replace(Regex("\\s+"), " ")

    fun stripDiacritics(text: String): String =
        Normalizer.normalize(text, Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "")

    fun tokens(sentence: String): List<String> = normalize(sentence).split(" ")

    fun check(exercise: Exercise, answer: String): Verdict = when (exercise) {
        is Choice -> Verdict(answer == exercise.answer)
        is Match -> Verdict(true)
        is Build -> Verdict(normalize(answer) == normalize(exercise.item.sk))
        is TypeIt -> typed(answer, listOf(exercise.item.sk))
        is Info -> Verdict(true)
        is Quiz -> Verdict(answer == exercise.answer)
        is Gap -> typed(answer, exercise.accepted)
        is Speak -> Verdict(answer == "ok")
        is Open -> {
            val fraction = answer.toFloatOrNull() ?: 0f
            Verdict(fraction >= 0.6f, fraction = fraction)
        }
    }

    private fun typed(answer: String, accepted: List<String>): Verdict {
        val given = normalize(answer)
        val exact = accepted.any { normalize(it) == given }
        val close = accepted.firstOrNull { stripDiacritics(normalize(it)) == stripDiacritics(given) }
        return when {
            exact -> Verdict(true)
            close != null -> Verdict(true, "Đúng rồi, nhưng chú ý dấu: $close")
            else -> Verdict(false)
        }
    }

    /** True when speech recognition [heard] something close enough to [expected]. */
    fun spoken(expected: String, heard: List<String>): Boolean {
        val wanted = tokens(stripDiacritics(expected))
        return heard.any { attempt ->
            val got = tokens(stripDiacritics(attempt)).toSet()
            wanted.count { it in got } >= wanted.size * 0.7
        }
    }

    fun correctAnswer(exercise: Exercise): String = when (exercise) {
        is Choice -> exercise.answer
        is Build -> exercise.item.sk
        is TypeIt -> exercise.item.sk
        is Quiz -> exercise.answer
        is Gap -> exercise.accepted.first()
        is Speak -> exercise.sk
        is Match, is Info, is Open -> ""
    }
}

object LessonBuilder {
    /**
     * Builds the exercise queue for [items]. [pool] supplies wrong options
     * (other items from the same unit). Listening exercises need [tts].
     */
    fun build(items: List<Item>, pool: List<Item>, tts: Boolean, random: Random = Random): List<Exercise> {
        val first = items.shuffled(random).map { choice(it, ChoiceKind.SK_TO_VI, items, pool, random) }

        val words = items.filter { !it.sentence }
        val match = if (words.size >= 4) listOf(Match(words.shuffled(random).take(5))) else emptyList()

        val second = items.shuffled(random).mapIndexed { index, item ->
            if (item.sentence) {
                if (tts && index % 3 == 2) choice(item, ChoiceKind.LISTEN, items, pool, random)
                else buildSentence(item, items, random)
            } else {
                when (index % 3) {
                    0 -> choice(item, ChoiceKind.VI_TO_SK, items, pool, random)
                    1 -> if (tts) choice(item, ChoiceKind.LISTEN, items, pool, random)
                    else choice(item, ChoiceKind.VI_TO_SK, items, pool, random)
                    else -> TypeIt(item)
                }
            }
        }
        return first + match + second
    }

    private fun choice(item: Item, kind: ChoiceKind, items: List<Item>, pool: List<Item>, random: Random): Choice {
        fun usable(other: Item) = other.sentence == item.sentence && other.sk != item.sk && other.vi != item.vi
        val wrong = (items.filter(::usable).shuffled(random) + pool.filter(::usable).shuffled(random))
            .distinctBy { it.sk }
            .take(3)
        val options = (wrong + item).map { if (kind == ChoiceKind.SK_TO_VI) it.vi else it.sk }
        return Choice(item, kind, options.distinct().shuffled(random))
    }

    private fun buildSentence(item: Item, items: List<Item>, random: Random): Build {
        val answer = Checker.tokens(item.sk)
        val extra = items.filter { it.sentence && it.sk != item.sk }
            .flatMap { Checker.tokens(it.sk) }
            .distinct()
            .filter { it !in answer }
            .shuffled(random)
            .take(3)
        return Build(item, (answer + extra).shuffled(random))
    }
}

// Short builders that keep the authored course content readable.

fun q(prompt: String, answer: String, vararg wrong: String, instruction: String = "Chọn đáp án đúng") =
    Quiz(instruction, prompt, listOf(answer) + wrong, answer)

fun read(passage: String, prompt: String, answer: String, vararg wrong: String) =
    Quiz("Đọc và trả lời", prompt, listOf(answer) + wrong, answer, passage = passage)

fun sign(notice: String, answer: String, vararg wrong: String) =
    Quiz("Bạn thấy thông báo này ở đâu?", notice, listOf(answer) + wrong, answer)

fun hear(audio: String, prompt: String, answer: String, vararg wrong: String) =
    Quiz("Nghe và trả lời", prompt, listOf(answer) + wrong, answer, audio = audio)

fun react(audio: String, answer: String, vararg wrong: String) =
    Quiz("Nghe và chọn câu đáp phù hợp", "", listOf(answer) + wrong, answer, audio = audio)

fun gap(prompt: String, vararg accepted: String) =
    Gap("Viết dạng đúng của từ trong ngoặc", prompt, accepted.toList())

fun hearGap(audio: String, prompt: String, vararg accepted: String) =
    Gap("Nghe và điền một từ hoặc một số", prompt, accepted.toList(), audio = audio)

fun order(vi: String, sk: String) = Build(Item(sk, vi, sentence = true), Checker.tokens(sk).shuffled())

fun say(sk: String, vi: String) = Speak(sk, vi)

fun write(prompt: String, model: String, vararg checklist: String, words: IntRange, points: Int = 1) =
    Open(OpenKind.WRITE, prompt, model, checklist.toList(), words, points)

fun talk(prompt: String, model: String, vararg checklist: String, points: Int = 1) =
    Open(OpenKind.SPEAK, prompt, model, checklist.toList(), points = points)
