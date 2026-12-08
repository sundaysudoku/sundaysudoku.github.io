package com.sundaysudoku.ahoj

/** One thing to learn: a Slovak word or sentence and its Vietnamese meaning. */
data class Item(val sk: String, val vi: String, val sentence: Boolean = false)

data class Lesson(val id: String, val title: String, val items: List<Item>)

data class CourseUnit(
    val id: String,
    val title: String,
    val tip: String,
    val emoji: String,
    val lessons: List<Lesson>,
) {
    val allItems: List<Item> get() = lessons.flatMap { it.items }
}

private fun w(sk: String, vi: String) = Item(sk, vi)
private fun s(sk: String, vi: String) = Item(sk, vi, sentence = true)

object Course {
    val units: List<CourseUnit> = listOf(
        CourseUnit(
            id = "u1", title = "Chào hỏi", emoji = "👋",
            tip = "Tiếng Slovak đọc gần như viết. Trọng âm luôn rơi vào âm tiết đầu. Dấu sắc (á, é, í) nghĩa là kéo dài nguyên âm.",
            lessons = listOf(
                Lesson(
                    "u1l1", "Lời chào", listOf(
                        w("ahoj", "xin chào (thân mật)"),
                        w("dobrý deň", "xin chào (lịch sự)"),
                        w("dobré ráno", "chào buổi sáng"),
                        w("dobrý večer", "chào buổi tối"),
                        w("dobrú noc", "chúc ngủ ngon"),
                        w("dovidenia", "tạm biệt"),
                    )
                ),
                Lesson(
                    "u1l2", "Lịch sự", listOf(
                        w("ďakujem", "cảm ơn"),
                        w("prosím", "làm ơn"),
                        w("prepáčte", "xin lỗi"),
                        w("áno", "vâng, có"),
                        w("nie", "không"),
                        w("nech sa páči", "xin mời"),
                        w("nemáte za čo", "không có gì"),
                    )
                ),
                Lesson(
                    "u1l3", "Làm quen", listOf(
                        s("Ako sa máš?", "Bạn khỏe không?"),
                        s("Mám sa dobre.", "Tôi khỏe."),
                        s("Ako sa voláš?", "Bạn tên là gì?"),
                        s("Volám sa Peter.", "Tôi tên là Peter."),
                        s("Teší ma.", "Rất vui được gặp bạn."),
                        s("Odkiaľ si?", "Bạn đến từ đâu?"),
                        s("Som z Vietnamu.", "Tôi đến từ Việt Nam."),
                        s("Nerozumiem.", "Tôi không hiểu."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u2", title = "Số đếm", emoji = "🔢",
            tip = "Chữ š đọc như \"s\" nặng (sh), č đọc như \"ch\", ť và ď là âm mềm. Chữ ä đọc gần giống \"e\".",
            lessons = listOf(
                Lesson(
                    "u2l1", "Từ 1 đến 5", listOf(
                        w("jeden", "một"),
                        w("dva", "hai"),
                        w("tri", "ba"),
                        w("štyri", "bốn"),
                        w("päť", "năm"),
                    )
                ),
                Lesson(
                    "u2l2", "Từ 6 đến 10", listOf(
                        w("šesť", "sáu"),
                        w("sedem", "bảy"),
                        w("osem", "tám"),
                        w("deväť", "chín"),
                        w("desať", "mười"),
                        w("nula", "số không"),
                    )
                ),
                Lesson(
                    "u2l3", "Số lớn", listOf(
                        w("jedenásť", "mười một"),
                        w("dvanásť", "mười hai"),
                        w("dvadsať", "hai mươi"),
                        w("päťdesiat", "năm mươi"),
                        w("sto", "một trăm"),
                        w("tisíc", "một nghìn"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u3", title = "Gia đình", emoji = "👨‍👩‍👧",
            tip = "Danh từ tiếng Slovak có ba giống. \"Môj\" đi với giống đực (môj otec), \"moja\" đi với giống cái (moja matka).",
            lessons = listOf(
                Lesson(
                    "u3l1", "Người thân", listOf(
                        w("matka", "mẹ"),
                        w("otec", "bố"),
                        w("brat", "anh trai, em trai"),
                        w("sestra", "chị gái, em gái"),
                        w("syn", "con trai"),
                        w("dcéra", "con gái"),
                    )
                ),
                Lesson(
                    "u3l2", "Đại gia đình", listOf(
                        w("starý otec", "ông"),
                        w("stará mama", "bà"),
                        w("manžel", "chồng"),
                        w("manželka", "vợ"),
                        w("dieťa", "đứa trẻ"),
                        w("priateľ", "bạn bè"),
                        w("rodina", "gia đình"),
                    )
                ),
                Lesson(
                    "u3l3", "Giới thiệu gia đình", listOf(
                        s("To je moja matka.", "Đây là mẹ tôi."),
                        s("To je môj otec.", "Đây là bố tôi."),
                        s("Mám brata.", "Tôi có anh trai."),
                        s("Mám sestru.", "Tôi có chị gái."),
                        s("Moja rodina je veľká.", "Gia đình tôi đông người."),
                        s("Máš deti?", "Bạn có con không?"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u4", title = "Đồ ăn và đồ uống", emoji = "🍲",
            tip = "Khi gọi món, danh từ giống cái đổi đuôi -a thành -u: káva → \"Prosím si kávu\".",
            lessons = listOf(
                Lesson(
                    "u4l1", "Đồ uống", listOf(
                        w("voda", "nước"),
                        w("mlieko", "sữa"),
                        w("káva", "cà phê"),
                        w("čaj", "trà"),
                        w("pivo", "bia"),
                        w("víno", "rượu vang"),
                        w("džús", "nước ép"),
                    )
                ),
                Lesson(
                    "u4l2", "Món ăn", listOf(
                        w("chlieb", "bánh mì"),
                        w("mäso", "thịt"),
                        w("ryba", "cá"),
                        w("syr", "phô mai"),
                        w("ryža", "cơm, gạo"),
                        w("polievka", "súp"),
                        w("jablko", "quả táo"),
                        w("vajce", "quả trứng"),
                    )
                ),
                Lesson(
                    "u4l3", "Ở nhà hàng", listOf(
                        s("Som hladný.", "Tôi đói."),
                        s("Som smädný.", "Tôi khát."),
                        s("Prosím si kávu.", "Cho tôi một cà phê."),
                        s("Dobrú chuť!", "Chúc ngon miệng!"),
                        s("Účet, prosím.", "Làm ơn tính tiền."),
                        s("Je to chutné.", "Món này ngon."),
                        s("Na zdravie!", "Chúc sức khỏe!"),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u5", title = "Du lịch", emoji = "🚆",
            tip = "\"Kde je...?\" nghĩa là \"... ở đâu?\". Chỉ cần ghép với danh từ: Kde je hotel? Kde je stanica?",
            lessons = listOf(
                Lesson(
                    "u5l1", "Đi lại", listOf(
                        w("vlak", "tàu hỏa"),
                        w("autobus", "xe buýt"),
                        w("letisko", "sân bay"),
                        w("stanica", "nhà ga"),
                        w("hotel", "khách sạn"),
                        w("lístok", "vé"),
                        w("mesto", "thành phố"),
                        w("ulica", "đường phố"),
                    )
                ),
                Lesson(
                    "u5l2", "Chỉ đường", listOf(
                        w("vľavo", "bên trái"),
                        w("vpravo", "bên phải"),
                        w("rovno", "đi thẳng"),
                        w("tu", "ở đây"),
                        w("tam", "ở kia"),
                        w("blízko", "gần"),
                        w("ďaleko", "xa"),
                    )
                ),
                Lesson(
                    "u5l3", "Hỏi đường và mua vé", listOf(
                        s("Kde je stanica?", "Nhà ga ở đâu?"),
                        s("Kde je toaleta?", "Nhà vệ sinh ở đâu?"),
                        s("Koľko to stojí?", "Cái này giá bao nhiêu?"),
                        s("Hovoríte po anglicky?", "Bạn có nói tiếng Anh không?"),
                        s("Potrebujem pomoc.", "Tôi cần giúp đỡ."),
                        s("Jeden lístok, prosím.", "Cho tôi một vé."),
                        s("Nehovorím po slovensky.", "Tôi không nói tiếng Slovak."),
                    )
                ),
            )
        ),
        CourseUnit(
            id = "u6", title = "Cuộc sống hằng ngày", emoji = "🏠",
            tip = "Động từ ngôi \"tôi\" thường kết thúc bằng -m: mám (tôi có), som (tôi là), pracujem (tôi làm việc).",
            lessons = listOf(
                Lesson(
                    "u6l1", "Thời gian", listOf(
                        w("dnes", "hôm nay"),
                        w("zajtra", "ngày mai"),
                        w("včera", "hôm qua"),
                        w("ráno", "buổi sáng"),
                        w("večer", "buổi tối"),
                        w("teraz", "bây giờ"),
                        w("deň", "ngày"),
                        w("týždeň", "tuần"),
                    )
                ),
                Lesson(
                    "u6l2", "Quanh ta", listOf(
                        w("dom", "ngôi nhà"),
                        w("práca", "công việc"),
                        w("škola", "trường học"),
                        w("obchod", "cửa hàng"),
                        w("peniaze", "tiền"),
                        w("telefón", "điện thoại"),
                        w("kniha", "quyển sách"),
                    )
                ),
                Lesson(
                    "u6l3", "Nói về bản thân", listOf(
                        s("Učím sa po slovensky.", "Tôi đang học tiếng Slovak."),
                        s("Bývam na Slovensku.", "Tôi sống ở Slovakia."),
                        s("Pracujem tu.", "Tôi làm việc ở đây."),
                        s("Mám rád kávu.", "Tôi thích cà phê."),
                        s("Koľko je hodín?", "Mấy giờ rồi?"),
                        s("Dobre, ďakujem.", "Tốt, cảm ơn."),
                    )
                ),
            )
        ),
    )

    val lessons: List<Lesson> = units.flatMap { it.lessons }

    fun lesson(id: String): Lesson = lessons.first { it.id == id }

    fun unitOf(lessonId: String): CourseUnit = units.first { u -> u.lessons.any { it.id == lessonId } }
}
