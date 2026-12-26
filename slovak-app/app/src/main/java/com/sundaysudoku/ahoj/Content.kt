package com.sundaysudoku.ahoj

import kotlin.random.Random

/** One thing to learn: a Slovak word or sentence and its Vietnamese meaning. */
data class Item(val sk: String, val vi: String, val sentence: Boolean = false)

enum class Skill(val icon: String) {
    VOCAB("📖"), GRAMMAR("🧩"), READING("👓"), LISTENING("🎧"), WRITING("✍️"), SPEAKING("🗣️"), TEST("🏁")
}

/** A vocabulary lesson is generated from [items]; every other skill runs its authored [tasks]. */
data class Lesson(
    val id: String,
    val title: String,
    val items: List<Item> = emptyList(),
    val skill: Skill = Skill.VOCAB,
    val tasks: List<Exercise> = emptyList(),
)

data class CourseUnit(
    val id: String,
    val title: String,
    val tip: String,
    val emoji: String,
    val lessons: List<Lesson>,
    val skills: List<Lesson> = Skills.of(id),
) {
    val allItems: List<Item> get() = lessons.flatMap { it.items }

    /** Everything on the map for this unit, in order, ending with the unit test. */
    val path: List<Lesson> = lessons + skills + Lesson("${id}test", "Kiểm tra cuối chặng", skill = Skill.TEST)
}

private fun w(sk: String, vi: String) = Item(sk, vi)
private fun s(sk: String, vi: String) = Item(sk, vi, sentence = true)

/** The course targets CEFR level A2. */
object Course {
    private val all: List<CourseUnit> = listOf(
        CourseUnit(
            id = "u1", title = "Một ngày của tôi", emoji = "🌅",
            tip = "Thì hiện tại, ngôi \"tôi\" kết thúc bằng -m: vstávať → vstávam, pracovať → pracujem. Phủ định thêm ne- phía trước: nepijem.",
            lessons = listOf(
                Lesson(
                    "u1l1", "Hoạt động hằng ngày", listOf(
                        w("vstávať", "thức dậy"),
                        w("raňajkovať", "ăn sáng"),
                        w("pracovať", "làm việc"),
                        w("obedovať", "ăn trưa"),
                        w("nakupovať", "mua sắm"),
                        w("variť", "nấu ăn"),
                        w("oddychovať", "nghỉ ngơi"),
                    )
                ),
                Lesson(
                    "u1l2", "Mức độ thường xuyên", listOf(
                        w("vždy", "luôn luôn"),
                        w("často", "thường xuyên"),
                        w("niekedy", "thỉnh thoảng"),
                        w("zriedka", "hiếm khi"),
                        w("nikdy", "không bao giờ"),
                        w("zvyčajne", "thường thì"),
                        w("každý deň", "mỗi ngày"),
                    )
                ),
                Lesson(
                    "u1l3", "Kể về một ngày", listOf(
                        s("Vstávam o siedmej.", "Tôi thức dậy lúc bảy giờ."),
                        s("Raňajkujem doma.", "Tôi ăn sáng ở nhà."),
                        s("Do práce chodím autobusom.", "Tôi đi làm bằng xe buýt."),
                        s("Večer varím večeru.", "Buổi tối tôi nấu bữa tối."),
                        s("Cez víkend oddychujem.", "Cuối tuần tôi nghỉ ngơi."),
                        s("Nikdy nepijem kávu večer.", "Tôi không bao giờ uống cà phê buổi tối."),
                        s("Čo robíš cez víkend?", "Cuối tuần bạn làm gì?"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u2", title = "Thì quá khứ", emoji = "⏪",
            tip = "Quá khứ: bỏ -ť, thêm -l (nam) hoặc -la (nữ), kèm som/si: \"pracoval som\" (nam), \"pracovala som\" (nữ). Các câu mẫu dùng dạng nam.",
            lessons = listOf(
                Lesson(
                    "u2l1", "Từ chỉ thời gian", listOf(
                        w("včera", "hôm qua"),
                        w("minulý týždeň", "tuần trước"),
                        w("minulý rok", "năm ngoái"),
                        w("predtým", "trước đây"),
                        w("potom", "sau đó"),
                        w("už", "đã, rồi"),
                        w("ešte", "vẫn còn"),
                    )
                ),
                Lesson(
                    "u2l2", "Hôm qua tôi đã...", listOf(
                        s("Bol som doma.", "Tôi đã ở nhà."),
                        s("Včera som pracoval.", "Hôm qua tôi đã làm việc."),
                        s("Kúpil som chlieb.", "Tôi đã mua bánh mì."),
                        s("Videl som dobrý film.", "Tôi đã xem một bộ phim hay."),
                        s("Čo si robil včera?", "Hôm qua bạn đã làm gì?"),
                        s("Boli sme v reštaurácii.", "Chúng tôi đã ở nhà hàng."),
                        s("Ešte som neraňajkoval.", "Tôi chưa ăn sáng."),
                    )
                ),
                Lesson(
                    "u2l3", "Kể chuyện đã qua", listOf(
                        s("Minulý rok som bol na Slovensku.", "Năm ngoái tôi đã ở Slovakia."),
                        s("Už som to urobil.", "Tôi đã làm việc đó rồi."),
                        s("Nemal som čas.", "Tôi đã không có thời gian."),
                        s("Kde si bola?", "Bạn (nữ) đã ở đâu?"),
                        s("Učil som sa po slovensky.", "Tôi đã học tiếng Slovak."),
                        s("Bolo to veľmi dobré.", "Nó đã rất tốt."),
                        s("Prišiel som neskoro.", "Tôi đã đến muộn."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u3", title = "Tương lai và dự định", emoji = "🗓️",
            tip = "Tương lai: budem + động từ nguyên mẫu (budem pracovať). Động từ chuyển động dùng tiền tố pô-: pôjdem. Chcem, musím, môžem đi với động từ nguyên mẫu.",
            lessons = listOf(
                Lesson(
                    "u3l1", "Sắp tới", listOf(
                        w("zajtra", "ngày mai"),
                        w("budúci týždeň", "tuần sau"),
                        w("budúci rok", "năm sau"),
                        w("čoskoro", "sắp, sớm thôi"),
                        w("neskôr", "lát nữa"),
                        w("dovolenka", "kỳ nghỉ"),
                        w("plán", "kế hoạch"),
                    )
                ),
                Lesson(
                    "u3l2", "Tôi sẽ...", listOf(
                        s("Zajtra budem pracovať.", "Ngày mai tôi sẽ làm việc."),
                        s("Pôjdem do obchodu.", "Tôi sẽ đi đến cửa hàng."),
                        s("Čo budeš robiť zajtra?", "Ngày mai bạn sẽ làm gì?"),
                        s("Budeme doma.", "Chúng tôi sẽ ở nhà."),
                        s("Zavolám ti neskôr.", "Tôi sẽ gọi cho bạn sau."),
                        s("Uvidíme sa zajtra.", "Hẹn gặp bạn ngày mai."),
                        s("Budúci rok pôjdem do Vietnamu.", "Năm sau tôi sẽ về Việt Nam."),
                    )
                ),
                Lesson(
                    "u3l3", "Muốn, phải, có thể", listOf(
                        s("Chcem sa učiť po slovensky.", "Tôi muốn học tiếng Slovak."),
                        s("Musím ísť do práce.", "Tôi phải đi làm."),
                        s("Môžem vám pomôcť?", "Tôi có thể giúp bạn không?"),
                        s("Nemôžem prísť.", "Tôi không thể đến."),
                        s("Chcel by som kávu.", "Tôi muốn một ly cà phê."),
                        s("Musíš to skúsiť.", "Bạn phải thử cái này."),
                        s("Môžeme sa stretnúť?", "Chúng ta có thể gặp nhau không?"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u4", title = "Mua sắm", emoji = "🛍️",
            tip = "So sánh hơn thêm -ší hoặc -ejší: lacný → lacnejší, malý → menší (bất quy tắc). \"Platiť kartou\" dùng cách công cụ: karta → kartou.",
            lessons = listOf(
                Lesson(
                    "u4l1", "Ở cửa hàng", listOf(
                        w("cena", "giá"),
                        w("zľava", "giảm giá"),
                        w("pokladňa", "quầy thanh toán"),
                        w("hotovosť", "tiền mặt"),
                        w("karta", "thẻ"),
                        w("účtenka", "hóa đơn"),
                        w("drahý", "đắt"),
                        w("lacný", "rẻ"),
                    )
                ),
                Lesson(
                    "u4l2", "Quần áo", listOf(
                        w("oblečenie", "quần áo"),
                        w("topánky", "giày"),
                        w("bunda", "áo khoác"),
                        w("tričko", "áo phông"),
                        w("nohavice", "quần dài"),
                        w("šaty", "váy đầm"),
                        w("taška", "túi"),
                        w("veľkosť", "kích cỡ"),
                    )
                ),
                Lesson(
                    "u4l3", "Hỏi giá và thử đồ", listOf(
                        s("Koľko to stojí?", "Cái này giá bao nhiêu?"),
                        s("Môžem platiť kartou?", "Tôi có thể trả bằng thẻ không?"),
                        s("Je to príliš drahé.", "Cái này đắt quá."),
                        s("Máte menšiu veľkosť?", "Bạn có cỡ nhỏ hơn không?"),
                        s("Môžem si to vyskúšať?", "Tôi có thể mặc thử không?"),
                        s("Vezmem si to.", "Tôi sẽ lấy cái này."),
                        s("Hľadám zimnú bundu.", "Tôi đang tìm áo khoác mùa đông."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u5", title = "Sức khỏe", emoji = "🩺",
            tip = "\"Bolí ma...\" nghĩa đen là \"... làm tôi đau\": Bolí ma hlava, bolí ma zub. Nhiều chỗ đau thì dùng \"bolia ma\": Bolia ma nohy.",
            lessons = listOf(
                Lesson(
                    "u5l1", "Cơ thể", listOf(
                        w("hlava", "đầu"),
                        w("brucho", "bụng"),
                        w("chrbát", "lưng"),
                        w("zub", "răng"),
                        w("noha", "chân"),
                        w("ruka", "tay"),
                        w("hrdlo", "họng"),
                    )
                ),
                Lesson(
                    "u5l2", "Khi bị ốm", listOf(
                        w("lekár", "bác sĩ"),
                        w("lekáreň", "hiệu thuốc"),
                        w("nemocnica", "bệnh viện"),
                        w("liek", "thuốc"),
                        w("horúčka", "sốt"),
                        w("kašeľ", "ho"),
                        w("nádcha", "sổ mũi"),
                        w("bolesť", "cơn đau"),
                    )
                ),
                Lesson(
                    "u5l3", "Ở phòng khám", listOf(
                        s("Bolí ma hlava.", "Tôi bị đau đầu."),
                        s("Necítim sa dobre.", "Tôi thấy không khỏe."),
                        s("Mám horúčku.", "Tôi bị sốt."),
                        s("Potrebujem lekára.", "Tôi cần bác sĩ."),
                        s("Kde je najbližšia lekáreň?", "Hiệu thuốc gần nhất ở đâu?"),
                        s("Som alergický na orechy.", "Tôi bị dị ứng với các loại hạt."),
                        s("Ako dlho to trvá?", "Việc này kéo dài bao lâu?"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u6", title = "Đi lại trong thành phố", emoji = "🚋",
            tip = "Giới từ kéo theo cách: \"oproti pošte\" (pošta → pošte), \"na stanicu\" (stanica → stanicu khi chỉ hướng đi tới).",
            lessons = listOf(
                Lesson(
                    "u6l1", "Trên đường phố", listOf(
                        w("zastávka", "trạm dừng"),
                        w("križovatka", "ngã tư"),
                        w("most", "cây cầu"),
                        w("námestie", "quảng trường"),
                        w("roh", "góc đường"),
                        w("semafor", "đèn giao thông"),
                        w("smer", "hướng"),
                    )
                ),
                Lesson(
                    "u6l2", "Vị trí", listOf(
                        w("vedľa", "bên cạnh"),
                        w("oproti", "đối diện"),
                        w("medzi", "ở giữa"),
                        w("pred", "phía trước"),
                        w("za", "phía sau"),
                        w("nad", "phía trên"),
                        w("pod", "phía dưới"),
                    )
                ),
                Lesson(
                    "u6l3", "Hỏi và chỉ đường", listOf(
                        s("Ako sa dostanem na stanicu?", "Tôi đến nhà ga bằng cách nào?"),
                        s("Choďte rovno a potom doprava.", "Hãy đi thẳng rồi rẽ phải."),
                        s("Je to ďaleko odtiaľto?", "Nó có xa đây không?"),
                        s("Banka je oproti pošte.", "Ngân hàng ở đối diện bưu điện."),
                        s("Kedy ide ďalší vlak?", "Khi nào có chuyến tàu tiếp theo?"),
                        s("Musíte prestúpiť.", "Bạn phải đổi chuyến."),
                        s("Na križovatke zabočte doľava.", "Đến ngã tư hãy rẽ trái."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u7", title = "Công việc và giấy tờ", emoji = "💼",
            tip = "Với người lạ và nơi công sở dùng ngôi lịch sự \"vy\": pracujete, môžete, hovorte. Nghề nghiệp đi sau \"ako\": pracujem ako kuchár.",
            lessons = listOf(
                Lesson(
                    "u7l1", "Nơi làm việc", listOf(
                        w("zamestnanie", "việc làm"),
                        w("kolega", "đồng nghiệp"),
                        w("šéf", "sếp"),
                        w("plat", "lương"),
                        w("zmluva", "hợp đồng"),
                        w("stretnutie", "cuộc họp"),
                        w("skúsenosť", "kinh nghiệm"),
                    )
                ),
                Lesson(
                    "u7l2", "Giấy tờ", listOf(
                        w("úrad", "cơ quan hành chính"),
                        w("povolenie na pobyt", "giấy phép cư trú"),
                        w("cestovný pas", "hộ chiếu"),
                        w("formulár", "mẫu đơn"),
                        w("podpis", "chữ ký"),
                        w("adresa", "địa chỉ"),
                        w("termín", "lịch hẹn"),
                    )
                ),
                Lesson(
                    "u7l3", "Ở cơ quan", listOf(
                        s("Pracujem ako kuchár.", "Tôi làm đầu bếp."),
                        s("Kde pracujete?", "Bạn làm việc ở đâu?"),
                        s("Potrebujem si predĺžiť pobyt.", "Tôi cần gia hạn cư trú."),
                        s("Kde to mám podpísať?", "Tôi phải ký ở đâu?"),
                        s("Môžete to zopakovať?", "Bạn có thể nhắc lại không?"),
                        s("Hovorte pomalšie, prosím.", "Làm ơn nói chậm hơn."),
                        s("Mám termín o desiatej.", "Tôi có lịch hẹn lúc mười giờ."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u8", title = "Mô tả và thời tiết", emoji = "🌦️",
            tip = "So sánh: tính từ so sánh hơn + ako. \"Bratislava je väčšia ako Košice.\" Cảm giác dùng \"je mi\": je mi zima, je mi teplo.",
            lessons = listOf(
                Lesson(
                    "u8l1", "Tính từ", listOf(
                        w("veľký", "to, lớn"),
                        w("malý", "nhỏ"),
                        w("nový", "mới"),
                        w("starý", "cũ"),
                        w("rýchly", "nhanh"),
                        w("pomalý", "chậm"),
                        w("pekný", "đẹp"),
                        w("ťažký", "nặng, khó"),
                    )
                ),
                Lesson(
                    "u8l2", "Thời tiết", listOf(
                        w("počasie", "thời tiết"),
                        w("slnko", "mặt trời"),
                        w("dážď", "mưa"),
                        w("sneh", "tuyết"),
                        w("vietor", "gió"),
                        w("búrka", "cơn giông"),
                        w("oblak", "đám mây"),
                    )
                ),
                Lesson(
                    "u8l3", "Nhận xét và so sánh", listOf(
                        s("Dnes je pekné počasie.", "Hôm nay thời tiết đẹp."),
                        s("Vonku prší.", "Bên ngoài trời đang mưa."),
                        s("Bratislava je väčšia ako Košice.", "Bratislava lớn hơn Košice."),
                        s("Tento byt je lacnejší.", "Căn hộ này rẻ hơn."),
                        s("Je mi zima.", "Tôi thấy lạnh."),
                        s("Zajtra bude teplejšie.", "Ngày mai trời sẽ ấm hơn."),
                        s("Páči sa mi toto mesto.", "Tôi thích thành phố này."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u9", title = "Gia đình và con người", emoji = "👨‍👩‍👧",
            tip = "Danh từ có ba giống: đực (otec), cái (matka), trung (dieťa). Từ sở hữu và tính từ đổi theo giống: môj otec, moja matka, moje dieťa.",
            lessons = listOf(
                Lesson(
                    "u9l1", "Người thân", listOf(
                        w("rodičia", "cha mẹ"),
                        w("manžel", "chồng"),
                        w("manželka", "vợ"),
                        w("syn", "con trai"),
                        w("dcéra", "con gái"),
                        w("súrodenec", "anh chị em ruột"),
                        w("starí rodičia", "ông bà"),
                        w("dieťa", "đứa trẻ"),
                    )
                ),
                Lesson(
                    "u9l2", "Tả người", listOf(
                        w("mladý", "trẻ"),
                        w("vysoký", "cao"),
                        w("nízky", "thấp"),
                        w("štíhly", "gầy, thon"),
                        w("milý", "dễ mến"),
                        w("veselý", "vui vẻ"),
                        w("ženatý", "đã có vợ"),
                        w("vydatá", "đã có chồng"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u10", title = "Nhà ở", emoji = "🏠",
            tip = "Sau v và na khi chỉ vị trí dùng cách 6 (lokál): byt → v byte, kuchyňa → v kuchyni, stôl → na stole.",
            lessons = listOf(
                Lesson(
                    "u10l1", "Căn hộ", listOf(
                        w("byt", "căn hộ"),
                        w("izba", "phòng"),
                        w("kuchyňa", "bếp"),
                        w("kúpeľňa", "phòng tắm"),
                        w("spálňa", "phòng ngủ"),
                        w("obývačka", "phòng khách"),
                        w("poschodie", "tầng lầu"),
                        w("nájom", "tiền thuê nhà"),
                    )
                ),
                Lesson(
                    "u10l2", "Đồ đạc", listOf(
                        w("stôl", "bàn"),
                        w("stolička", "ghế"),
                        w("posteľ", "giường"),
                        w("skriňa", "tủ quần áo"),
                        w("chladnička", "tủ lạnh"),
                        w("práčka", "máy giặt"),
                        w("okno", "cửa sổ"),
                        w("dvere", "cửa ra vào"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u11", title = "Ăn uống", emoji = "🍲",
            tip = "Sau từ chỉ lượng dùng cách 2 (genitív): fľaša vody, kilo ryže, bez cukru. Sau số 5 trở lên dùng cách 2 số nhiều: päť jabĺk.",
            lessons = listOf(
                Lesson(
                    "u11l1", "Thực phẩm", listOf(
                        w("chlieb", "bánh mì"),
                        w("mäso", "thịt"),
                        w("ryža", "cơm, gạo"),
                        w("zelenina", "rau"),
                        w("ovocie", "trái cây"),
                        w("syr", "phô mai"),
                        w("vajce", "quả trứng"),
                        w("polievka", "súp"),
                    )
                ),
                Lesson(
                    "u11l2", "Ở nhà hàng", listOf(
                        w("raňajky", "bữa sáng"),
                        w("obed", "bữa trưa"),
                        w("večera", "bữa tối"),
                        w("jedálny lístok", "thực đơn"),
                        w("účet", "phiếu tính tiền"),
                        w("čašník", "người phục vụ"),
                        w("chutný", "ngon"),
                        w("sladký", "ngọt"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u12", title = "Học tập và giải trí", emoji = "⚽",
            tip = "Nói về sở thích: rád (nam) / rada (nữ) + động từ: Rád plávam. Hoặc páči sa mi + danh từ: Páči sa mi tento film.",
            lessons = listOf(
                Lesson(
                    "u12l1", "Thời gian rảnh", listOf(
                        w("šport", "thể thao"),
                        w("futbal", "bóng đá"),
                        w("plávanie", "bơi lội"),
                        w("kino", "rạp chiếu phim"),
                        w("hudba", "âm nhạc"),
                        w("kniha", "quyển sách"),
                        w("výlet", "chuyến dã ngoại"),
                        w("voľný čas", "thời gian rảnh"),
                    )
                ),
                Lesson(
                    "u12l2", "Học tập", listOf(
                        w("škola", "trường học"),
                        w("kurz", "khóa học"),
                        w("skúška", "kỳ thi"),
                        w("učiteľ", "giáo viên"),
                        w("študent", "sinh viên"),
                        w("úloha", "bài tập"),
                        w("jazyk", "ngôn ngữ"),
                        w("certifikát", "chứng chỉ"),
                    )
                ),
            )
        ),
    )

    /** Learning order: people and home first, grammar-heavy tenses in the middle. */
    private val order = listOf("u9", "u1", "u10", "u11", "u4", "u6", "u5", "u7", "u2", "u3", "u12", "u8")

    val units: List<CourseUnit> = order.map { id -> all.first { it.id == id } }

    /** Vocabulary lessons only; these feed review. */
    val lessons: List<Lesson> = units.flatMap { it.lessons }

    fun lesson(id: String): Lesson = units.flatMap { it.path }.first { it.id == id }

    fun unitOf(lessonId: String): CourseUnit = units.first { u -> u.path.any { it.id == lessonId } }

    /** End-of-unit test: vocabulary plus a sample of each skill's closed tasks. */
    fun unitTest(unit: CourseUnit, random: Random = Random): List<Exercise> {
        val words = unit.allItems.shuffled(random).take(6)
        val vocab = LessonBuilder.build(words, unit.allItems, tts = false, random = random)
            .filterIsInstance<Choice>()
            .take(6)
        val skills = unit.skills.flatMap { lesson ->
            lesson.tasks.filter { it is Quiz || it is Gap || it is Build }.shuffled(random).take(3)
        }
        return vocab + skills
    }
}
