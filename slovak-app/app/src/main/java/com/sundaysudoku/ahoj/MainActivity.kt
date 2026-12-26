package com.sundaysudoku.ahoj

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Blue = Color(0xFF1E5AA8)
val BlueSoft = Color(0xFFDCE8F7)
val Amber = Color(0xFFF2A93B)
val Green = Color(0xFF2E9E5B)
val GreenSoft = Color(0xFFDDF3E5)
val Red = Color(0xFFD64545)
val RedSoft = Color(0xFFFBE0E0)
val Paper = Color(0xFFF7F4EE)
val Ink = Color(0xFF22262E)
val Grey = Color(0xFFB8B8B8)
val GreySoft = Color(0xFFE6E3DC)

private val AhojColors = lightColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    secondary = Amber,
    background = Paper,
    surface = Color.White,
    onBackground = Ink,
    onSurface = Ink,
    error = Red,
)

class MainActivity : ComponentActivity() {
    private lateinit var speaker: Speaker

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        speaker = Speaker(this)
        val store = ProgressStore(this)
        setContent {
            MaterialTheme(colorScheme = AhojColors) {
                Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
                    Box(Modifier.safeDrawingPadding()) {
                        App(store, speaker)
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        speaker.shutdown()
        super.onDestroy()
    }
}

const val PASS_PERCENT = 70

private enum class Kind { LESSON, REVIEW, EXAM }

/** What is on screen: the map, or a run of exercises. */
private sealed interface Screen {
    data object Home : Screen
    data class Run(val kind: Kind, val lessonId: String? = null) : Screen
}

private class Plan(
    val title: String,
    val exercises: List<Exercise>,
    val hearts: Int? = null,
    val scored: Boolean = false,
    val sections: List<String>? = null,
)

private fun plan(run: Screen.Run, progress: Progress, tts: Boolean): Plan {
    val everything = Course.lessons.flatMap { it.items }
    return when (run.kind) {
        Kind.REVIEW -> Plan("Ôn tập", LessonBuilder.build(progress.reviewItems(), everything, tts))
        Kind.EXAM -> Plan("Đề thi thử A2", MockExam.exercises, scored = true, sections = MockExam.sections)
        Kind.LESSON -> {
            val lesson = Course.lesson(run.lessonId!!)
            val unit = Course.unitOf(lesson.id)
            when (lesson.skill) {
                Skill.VOCAB -> Plan(lesson.title, LessonBuilder.build(lesson.items, unit.allItems, tts), hearts = 5)
                Skill.TEST -> Plan("${lesson.title}: ${unit.title}", Course.unitTest(unit), scored = true)
                else -> Plan(lesson.title, lesson.tasks)
            }
        }
    }
}

private fun points(value: Float): String =
    if (value == value.toInt().toFloat()) value.toInt().toString() else String.format("%.1f", value)

@Composable
fun App(store: ProgressStore, speaker: Speaker) {
    var progress by remember { mutableStateOf(store.load()) }
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }

    when (val current = screen) {
        Screen.Home -> HomeScreen(
            progress = progress,
            speakerMissing = speaker.checked && !speaker.available,
            onLesson = { screen = Screen.Run(Kind.LESSON, it) },
            onReview = { screen = Screen.Run(Kind.REVIEW) },
            onExam = { screen = Screen.Run(Kind.EXAM) },
        )

        is Screen.Run -> {
            val plan = remember(current) { plan(current, progress, speaker.available) }
            SessionScreen(
                title = plan.title,
                exercises = plan.exercises,
                speaker = speaker,
                hearts = plan.hearts,
                exam = plan.scored,
                sections = plan.sections,
                onFinish = { result ->
                    val passed = !plan.scored || result.percent >= PASS_PERCENT
                    val xp = when {
                        current.kind == Kind.EXAM -> if (passed) 50 else 10
                        current.kind == Kind.REVIEW -> 5
                        plan.scored -> if (passed) 20 else 5
                        result.wrong.isEmpty() -> 15
                        else -> 10
                    }
                    var updated = progress.finish(
                        lessonId = if (passed) current.lessonId else null,
                        earnedXp = xp,
                        wrong = result.wrong,
                        right = result.right,
                        today = today(),
                    )
                    if (current.kind == Kind.EXAM) {
                        updated = updated.copy(examBest = maxOf(updated.examBest, result.percent))
                    }
                    progress = updated
                    store.save(updated)
                    buildList {
                        if (plan.scored) {
                            add("Điểm: ${result.percent}%")
                            add(if (passed) "Đạt (cần $PASS_PERCENT%)" else "Chưa đạt, cần $PASS_PERCENT%")
                            result.sections.forEach { add("${it.name}: ${points(it.earned)}/${it.total}") }
                        }
                        add("+$xp XP")
                        add("Chuỗi ngày học: ${updated.streakOn(today())} ngày")
                        if (!plan.scored && result.wrong.isNotEmpty()) add("Cần ôn thêm ${result.wrong.size} mục.")
                    }
                },
                onClose = { screen = Screen.Home },
            )
        }
    }
}

@Composable
private fun HomeScreen(
    progress: Progress,
    speakerMissing: Boolean,
    onLesson: (String) -> Unit,
    onReview: () -> Unit,
    onExam: () -> Unit,
) {
    val today = today()
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("Ahoj!", fontSize = 26.sp, fontWeight = FontWeight.Black, color = Blue)
            Spacer(Modifier.weight(1f))
            Stat("🔥", progress.streakOn(today).toString())
            Spacer(Modifier.width(16.dp))
            Stat("⭐", progress.xp.toString())
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item { DailyGoal(progress.xpOn(today)) }
            item { ExamCard(progress.examBest, onExam) }
            if (speakerMissing) {
                item {
                    Note(
                        "Máy chưa có giọng đọc tiếng Slovak nên bài nghe tạm ẩn. Vào Cài đặt > Hệ thống > " +
                            "Ngôn ngữ > Chuyển văn bản thành giọng nói và tải giọng Slovak để bật lại."
                    )
                }
            }
            Course.units.forEachIndexed { unitIndex, unit ->
                item(key = unit.id) { UnitHeader(unitIndex + 1, unit) }
                unit.path.forEachIndexed { lessonIndex, lesson ->
                    item(key = lesson.id) {
                        LessonNode(
                            lesson = lesson,
                            done = lesson.id in progress.completed,
                            unlocked = progress.isUnlocked(lesson.id),
                            shift = listOf(-60, 0, 60, 0)[lessonIndex % 4],
                            onClick = { onLesson(lesson.id) },
                        )
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }

        Button(
            onClick = onReview,
            enabled = progress.reviewItems(1).isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Amber, contentColor = Ink),
        ) {
            Text("Ôn tập từ hay sai", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun Stat(icon: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(icon, fontSize = 20.sp)
        Spacer(Modifier.width(4.dp))
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun DailyGoal(xpToday: Int) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row {
            Text("Mục tiêu hôm nay", fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Text("${minOf(xpToday, DAILY_GOAL_XP)}/$DAILY_GOAL_XP XP", color = Blue, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = { (xpToday.toFloat() / DAILY_GOAL_XP).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color = Amber,
            trackColor = GreySoft,
        )
    }
}

@Composable
private fun ExamCard(best: Int, onExam: () -> Unit) {
    Column(
        Modifier
            .padding(top = 12.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Text("🎓  Đề thi thử A2", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(
            "Đọc và ngữ pháp, nghe, viết, nói theo cấu trúc đề mẫu. Cần $PASS_PERCENT% để đạt." +
                if (best > 0) " Điểm cao nhất của bạn: $best%." else "",
            fontSize = 14.sp,
        )
        Spacer(Modifier.height(10.dp))
        BigButton("Làm đề thi thử", onClick = onExam)
    }
}

@Composable
private fun Note(text: String) {
    Text(
        text,
        modifier = Modifier
            .padding(top = 12.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(BlueSoft)
            .padding(12.dp),
        fontSize = 14.sp,
    )
}

@Composable
private fun UnitHeader(number: Int, unit: CourseUnit) {
    Column(
        Modifier
            .padding(top = 20.dp, bottom = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Blue)
            .padding(16.dp)
    ) {
        Text("CHẶNG $number", color = Color.White.copy(alpha = 0.75f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text("${unit.emoji}  ${unit.title}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(unit.tip, color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
    }
}

@Composable
private fun LessonNode(lesson: Lesson, done: Boolean, unlocked: Boolean, shift: Int, onClick: () -> Unit) {
    val color = when {
        done -> Amber
        unlocked -> Blue
        else -> Grey
    }
    Column(
        modifier = Modifier
            .padding(vertical = 8.dp)
            .offset(x = shift.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(
            onClick = onClick,
            enabled = unlocked,
            modifier = Modifier.size(72.dp),
            shape = CircleShape,
            color = color,
            shadowElevation = if (unlocked) 4.dp else 0.dp,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = when {
                        done -> "✓"
                        unlocked -> lesson.skill.icon
                        else -> "🔒"
                    },
                    fontSize = 26.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            lesson.title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (unlocked) Ink else Grey,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun BigButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    color: Color = Blue,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White),
    ) {
        Text(text, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}
