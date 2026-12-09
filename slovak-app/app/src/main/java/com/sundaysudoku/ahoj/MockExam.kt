package com.sundaysudoku.ahoj

/**
 * A full practice exam. The written part follows the public A2 model test of
 * Studia Academica Slovaca: reading and grammar (5 tasks, 25 points),
 * listening (4 tasks, 25 points), writing (2 tasks, 20 points). The oral part
 * has the two tasks schools describe, a communication situation and a picture
 * description; its 30 points are this app's own weighting.
 */
object MockExam {
    private const val READING = "Phần 1: Đọc và ngữ pháp (25 điểm)"
    private const val LISTENING = "Phần 2: Nghe (25 điểm)"
    private const val WRITING = "Phần 3: Viết (20 điểm)"
    private const val SPEAKING = "Phần 4: Nói (30 điểm)"

    private val parts: List<Pair<String, List<Exercise>>> by lazy {
        listOf(READING to reading(), LISTENING to listening(), WRITING to writing(), SPEAKING to speaking())
    }

    val exercises: List<Exercise> get() = parts.flatMap { it.second }

    /** The section name of each exercise, in the same order as [exercises]. */
    val sections: List<String> get() = parts.flatMap { (name, tasks) -> tasks.map { name } }

    private fun which(passage: String, statement: String, answer: String, vararg wrong: String) =
        Quiz("Câu này nói về văn bản nào?", statement, listOf(answer) + wrong, answer, passage = passage)

    private fun reading(): List<Exercise> {
        val texts = "A: Ahoj Marek, dnes prídem domov neskôr, lebo mám v práci poradu. " +
            "Večeru si zohrej, je v chladničke. Mama\n\n" +
            "B: Predám detský bicykel pre dieťa od 5 do 8 rokov. Je červený a málo používaný. Cena 40 eur. Volajte po 17.00.\n\n" +
            "C: Milí rodičia, v piatok 20. júna ideme s triedou na výlet do zoo. " +
            "Deti potrebujú pohodlné topánky, desiatu a 6 eur na vstupné. Triedna učiteľka\n\n" +
            "D: Vážení nájomníci, v utorok od 8.00 do 12.00 nepotečie teplá voda. Opravujeme potrubie. Správca domu"
        val email = "Ahoj Katka,\nprepáč, že píšem až teraz. Minulý mesiac sme sa presťahovali do nového bytu " +
            "a mali sme veľa práce. Nový byt je v Ružinove, blízko parku. Je väčší ako starý, má tri izby a balkón. " +
            "Deti majú konečne svoju izbu. Do práce teraz cestujem električkou, trvá to len pätnásť minút. " +
            "Predtým som cestoval autobusom skoro hodinu.\n" +
            "V sobotu 12. októbra robíme malú oslavu pre kamarátov. Začíname o tretej poobede. Prídeš? " +
            "Môžeš prísť aj s manželom. Nemusíš nič nosiť, jedlo aj pitie pripravíme. " +
            "Ak chceš, prines len spoločenskú hru pre deti.\n" +
            "Naša nová adresa je Záhradná 8, tretie poschodie. Zvonček má meno Nguyen. " +
            "Napíš mi do štvrtka, či prídete.\nPozdravujem,\nMinh"
        val ads = "A: Hľadáme čašníka na víkendy, vhodné aj pre študentov.\n" +
            "B: Prenajmem jednoizbový byt pri univerzite, 400 € mesačne.\n" +
            "C: Predám horský bicykel pre dospelých, málo používaný, 90 €.\n" +
            "D: Kurz plávania pre deti od 6 rokov, každú stredu poobede.\n" +
            "E: Doučujem slovenčinu pre cudzincov, aj online, 12 € za hodinu.\n" +
            "F: Predám detský kočík, zachovaný, 50 €."
        fun ad(person: String, answer: String, vararg wrong: String) =
            Quiz("Quảng cáo nào phù hợp với người này?", person, listOf(answer) + wrong, answer, passage = ads)
        return listOf(
            Info(
                "Đề thi thử A2",
                "Đề gồm 4 phần, tổng 100 điểm. Cần 70% để đạt.\n\n" +
                    "Phần viết của kỳ thi thật làm trên giấy trong khoảng 85 phút: đọc và ngữ pháp 30 phút, nghe 25 phút, viết 30 phút. " +
                    "Phần nói diễn ra với giám khảo sau đó.\n\n" +
                    "Trong đề thi thử này mỗi câu chỉ làm một lần. Ở phần viết và nói, bạn tự chấm theo bài mẫu, hãy chấm nghiêm khắc.\n\n" +
                    "Cấu trúc theo đề mẫu công khai của Studia Academica Slovaca. Mỗi trung tâm thi có thể ra đề khác đôi chút.",
            ),
            Info(
                "Phần 1: Đọc và ngữ pháp",
                "5 bài, 25 điểm, 30 phút.\n1) Ghép câu với 4 văn bản ngắn\n2) Đọc email, chọn a, b, c\n" +
                    "3) Viết dạng đúng của từ trong ngoặc\n4) Ghép người với quảng cáo\n5) Thông báo này thấy ở đâu?",
            ),
            which(texts, "Niekto chce niečo predať.", "Text B", "Text A", "Text C", "Text D"),
            which(texts, "Deti si majú priniesť peniaze.", "Text C", "Text A", "Text B", "Text D"),
            which(texts, "Niečo nebude niekoľko hodín fungovať.", "Text D", "Text A", "Text B", "Text C"),
            which(texts, "Niekto bude dnes dlhšie v práci.", "Text A", "Text B", "Text C", "Text D"),
            which(texts, "Text píše učiteľka.", "Text C", "Text A", "Text B", "Text D"),
            read(email, "Prečo Minh nepísal skôr?", "Sťahoval sa a mal veľa práce.", "Bol chorý.", "Bol na dovolenke."),
            read(email, "Aký je nový byt?", "väčší ako starý", "menší ako starý", "rovnako veľký"),
            read(email, "Ako Minh teraz cestuje do práce?", "električkou", "autobusom", "autom"),
            read(email, "Kedy je oslava?", "v sobotu o tretej", "vo štvrtok o tretej", "v sobotu o piatej"),
            read(email, "Čo môže Katka priniesť?", "spoločenskú hru", "jedlo", "víno"),
            read(email, "Dokedy má Katka odpovedať?", "do štvrtka", "do soboty", "do 12. októbra"),
            gap("Bývam v (Bratislava) ___.", "Bratislave"),
            gap("Zajtra idem k (lekár) ___.", "lekárovi"),
            gap("Dám si kávu bez (mlieko) ___.", "mlieka"),
            gap("Včera sme (byť) ___ v kine.", "boli"),
            gap("Do práce cestujem (električka) ___.", "električkou"),
            ad("Jana je študentka a chce pracovať v sobotu a v nedeľu.", "A", "B", "C", "D", "E", "F"),
            ad("Martin začína študovať a potrebuje malé lacné bývanie.", "B", "A", "C", "D", "E", "F"),
            ad("Pani Nováková hľadá pre syna šport po škole.", "D", "A", "B", "C", "E", "F"),
            ad("Tuan sa chce pripraviť na skúšku zo slovenčiny.", "E", "A", "B", "C", "D", "F"),
            sign("Nedotýkajte sa vystavených predmetov.", "v múzeu", "v električke", "v lekárni"),
            sign("Vráťte knihy do 30 dní.", "v knižnici", "na pošte", "v banke"),
            sign("Pred vstupom do bazéna sa osprchujte.", "na plavárni", "v reštaurácii", "v škole"),
            sign("Počas jazdy sa držte.", "v autobuse", "vo výťahu", "v kine"),
            sign("Balíky vydávame pri okienku 3.", "na pošte", "v lekárni", "v kine"),
        )
    }

    private fun listening(): List<Exercise> {
        fun place(audio: String, answer: String, vararg wrong: String) =
            Quiz("Nghe thông báo. Bạn nghe thấy ở đâu?", "Kde to počujete?", listOf(answer) + wrong, answer, audio = audio)
        val meeting = "Stretneme sa vo štvrtok o pol siedmej pred kinom."
        val school = "Dobrý deň, jazyková škola, prosím? Dobrý deň, volám sa Lan Tranová. " +
            "Chcela by som sa prihlásiť na kurz slovenčiny. Aký kurz hľadáte? " +
            "Úroveň A2, najlepšie večer, lebo cez deň pracujem. " +
            "Máme večerný kurz v pondelok a v stredu od šiestej do pol ôsmej. Začína sa druhého októbra. " +
            "A koľko stojí? Dvesto eur za tri mesiace. Učebnica je v cene. Dobre. Môžem zaplatiť kartou? " +
            "Áno, kartou alebo prevodom na účet. A kde je škola? " +
            "Na Obchodnej ulici číslo dvanásť, blízko zastávky električky. " +
            "Ďakujem, prídem sa zapísať zajtra poobede. Budeme vás čakať. Dovidenia."
        return listOf(
            Info(
                "Phần 2: Nghe",
                "4 bài, 25 điểm, 25 phút. Trong kỳ thi thật mỗi đoạn thường được phát hai lần, ở đây bạn có thể bấm loa để nghe lại.\n" +
                    "1) Thông báo ngắn\n2) Điền một từ hoặc một số\n3) Chọn câu đáp phù hợp\n4) Hội thoại dài, đúng hay sai",
            ),
            place(
                "Vážení zákazníci, dnes máme zľavu dvadsať percent na všetko ovocie a zeleninu.",
                "v supermarkete", "na stanici", "v škole",
            ),
            place(
                "Rýchlik do Žiliny odchádza z druhého nástupišťa o desať minút.",
                "na železničnej stanici", "na letisku", "v obchode",
            ),
            place(
                "Ďalší pacient, prosím. Pani Horváthová, nech sa páči do ambulancie.",
                "u lekára", "v banke", "v reštaurácii",
            ),
            place(
                "Milí diváci, film sa začne o päť minút. Prosíme, vypnite si mobilné telefóny.",
                "v kine", "v autobuse", "v knižnici",
            ),
            place("Ďalšia zastávka: Hlavná stanica. Prestup na autobusy a vlaky.", "v električke", "v lietadle", "v škole"),
            hear(
                "Dnes do práce nezabudnite dáždnik. Celý deň bude pršať a fúkať vietor.",
                "Čo je to?", "predpoveď počasia", "správy o športe", "reklama na obchod",
            ),
            hearGap(
                "Moje telefónne číslo je nula deväť nula päť, tri štyri päť, šesť sedem osem.",
                "Telefónne číslo: 0905 345 ___", "678",
            ),
            hearGap(meeting, "Stretnú sa vo ___. (một từ)", "štvrtok"),
            hearGap(meeting, "Stretnú sa pred ___. (một từ)", "kinom"),
            hearGap("Lístok do Košíc stojí osemnásť eur päťdesiat.", "Lístok stojí ___ €. (viết bằng số)", "18,50", "18.50", "18,5", "18.5"),
            hearGap("Bývam na Školskej ulici číslo štrnásť.", "Školská ulica číslo ___ (viết bằng số)", "14"),
            hearGap("Pani doktorka dnes ordinuje do dvanástej.", "Ordinuje do ___ hodiny. (viết bằng số)", "12"),
            hearGap("Môj syn sa narodil v roku dvetisíc pätnásť.", "Narodil sa v roku ___. (viết bằng số)", "2015"),
            react("Dobrý deň, čo si želáte?", "Prosím si kilo jabĺk.", "Ďakujem, dobre.", "Volám sa Minh."),
            react("Prepáčte, je tu voľné?", "Áno, nech sa páči.", "Áno, je pondelok.", "Nie, nemám čas."),
            react("Ako dlho ste na Slovensku?", "Päť rokov.", "O piatej.", "Päť eur."),
            react("Chcete platiť kartou?", "Nie, v hotovosti.", "Áno, je to drahé.", "Ďakujem, už som jedol."),
            react("Môžete hovoriť pomalšie?", "Áno, prepáčte.", "Idem pomaly domov.", "Nie, nie je to ďaleko."),
            hearTf(school, "Lan chce chodiť na kurz ráno.", false),
            hearTf(school, "Kurz je dvakrát do týždňa.", true),
            hearTf(school, "Kurz sa začína v októbri.", true),
            hearTf(school, "Kurz stojí dvesto eur mesačne.", false),
            hearTf(school, "Učebnicu treba kúpiť zvlášť.", false),
            hearTf(school, "Platiť sa dá kartou.", true),
            hearTf(school, "Lan príde do školy zajtra.", true),
        )
    }

    private fun writing(): List<Exercise> = listOf(
        Info(
            "Phần 3: Viết",
            "2 bài, 20 điểm, 30 phút.\n1) Mô tả tranh, 50–60 từ\n2) Trả lời email, 70–80 từ\n\n" +
                "Hãy viết đủ số từ, câu đơn giản và đúng, có dấu đầy đủ. Viết xong mới xem bài mẫu.",
        ),
        write(
            "Mô tả tranh bằng 50–60 từ: Chợ ngoài trời vào sáng thứ bảy. Một người bán hàng lớn tuổi bán rau và trái cây, " +
                "một phụ nữ trẻ xách giỏ đang mua táo, bên cạnh có bé trai cầm bánh, trời nắng.",
            "Na obrázku je trh. Je sobota ráno a svieti slnko. Starší muž predáva zeleninu a ovocie. " +
                "Má paradajky, zemiaky, jablká a hrušky. Pred ním stojí mladá žena s košíkom. Kupuje jablká. " +
                "Vedľa nej je malý chlapec. V ruke má koláč. Vzadu sú ďalší ľudia. " +
                "Myslím si, že žena nakupuje na víkend. Trh sa mi páči, lebo ovocie je čerstvé.",
            CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3, "Chính tả và dấu đúng", CHECK_LENGTH,
            words = 50..60, points = 10,
        ),
        write(
            "Bạn nhận được email của bạn Peter: Ahoj, počul som, že máš novú prácu. Kde pracuješ? Aká je? " +
                "A kedy sa uvidíme? Peter.\nViết thư trả lời 70–80 từ: trả lời các câu hỏi và đề nghị một cuộc hẹn có ngày, giờ, địa điểm.",
            "Ahoj Peter, ďakujem za e-mail. Áno, mám novú prácu. Od septembra pracujem ako kuchár v hoteli v centre mesta. " +
                "Práca je zaujímavá a kolegovia sú milí. Pracujem od pondelka do piatka, od siedmej do tretej. " +
                "Plat je lepší ako predtým, ale práce je veľa. Cez víkend mám voľno. " +
                "Môžeme sa stretnúť v sobotu o piatej v kaviarni pri stanici? Ak nemôžeš, napíš mi, kedy máš čas. " +
                "Teším sa na teba. Maj sa pekne, Minh",
            "Trả lời đủ: làm ở đâu, công việc thế nào", "Đề nghị hẹn có ngày, giờ, địa điểm", CHECK_EMAIL,
            "Chính tả và dấu đúng", CHECK_LENGTH,
            words = 70..80, points = 10,
        ),
    )

    private fun speaking(): List<Exercise> = listOf(
        Info(
            "Phần 4: Nói",
            "2 bài, khoảng 10–15 phút với giám khảo.\n1) Tình huống giao tiếp: bạn bốc một tình huống và đóng vai với giám khảo\n" +
                "2) Mô tả tranh\n\n" +
                "Trong kỳ thi thật, thường chỉ thí sinh qua phần viết mới thi nói. " +
                "Điểm 30 cho phần này là cách tính của app, các trung tâm không công bố thang điểm phần nói.",
        ),
        talk(
            "Tình huống giao tiếp: Bạn bị đau răng và đến phòng khám nha khoa để đặt lịch. Giám khảo đóng vai lễ tân. " +
                "Hãy chào, nói vấn đề, hỏi lịch hẹn sớm nhất, hỏi giá và kết thúc lịch sự.",
            "Dobrý deň. Volám sa Minh Nguyen. Bolí ma zub a potrebujem sa objednať k zubárovi. " +
                "Kedy máte voľný termín? Zajtra o desiatej? To mi vyhovuje. Koľko stojí vyšetrenie? " +
                "Mám si priniesť kartu poistenca? Dobre, ďakujem pekne. Dovidenia zajtra.",
            CHECK_POLITE, "Nói rõ vấn đề và điều bạn cần", "Đặt ít nhất hai câu hỏi", "Phản ứng lại câu trả lời: To mi vyhovuje",
            points = 15,
        ),
        talk(
            "Mô tả tranh, nói 6–8 câu: Sân ga tàu hỏa. Một gia đình có vali đang chờ tàu, người cha xem bảng giờ tàu, " +
                "người mẹ nắm tay đứa bé, đứa bé cầm gấu bông, tàu đang vào ga.",
            "Na obrázku je železničná stanica. Na nástupišti stojí rodina s kuframi. " +
                "Otec sa pozerá na tabuľu s odchodmi vlakov. Mama drží dieťa za ruku. Dieťa má plyšového medveďa. " +
                "Vľavo prichádza vlak. Myslím si, že rodina cestuje na dovolenku. Aj ja rád cestujem vlakom.",
            CHECK_PICTURE_1, CHECK_PICTURE_2, "Dùng từ chỉ vị trí: vľavo, vpravo, vzadu", CHECK_PICTURE_3,
            points = 15,
        ),
    )
}
