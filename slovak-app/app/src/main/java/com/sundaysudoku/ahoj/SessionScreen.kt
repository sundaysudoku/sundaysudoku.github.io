package com.sundaysudoku.ahoj

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val SLOVAK_LETTERS = "áäčďéíĺľňóôŕšťúýž"

/**
 * One lesson or review run. [hearts] null means mistakes cost nothing.
 * [onFinish] gets the earned XP and the Slovak text of items answered wrong and right.
 */
@Composable
fun SessionScreen(
    title: String,
    items: List<Item>,
    pool: List<Item>,
    speaker: Speaker,
    hearts: Int?,
    progress: Progress,
    onFinish: (earnedXp: Int, wrong: Set<String>, right: Set<String>) -> Unit,
    onClose: () -> Unit,
) {
    val queue = remember { mutableStateListOf<Exercise>().apply { addAll(LessonBuilder.build(items, pool, speaker.available)) } }
    val total = remember { queue.size }
    var position by remember { mutableIntStateOf(0) }
    var solved by remember { mutableIntStateOf(0) }
    var heartsLeft by remember { mutableIntStateOf(hearts ?: 0) }
    var answer by remember { mutableStateOf<String?>(null) }
    var verdict by remember { mutableStateOf<Verdict?>(null) }
    val wrong = remember { mutableStateListOf<String>() }
    val right = remember { mutableStateListOf<String>() }
    var earned by remember { mutableStateOf<Int?>(null) }
    var askQuit by remember { mutableStateOf(false) }

    val failed = hearts != null && heartsLeft <= 0 && verdict == null
    val finished = position >= queue.size

    LaunchedEffect(finished) {
        if (finished && earned == null) {
            val xp = if (hearts == null) 5 else if (wrong.isEmpty()) 15 else 10
            earned = xp
            onFinish(xp, wrong.toSet(), right.toSet())
        }
    }

    BackHandler { if (finished || failed) onClose() else askQuit = true }

    if (askQuit) {
        AlertDialog(
            onDismissRequest = { askQuit = false },
            title = { Text("Thoát bài học?") },
            text = { Text("Tiến độ của bài này sẽ không được lưu.") },
            confirmButton = { TextButton(onClick = onClose) { Text("Thoát") } },
            dismissButton = { TextButton(onClick = { askQuit = false }) { Text("Học tiếp") } },
        )
    }

    when {
        failed -> EndScreen(
            emoji = "💔",
            headline = "Hết tim rồi",
            lines = listOf("Đừng nản, hãy thử lại bài \"$title\" nhé."),
            onClose = onClose,
        )

        finished -> EndScreen(
            emoji = "🎉",
            headline = "Hoàn thành!",
            lines = listOf(
                "+${earned ?: 0} XP",
                "Chuỗi ngày học: ${progress.streakOn(today())} ngày",
                if (wrong.isEmpty()) "Không sai câu nào. Výborne!" else "Cần ôn thêm ${wrong.distinct().size} mục.",
            ),
            onClose = onClose,
        )

        else -> {
            val exercise = queue[position]
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextButton(onClick = { askQuit = true }) { Text("✕", fontSize = 20.sp, color = Grey) }
                    LinearProgressIndicator(
                        progress = { solved.toFloat() / total },
                        modifier = Modifier
                            .weight(1f)
                            .height(12.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = Green,
                        trackColor = GreySoft,
                    )
                    if (hearts != null) {
                        Spacer(Modifier.width(12.dp))
                        Text("❤️ $heartsLeft", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Red)
                    }
                    Spacer(Modifier.width(8.dp))
                }

                Column(
                    Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    key(position) {
                        ExerciseBody(
                            exercise = exercise,
                            speaker = speaker,
                            locked = verdict != null,
                            answer = answer,
                            onAnswer = { answer = it },
                            onSlip = { if (it !in wrong) wrong.add(it) },
                        )
                    }
                }

                Feedback(verdict, Checker.correctAnswer(exercise))

                BigButton(
                    text = if (verdict == null) "Kiểm tra" else "Tiếp tục",
                    enabled = answer != null,
                    color = when (verdict?.correct) {
                        null -> Blue
                        true -> Green
                        false -> Red
                    },
                    modifier = Modifier.padding(20.dp),
                    onClick = {
                        val current = verdict
                        if (current == null) {
                            val result = Checker.check(exercise, answer.orEmpty())
                            verdict = result
                            if (result.correct) {
                                solved++
                                if (exercise !is Match) right.add(exercise.item.sk)
                            } else {
                                if (exercise.item.sk !in wrong) wrong.add(exercise.item.sk)
                                if (hearts != null) heartsLeft--
                                queue.add(exercise)
                            }
                            if (exercise !is Match) speaker.speak(exercise.item.sk)
                        } else {
                            verdict = null
                            answer = null
                            position++
                        }
                    },
                )
            }
        }
    }
}

@Composable
private fun Feedback(verdict: Verdict?, correctAnswer: String) {
    if (verdict == null) return
    Column(
        Modifier
            .fillMaxWidth()
            .background(if (verdict.correct) GreenSoft else RedSoft)
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Text(
            if (verdict.correct) "Chính xác!" else "Chưa đúng",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = if (verdict.correct) Green else Red,
        )
        val detail = verdict.note ?: if (!verdict.correct) "Đáp án đúng: $correctAnswer" else null
        if (detail != null) Text(detail, fontSize = 15.sp)
    }
}

@Composable
private fun EndScreen(emoji: String, headline: String, lines: List<String>, onClose: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))
        Text(emoji, fontSize = 72.sp)
        Spacer(Modifier.height(12.dp))
        Text(headline, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Blue)
        Spacer(Modifier.height(16.dp))
        lines.forEach {
            Text(it, fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 3.dp))
        }
        Spacer(Modifier.weight(1f))
        BigButton("Về bản đồ", onClick = onClose)
    }
}

@Composable
private fun ExerciseBody(
    exercise: Exercise,
    speaker: Speaker,
    locked: Boolean,
    answer: String?,
    onAnswer: (String?) -> Unit,
    onSlip: (String) -> Unit,
) {
    when (exercise) {
        is Choice -> ChoiceBody(exercise, speaker, locked, answer, onAnswer)
        is Match -> MatchBody(exercise, speaker, onAnswer, onSlip)
        is Build -> BuildBody(exercise, locked, onAnswer)
        is TypeIt -> TypeBody(exercise, locked, onAnswer)
    }
}

@Composable
private fun Instruction(text: String) {
    Text(text, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(16.dp))
}

@Composable
private fun Prompt(text: String, onSpeak: (() -> Unit)? = null) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (onSpeak != null) {
            SpeakButton(onSpeak, 48)
            Spacer(Modifier.width(12.dp))
        }
        Text(text, fontSize = 24.sp, fontWeight = FontWeight.Medium, color = Blue)
    }
    Spacer(Modifier.height(24.dp))
}

@Composable
private fun SpeakButton(onClick: () -> Unit, size: Int) {
    Surface(onClick = onClick, shape = CircleShape, color = Blue, modifier = Modifier.size(size.dp)) {
        Box(contentAlignment = Alignment.Center) { Text("🔊", fontSize = (size / 2.4).sp) }
    }
}

@Composable
private fun OptionCard(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    done: Boolean = false,
) {
    Surface(
        onClick = onClick,
        enabled = enabled && !done,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp),
        shape = RoundedCornerShape(14.dp),
        color = when {
            done -> GreenSoft
            selected -> BlueSoft
            else -> Color.White
        },
        border = BorderStroke(
            2.dp,
            when {
                done -> Green
                selected -> Blue
                else -> GreySoft
            }
        ),
    ) {
        Box(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), contentAlignment = Alignment.Center) {
            Text(text, fontSize = 17.sp, textAlign = TextAlign.Center, color = if (done) Grey else Ink)
        }
    }
}

@Composable
private fun ChoiceBody(
    exercise: Choice,
    speaker: Speaker,
    locked: Boolean,
    answer: String?,
    onAnswer: (String?) -> Unit,
) {
    val speakItem = { speaker.speak(exercise.item.sk) }
    when (exercise.kind) {
        ChoiceKind.SK_TO_VI -> {
            Instruction("Chọn nghĩa đúng")
            Prompt(exercise.item.sk, if (speaker.available) speakItem else null)
            LaunchedEffect(Unit) { speakItem() }
        }

        ChoiceKind.VI_TO_SK -> {
            Instruction("Tiếng Slovak nói thế nào?")
            Prompt(exercise.item.vi)
        }

        ChoiceKind.LISTEN -> {
            Instruction("Nghe và chọn đúng")
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { SpeakButton(speakItem, 96) }
            Spacer(Modifier.height(24.dp))
            LaunchedEffect(Unit) { speakItem() }
        }
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        exercise.options.forEach { option ->
            OptionCard(
                text = option,
                selected = answer == option,
                enabled = !locked,
                onClick = {
                    onAnswer(option)
                    if (exercise.kind == ChoiceKind.VI_TO_SK) speaker.speak(option)
                },
            )
        }
    }
}

@Composable
private fun MatchBody(
    exercise: Match,
    speaker: Speaker,
    onAnswer: (String?) -> Unit,
    onSlip: (String) -> Unit,
) {
    val left = remember { exercise.pairs.shuffled() }
    val rightSide = remember { exercise.pairs.shuffled() }
    val matched = remember { mutableStateListOf<String>() }
    var pickedSk by remember { mutableStateOf<String?>(null) }
    var pickedVi by remember { mutableStateOf<String?>(null) }

    fun resolve() {
        val sk = pickedSk ?: return
        val vi = pickedVi ?: return
        val pair = exercise.pairs.first { it.sk == sk }
        if (pair.vi == vi) {
            matched.add(sk)
            if (matched.size == exercise.pairs.size) onAnswer("done")
        } else {
            onSlip(sk)
        }
        pickedSk = null
        pickedVi = null
    }

    Instruction("Ghép từ với nghĩa")
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            left.forEach { item ->
                OptionCard(
                    text = item.sk,
                    selected = pickedSk == item.sk,
                    done = item.sk in matched,
                    onClick = {
                        pickedSk = item.sk
                        speaker.speak(item.sk)
                        resolve()
                    },
                )
            }
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            rightSide.forEach { item ->
                OptionCard(
                    text = item.vi,
                    selected = pickedVi == item.vi,
                    done = item.sk in matched,
                    onClick = {
                        pickedVi = item.vi
                        resolve()
                    },
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BuildBody(exercise: Build, locked: Boolean, onAnswer: (String?) -> Unit) {
    // Indices into exercise.tokens, in the order the learner tapped them.
    val chosen = remember { mutableStateListOf<Int>() }

    fun publish() {
        onAnswer(if (chosen.isEmpty()) null else chosen.joinToString(" ") { exercise.tokens[it] })
    }

    Instruction("Dịch sang tiếng Slovak")
    Prompt(exercise.item.vi)

    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        chosen.forEach { index ->
            Token(exercise.tokens[index], enabled = !locked, faded = false) {
                chosen.remove(index)
                publish()
            }
        }
    }
    Spacer(Modifier.height(24.dp))
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        exercise.tokens.forEachIndexed { index, token ->
            val used = index in chosen
            Token(token, enabled = !locked && !used, faded = used) {
                chosen.add(index)
                publish()
            }
        }
    }
}

@Composable
private fun Token(text: String, enabled: Boolean, faded: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        color = if (faded) GreySoft else Color.White,
        border = BorderStroke(2.dp, GreySoft),
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            fontSize = 17.sp,
            color = if (faded) GreySoft else Ink,
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TypeBody(exercise: TypeIt, locked: Boolean, onAnswer: (String?) -> Unit) {
    var field by remember { mutableStateOf(TextFieldValue("")) }
    Instruction("Gõ bằng tiếng Slovak")
    Prompt(exercise.item.vi)
    OutlinedTextField(
        value = field,
        onValueChange = {
            field = it
            onAnswer(it.text.ifBlank { null })
        },
        enabled = !locked,
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Nhập câu trả lời") },
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.None,
            autoCorrectEnabled = false,
            imeAction = ImeAction.Done,
        ),
    )
    Spacer(Modifier.height(12.dp))
    Text("Chữ có dấu:", fontSize = 13.sp, color = Grey)
    Spacer(Modifier.height(6.dp))
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        SLOVAK_LETTERS.forEach { letter ->
            Surface(
                onClick = {
                    val at = field.selection.end
                    val newText = field.text.substring(0, at) + letter + field.text.substring(at)
                    field = TextFieldValue(newText, TextRange(at + 1))
                    onAnswer(newText)
                },
                enabled = !locked,
                shape = RoundedCornerShape(8.dp),
                color = Color.White,
                border = BorderStroke(1.dp, GreySoft),
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) { Text(letter.toString(), fontSize = 18.sp) }
            }
        }
    }
}
