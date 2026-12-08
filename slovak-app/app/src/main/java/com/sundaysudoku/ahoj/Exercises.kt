package com.sundaysudoku.ahoj

import java.text.Normalizer
import kotlin.random.Random

sealed interface Exercise {
    val item: Item
}

enum class ChoiceKind { SK_TO_VI, VI_TO_SK, LISTEN }

/** Pick one of several options. */
data class Choice(
    override val item: Item,
    val kind: ChoiceKind,
    val options: List<String>,
) : Exercise {
    val answer: String get() = if (kind == ChoiceKind.SK_TO_VI) item.vi else item.sk
}

/** Match Slovak words to their meaning. */
data class Match(val pairs: List<Item>) : Exercise {
    override val item: Item get() = pairs.first()
}

/** Build the Slovak sentence from a word bank. */
data class Build(override val item: Item, val tokens: List<String>) : Exercise

/** Type the Slovak word. */
data class TypeIt(override val item: Item) : Exercise

data class Verdict(val correct: Boolean, val note: String? = null)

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
        is TypeIt -> {
            val given = normalize(answer)
            val expected = normalize(exercise.item.sk)
            when {
                given == expected -> Verdict(true)
                stripDiacritics(given) == stripDiacritics(expected) ->
                    Verdict(true, "Đúng rồi, nhưng chú ý dấu: ${exercise.item.sk}")
                else -> Verdict(false)
            }
        }
    }

    fun correctAnswer(exercise: Exercise): String = when (exercise) {
        is Choice -> exercise.answer
        is Match -> ""
        is Build, is TypeIt -> exercise.item.sk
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
