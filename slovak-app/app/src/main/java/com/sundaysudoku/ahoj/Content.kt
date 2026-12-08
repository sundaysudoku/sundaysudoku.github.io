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

/** The course targets CEFR level A2. */
object Course {
    val units: List<CourseUnit> = listOf(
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
    )

    val lessons: List<Lesson>,
) {
    val allItems: List<Item> get() = lessons.flatMap { it.items }
}

private fun w(sk: String, vi: String) = Item(sk, vi)
private fun s(sk: String, vi: String) = Item(sk, vi, sentence = true)

/** The course targets CEFR level A2. */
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
