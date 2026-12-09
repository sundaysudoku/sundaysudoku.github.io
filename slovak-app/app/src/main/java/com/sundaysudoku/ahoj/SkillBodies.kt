package com.sundaysudoku.ahoj

import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
private fun Card(text: String, color: Color = Color.White) {
    Text(
        text,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(color)
            .padding(14.dp),
        fontSize = 16.sp,
        lineHeight = 23.sp,
    )
}

@Composable
fun InfoBody(exercise: Info, onAnswer: (String?) -> Unit) {
    LaunchedEffect(Unit) { onAnswer("ok") }
    Instruction(exercise.title)
    Card(exercise.body)
}

/** Plays [script] with text-to-speech. Shows the text once [reveal] is set, or when there is no Slovak voice. */
@Composable
private fun AudioBox(script: String, speaker: Speaker, reveal: Boolean) {
    if (speaker.available) {
        LaunchedEffect(Unit) { speaker.speak(script) }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            SpeakButton({ speaker.speak(script) }, 72)
            Spacer(Modifier.width(14.dp))
            Text("Bấm loa để nghe lại. Trong kỳ thi bạn được nghe hai lần.", fontSize = 14.sp, color = Grey)
        }
        if (reveal) {
            Spacer(Modifier.height(12.dp))
            Card(script, BlueSoft)
        }
    } else {
        Text("Máy chưa có giọng đọc tiếng Slovak, hãy đọc lời thoại:", fontSize = 14.sp, color = Grey)
        Spacer(Modifier.height(6.dp))
        Card(script, BlueSoft)
    }
    Spacer(Modifier.height(16.dp))
}

@Composable
fun QuizBody(
    exercise: Quiz,
    speaker: Speaker,
    locked: Boolean,
    answer: String?,
    onAnswer: (String?) -> Unit,
) {
    val options = remember { exercise.options.shuffled() }
    Instruction(exercise.instruction)
    if (exercise.passage != null) {
        Card(exercise.passage)
        Spacer(Modifier.height(16.dp))
    }
    if (exercise.audio != null) AudioBox(exercise.audio, speaker, reveal = locked)
    if (exercise.prompt.isNotBlank()) {
        Text(exercise.prompt, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Blue)
        Spacer(Modifier.height(16.dp))
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEach { option ->
            OptionCard(
                text = option,
                selected = answer == option,
                enabled = !locked,
                onClick = { onAnswer(option) },
            )
        }
    }
}

/** A text field with a row of Slovak letters that are missing on most keyboards. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SlovakInput(
    field: TextFieldValue,
    onChange: (TextFieldValue) -> Unit,
    enabled: Boolean,
    lines: Int = 1,
) {
    OutlinedTextField(
        value = field,
        onValueChange = onChange,
        enabled = enabled,
        singleLine = lines == 1,
        minLines = lines,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Nhập câu trả lời") },
        keyboardOptions = KeyboardOptions(
            capitalization = if (lines == 1) KeyboardCapitalization.None else KeyboardCapitalization.Sentences,
            autoCorrectEnabled = false,
        ),
    )
    Spacer(Modifier.height(10.dp))
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        SLOVAK_LETTERS.forEach { letter ->
            Surface(
                onClick = {
                    val at = field.selection.end
                    val text = field.text.substring(0, at) + letter + field.text.substring(at)
                    onChange(TextFieldValue(text, TextRange(at + 1)))
                },
                enabled = enabled,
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

@Composable
fun GapBody(exercise: Gap, speaker: Speaker, locked: Boolean, onAnswer: (String?) -> Unit) {
    var field by remember { mutableStateOf(TextFieldValue("")) }
    Instruction(exercise.instruction)
    if (exercise.audio != null) AudioBox(exercise.audio, speaker, reveal = locked)
    Text(exercise.prompt, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Blue)
    Spacer(Modifier.height(16.dp))
    SlovakInput(
        field = field,
        onChange = {
            field = it
            onAnswer(it.text.ifBlank { null })
        },
        enabled = !locked,
    )
}

@Composable
fun SpeakBody(
    exercise: Speak,
    speaker: Speaker,
    locked: Boolean,
    answer: String?,
    onAnswer: (String?) -> Unit,
) {
    var heard by remember { mutableStateOf<String?>(null) }
    var noRecognizer by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val attempts = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS).orEmpty()
        if (attempts.isNotEmpty()) {
            heard = attempts.first()
            onAnswer(if (Checker.spoken(exercise.sk, attempts)) "ok" else "no")
        }
    }

    Instruction("Nói to câu sau")
    Prompt(exercise.sk, if (speaker.available) ({ speaker.speak(exercise.sk) }) else null)
    Text(exercise.vi, fontSize = 16.sp, color = Grey)
    Spacer(Modifier.height(24.dp))

    if (!noRecognizer) {
        BigButton(
            text = "🎤 Bấm để nói",
            enabled = !locked,
            color = Amber,
            onClick = {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE, "sk-SK")
                    .putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
                    .putExtra(RecognizerIntent.EXTRA_PROMPT, exercise.sk)
                try {
                    launcher.launch(intent)
                } catch (e: ActivityNotFoundException) {
                    noRecognizer = true
                }
            },
        )
        Spacer(Modifier.height(12.dp))
    } else {
        Text("Máy không có nhận dạng giọng nói. Hãy tự đánh giá bên dưới.", fontSize = 14.sp, color = Grey)
        Spacer(Modifier.height(12.dp))
    }
    heard?.let {
        Card("Máy nghe được: $it", BlueSoft)
        Spacer(Modifier.height(12.dp))
    }
    Text("Hoặc tự đánh giá:", fontSize = 14.sp, color = Grey)
    Spacer(Modifier.height(8.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        OptionCard("Tôi nói được", answer == "ok", { onAnswer("ok") }, Modifier.weight(1f), enabled = !locked)
        OptionCard("Chưa nói được", answer == "no", { onAnswer("no") }, Modifier.weight(1f), enabled = !locked)
    }
}

@Composable
fun OpenBody(exercise: Open, speaker: Speaker, answer: String?, onAnswer: (String?) -> Unit) {
    var field by remember { mutableStateOf(TextFieldValue("")) }
    var revealed by remember { mutableStateOf(false) }
    val writing = exercise.kind == OpenKind.WRITE

    Instruction(if (writing) "Viết" else "Nói")
    Card(exercise.prompt)
    Spacer(Modifier.height(16.dp))

    if (writing) {
        SlovakInput(field = field, onChange = { field = it }, enabled = !revealed, lines = 5)
        val count = field.text.trim().split(Regex("\\s+")).count { it.isNotBlank() }
        val target = exercise.words?.let { " (yêu cầu ${it.first}–${it.last} từ)" }.orEmpty()
        Spacer(Modifier.height(6.dp))
        Text("Số từ: $count$target", fontSize = 13.sp, color = Grey)
    } else {
        Text(
            "Hãy nói to câu trả lời của bạn bằng tiếng Slovak, như đang ở phòng thi. Sau đó xem bài mẫu.",
            fontSize = 15.sp,
            color = Grey,
        )
    }
    Spacer(Modifier.height(16.dp))

    if (!revealed) {
        BigButton("Xem bài mẫu và tự chấm", onClick = { revealed = true }, color = Amber)
    } else {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Bài mẫu", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(10.dp))
            if (speaker.available) SpeakButton({ speaker.speak(exercise.model) }, 36)
        }
        Spacer(Modifier.height(8.dp))
        Card(exercise.model, GreenSoft)
        Spacer(Modifier.height(12.dp))
        Text("Bài của bạn cần có:", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        exercise.checklist.forEach { Text("• $it", fontSize = 15.sp, modifier = Modifier.padding(top = 4.dp)) }
        Spacer(Modifier.height(14.dp))
        Text("Tự chấm bài của bạn:", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OptionCard("Đạt đủ các ý, ít lỗi", answer == "1.0", { onAnswer("1.0") })
            OptionCard("Đạt phần lớn, còn lỗi", answer == "0.7", { onAnswer("0.7") })
            OptionCard("Thiếu nhiều ý hoặc chưa làm được", answer == "0.3", { onAnswer("0.3") })
        }
    }
}
