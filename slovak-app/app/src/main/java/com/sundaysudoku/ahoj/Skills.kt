package com.sundaysudoku.ahoj

/** Authored grammar, reading, listening, writing and speaking lessons for every unit. */
object Skills {
    private val all: Map<String, List<Lesson>> by lazy {
        mapOf(
            "u9" to skillsFamily(),
            "u1" to skillsDay(),
            "u10" to skillsHome(),
            "u11" to skillsFood(),
            "u4" to skillsShopping(),
            "u6" to skillsCity(),
            "u5" to skillsHealth(),
            "u7" to skillsWork(),
            "u2" to skillsPast(),
            "u3" to skillsFuture(),
            "u12" to skillsFreeTime(),
            "u8" to skillsWeather(),
        )
    }

    fun of(unitId: String): List<Lesson> = all[unitId].orEmpty()
}

private const val TRUE = "Pravda (đúng)"
private const val FALSE = "Nepravda (sai)"

fun readTf(passage: String, statement: String, isTrue: Boolean) =
    Quiz("Đọc: câu sau đúng hay sai?", statement, listOf(TRUE, FALSE), if (isTrue) TRUE else FALSE, passage = passage)

fun hearTf(audio: String, statement: String, isTrue: Boolean) =
    Quiz("Nghe: câu sau đúng hay sai?", statement, listOf(TRUE, FALSE), if (isTrue) TRUE else FALSE, audio = audio)

/** The five skill lessons of one unit, in map order. */
fun pack(
    id: String,
    grammarTitle: String,
    grammar: List<Exercise>,
    reading: List<Exercise>,
    listening: List<Exercise>,
    writing: List<Exercise>,
    speaking: List<Exercise>,
): List<Lesson> = listOf(
    Lesson("${id}g", "Ngữ pháp: $grammarTitle", skill = Skill.GRAMMAR, tasks = grammar),
    Lesson("${id}r", "Đọc hiểu", skill = Skill.READING, tasks = reading),
    Lesson("${id}h", "Nghe hiểu", skill = Skill.LISTENING, tasks = listening),
    Lesson("${id}w", "Viết", skill = Skill.WRITING, tasks = writing),
    Lesson("${id}s", "Nói", skill = Skill.SPEAKING, tasks = speaking),
)

const val CHECK_PICTURE_1 = "Mở đầu bằng Na obrázku vidím... hoặc Na obrázku je..."
const val CHECK_PICTURE_2 = "Nói ai đang làm gì, ở đâu"
const val CHECK_PICTURE_3 = "Thêm một câu ý kiến: Myslím si, že... hoặc Páči sa mi..."
const val CHECK_POLITE = "Có chào và cảm ơn, tạm biệt"
const val CHECK_SENTENCES = "Nói được 5–6 câu đơn giản, rõ ràng"
const val CHECK_LENGTH = "Đủ số từ yêu cầu"
const val CHECK_EMAIL = "Có lời chào đầu thư và ký tên cuối thư"
