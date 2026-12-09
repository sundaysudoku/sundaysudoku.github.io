package com.sundaysudoku.ahoj

internal fun skillsFamily(): List<Lesson> {
    val text = "Volám sa Lan a som z Vietnamu. Mám tridsaťdva rokov. Bývam v Bratislave s manželom a dvoma deťmi. " +
        "Môj manžel sa volá Minh a pracuje ako kuchár. Náš syn má osem rokov a chodí do školy. " +
        "Dcéra má štyri roky a chodí do škôlky. Moji rodičia žijú vo Vietname."
    val note = "Ahoj Jana, v sobotu má moja mama narodeniny. Bude mať šesťdesiat rokov. " +
        "Robíme oslavu u nás doma o piatej. Prídeš? Zuzana"
    val family = "Toto je moja rodina. Môj otec má šesťdesiat rokov a je lekár. Moja mama je učiteľka. " +
        "Mám jedného brata a dve sestry."
    return pack(
        "u9", "giống và sở hữu",
        grammar = listOf(
            Info(
                "Giống của danh từ, từ sở hữu, cách 4",
                "Danh từ tiếng Slovak có 3 giống.\n" +
                    "• Giống đực: thường kết thúc bằng phụ âm (otec, brat, syn).\n" +
                    "• Giống cái: thường kết thúc bằng -a (matka, sestra, dcéra).\n" +
                    "• Giống trung: thường kết thúc bằng -o, -e, -ie (mesto, more); dieťa cũng là giống trung.\n\n" +
                    "Từ sở hữu đổi theo giống: môj otec, moja matka, moje dieťa. " +
                    "Tương tự: tvoj, tvoja, tvoje và náš, naša, naše.\n\n" +
                    "Cách 4 (akuzatív) đứng sau mám, vidím, hľadám:\n" +
                    "• giống cái -a thành -u: sestra → sestru\n" +
                    "• giống đực chỉ người thêm -a: brat → brata, syn → syna\n" +
                    "• đồ vật giống đực và giống trung không đổi.",
            ),
            q("To je ___ sestra.", "moja", "môj", "moje"),
            q("To je ___ otec.", "môj", "moja", "moje"),
            q("To je ___ dieťa.", "naše", "náš", "naša"),
            gap("Mám jednu (sestra) ___.", "sestru"),
            gap("Mám starého (brat) ___.", "brata"),
            gap("Vidím tvoju (matka) ___.", "matku"),
            q("Peter má ___.", "dcéru", "dcéra", "dcéry"),
            gap("Hľadám (syn) ___.", "syna"),
        ),
        reading = listOf(
            read(text, "Koľko detí má Lan?", "dve", "jedno", "tri"),
            read(text, "Čo robí Minh?", "Pracuje ako kuchár.", "Chodí do školy.", "Žije vo Vietname."),
            read(text, "Kde žijú rodičia Lan?", "vo Vietname", "v Bratislave", "v Košiciach"),
            readTf(text, "Dcéra chodí do školy.", false),
            read(note, "Kto má narodeniny?", "Zuzanina mama", "Jana", "Zuzana"),
            read(note, "Kedy je oslava?", "v sobotu o piatej", "v nedeľu o piatej", "v sobotu o šiestej"),
        ),
        listening = listOf(
            hear(family, "Kto je lekár?", "otec", "mama", "brat"),
            hear(family, "Koľko sestier má?", "dve", "jednu", "tri"),
            hearGap("Moja sestra sa volá Eva a má dvadsaťpäť rokov.", "Eva má ___ rokov. (viết bằng số)", "25"),
            react("Koľko máte rokov?", "Mám tridsať rokov.", "Som z Vietnamu.", "Mám dve deti."),
            react("Ste ženatý?", "Áno, mám manželku a syna.", "Áno, mám tridsať rokov.", "Nie, som kuchár."),
            react("Odkiaľ ste?", "Som z Vietnamu.", "Bývam tu päť rokov.", "Volám sa Minh."),
        ),
        writing = listOf(
            order("Bố mẹ tôi sống ở Việt Nam.", "Moji rodičia žijú vo Vietname."),
            order("Tôi có một anh trai và hai chị gái.", "Mám jedného brata a dve sestry."),
            order("Con gái tôi bốn tuổi.", "Moja dcéra má štyri roky."),
            write(
                "Viết 40–50 từ giới thiệu gia đình bạn: tên, tuổi, nghề nghiệp, nơi sống.",
                "Volám sa Minh a mám tridsaťpäť rokov. Som ženatý. Moja manželka sa volá Lan a pracuje v obchode. " +
                    "Máme dve deti, syna a dcéru. Syn má osem rokov a dcéra štyri roky. Bývame v Bratislave. " +
                    "Moji rodičia žijú vo Vietname.",
                "Có nêu tên và tuổi", "Dùng môj, moja đúng giống", "Có nói nơi sống", CHECK_LENGTH,
                words = 40..50,
            ),
        ),
        speaking = listOf(
            say("Volám sa Minh a som z Vietnamu.", "Tôi tên là Minh và tôi đến từ Việt Nam."),
            say("Som ženatý a mám dve deti.", "Tôi đã có vợ và có hai con."),
            say("Moja manželka pracuje v obchode.", "Vợ tôi làm việc ở cửa hàng."),
            talk(
                "Giám khảo hỏi: Povedzte niečo o vašej rodine. Hãy nói 5–6 câu.",
                "Mám malú rodinu. Som ženatý, moja manželka sa volá Lan. Máme dve deti. Syn má osem rokov a chodí do školy. " +
                    "Dcéra má štyri roky. Moji rodičia a brat žijú vo Vietname. Telefonujeme každý týždeň.",
                "Nói về vợ, chồng, con", "Nói tuổi hoặc nghề nghiệp", CHECK_SENTENCES,
            ),
            talk(
                "Mô tả tranh: Một gia đình bốn người ngồi ở bàn ăn tối. Người mẹ rót trà, hai đứa trẻ đang cười.",
                "Na obrázku vidím rodinu. Sú štyria: otec, mama a dve deti. Sedia pri stole a večerajú. " +
                    "Mama nalieva čaj. Deti sa smejú. Myslím si, že sú šťastní.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsDay(): List<Lesson> {
    val text = "Volám sa Tuan a pracujem v reštaurácii. Každý deň vstávam o šiestej. Raňajkujem doma a pijem čaj. " +
        "Do práce chodím električkou. Pracujem od ôsmej do štvrtej. Po práci nakupujem a varím večeru. " +
        "Večer sa učím slovenčinu alebo pozerám televíziu. Spať chodím o jedenástej."
    val clinic = "Dobrý deň, tu je zubná ambulancia. Ordinujeme v pondelok, utorok, štvrtok a piatok " +
        "od ôsmej do tretej. V stredu je zatvorené."
    val saturday = "Čo robíš v sobotu ráno? V sobotu dlho spím. Vstávam až o deviatej. " +
        "Potom idem na trh a kupujem zeleninu."
    return pack(
        "u1", "thì hiện tại",
        grammar = listOf(
            Info(
                "Thì hiện tại",
                "Động từ chia theo ngôi. Ba nhóm chính:\n" +
                    "• -ať: volať → volám, voláš, volá, voláme, voláte, volajú\n" +
                    "• -iť, -ieť: robiť → robím, robíš, robí, robíme, robíte, robia\n" +
                    "• -ovať: pracovať → pracujem, pracuješ, pracuje, pracujeme, pracujete, pracujú\n\n" +
                    "Động từ phản thân có sa hoặc si, luôn đứng ở vị trí thứ hai trong câu: Umývam sa. Ráno sa umývam.\n\n" +
                    "Giờ giấc: o siedmej (lúc 7 giờ), o pol ôsmej (lúc 7 rưỡi), ráno, na obed, večer. " +
                    "Od ôsmej do štvrtej: từ 8 giờ đến 4 giờ.",
            ),
            gap("Ja (pracovať) ___ v reštaurácii.", "pracujem"),
            gap("My (bývať) ___ v Bratislave.", "bývame"),
            gap("Čo (robiť) ___ ty večer?", "robíš"),
            q("Moja manželka ___ o šiestej.", "vstáva", "vstávam", "vstávajú"),
            q("Deti ___ do školy.", "chodia", "chodí", "chodíme"),
            q("Câu nào đúng trật tự từ?", "Ráno sa umývam.", "Ráno umývam sa.", "Sa ráno umývam."),
            gap("Oni (nakupovať) ___ v sobotu.", "nakupujú"),
            q("Vstávam ___ siedmej.", "o", "v", "na"),
        ),
        reading = listOf(
            read(text, "O koľkej vstáva Tuan?", "o šiestej", "o siedmej", "o ôsmej"),
            read(text, "Ako chodí do práce?", "električkou", "autobusom", "peši"),
            read(text, "Čo robí večer?", "Učí sa slovenčinu.", "Pracuje v reštaurácii.", "Nakupuje."),
            readTf(text, "Tuan raňajkuje v práci.", false),
            readTf(text, "Tuan pracuje osem hodín.", true),
        ),
        listening = listOf(
            hear(clinic, "Kedy je zatvorené?", "v stredu", "v piatok", "v pondelok"),
            hearGap(clinic, "Otvorené je od ôsmej do ___. (viết bằng số)", "3", "15", "tretej"),
            hear(saturday, "O koľkej vstáva v sobotu?", "o deviatej", "o siedmej", "o desiatej"),
            hear(saturday, "Kam ide potom?", "na trh", "do práce", "do školy"),
            react("O koľkej vstávate?", "O pol siedmej.", "V Bratislave.", "Autobusom."),
            react("Čo robíte cez víkend?", "Oddychujem a varím.", "O ôsmej ráno.", "Áno, ďakujem."),
        ),
        writing = listOf(
            order("Mỗi ngày tôi thức dậy lúc sáu giờ.", "Každý deň vstávam o šiestej."),
            order("Sau giờ làm tôi đi mua sắm.", "Po práci idem nakupovať."),
            order("Buổi tối tôi học tiếng Slovak.", "Večer sa učím slovenčinu."),
            write(
                "Viết 50–60 từ về một ngày bình thường của bạn: mấy giờ dậy, đi làm thế nào, buổi tối làm gì.",
                "Každý deň vstávam o šiestej. Raňajkujem doma a pijem kávu. Do práce chodím autobusom. " +
                    "Pracujem od ôsmej do piatej. Na obed jem v práci. Po práci nakupujem a potom varím večeru. " +
                    "Večer sa učím slovenčinu alebo telefonujem s rodinou. Cez víkend oddychujem a niekedy idem do mesta. " +
                    "Spať chodím o desiatej.",
                "Động từ ở ngôi tôi (-m)", "Có giờ giấc: o šiestej, od... do...", "Có ít nhất một động từ với sa", CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Každý deň vstávam o šiestej.", "Mỗi ngày tôi thức dậy lúc sáu giờ."),
            say("Do práce chodím autobusom.", "Tôi đi làm bằng xe buýt."),
            say("Večer sa učím slovenčinu.", "Buổi tối tôi học tiếng Slovak."),
            talk(
                "Giám khảo hỏi: Ako vyzerá váš deň? Hãy nói 5–6 câu.",
                "Vstávam o šiestej. Raňajkujem a idem do práce autobusom. Pracujem od ôsmej do štvrtej. " +
                    "Po práci nakupujem a varím. Večer som s rodinou a učím sa slovenčinu. Spať chodím o desiatej.",
                "Kể theo thứ tự thời gian", "Có giờ giấc", CHECK_SENTENCES,
            ),
            talk(
                "Mô tả tranh: Buổi sáng trong bếp. Một người đàn ông uống cà phê và đọc báo, " +
                    "người phụ nữ chuẩn bị bữa sáng, đồng hồ chỉ 7 giờ.",
                "Na obrázku vidím kuchyňu. Je ráno, sedem hodín. Muž sedí pri stole, pije kávu a číta noviny. " +
                    "Žena pripravuje raňajky. Myslím si, že potom idú do práce.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsHome(): List<Lesson> {
    val ad = "PRENÁJOM: Dvojizbový byt v Petržalke, 54 m², tretie poschodie, výťah. " +
        "V byte je kuchyňa s chladničkou a práčkou, kúpeľňa a balkón. Cena 650 eur mesačne plus energie. " +
        "Voľný od 1. marca. Zvieratá nie sú povolené. Tel.: 0900 123 456."
    val call = "Dobrý deň, volám kvôli bytu. Je ešte voľný? Áno, je voľný. Koľko stojí nájom? " +
        "Päťsto osemdesiat eur mesačne. Môžem prísť pozrieť zajtra o piatej? Áno, samozrejme."
    return pack(
        "u10", "cách 6, ở đâu",
        grammar = listOf(
            Info(
                "Cách 6 (lokál): ở đâu?",
                "Sau v (trong) và na (trên, ở) khi trả lời câu hỏi Kde? dùng cách 6.\n" +
                    "• Giống đực và trung thêm -e: byt → v byte, stôl → na stole, obchod → v obchode, mesto → v meste.\n" +
                    "• Sau k, g, h, ch dùng -u: park → v parku.\n" +
                    "• Giống cái -a thành -e: izba → v izbe, škola → v škole.\n" +
                    "• Giống cái sau phụ âm mềm -a thành -i: kuchyňa → v kuchyni, ulica → na ulici.\n" +
                    "• Giống trung -ie thành -í: poschodie → na poschodí, námestie → na námestí.\n\n" +
                    "Lưu ý: v Bratislave, v Košiciach, nhưng na Slovensku.",
            ),
            gap("Bývam v (byt) ___.", "byte"),
            gap("Mlieko je v (chladnička) ___.", "chladničke"),
            gap("Kniha je na (stôl) ___.", "stole"),
            gap("Varím v (kuchyňa) ___.", "kuchyni"),
            q("Bývame ___ Slovensku.", "na", "v", "do"),
            q("Deti sú v ___.", "škole", "škola", "školu"),
            gap("Pracujem v (obchod) ___.", "obchode"),
            q("Bývam na treťom ___.", "poschodí", "poschodie", "poschodia"),
        ),
        reading = listOf(
            read(ad, "Koľko izieb má byt?", "dve", "tri", "jednu"),
            read(ad, "Čo je v kuchyni?", "chladnička a práčka", "posteľ a skriňa", "len stôl"),
            read(ad, "Odkedy je byt voľný?", "od prvého marca", "od prvého mája", "hneď"),
            readTf(ad, "V byte môže bývať pes.", false),
            readTf(ad, "Cena 650 eur je už s energiami.", false),
            sign("Výťah nefunguje. Použite schody.", "v bytovom dome", "v reštaurácii", "v autobuse"),
        ),
        listening = listOf(
            hear(call, "Koľko stojí nájom?", "580 eur", "850 eur", "508 eur"),
            hear(call, "Kedy príde pozrieť byt?", "zajtra o piatej", "dnes o piatej", "zajtra o tretej"),
            hearGap(
                "Moja adresa je Hlavná ulica dvadsaťsedem, tretie poschodie.",
                "Hlavná ulica číslo ___ (viết bằng số)", "27",
            ),
            react("Kde bývate?", "V Bratislave, v Petržalke.", "Tri izby.", "Od marca."),
            react("Máte v byte práčku?", "Áno, je v kúpeľni.", "Áno, bývam sám.", "Nie, je to drahé."),
        ),
        writing = listOf(
            order("Tôi sống trong một căn hộ nhỏ ở Bratislava.", "Bývam v malom byte v Bratislave."),
            order("Trong bếp có tủ lạnh và máy giặt.", "V kuchyni je chladnička a práčka."),
            order("Căn hộ ở tầng ba.", "Byt je na treťom poschodí."),
            write(
                "Bạn muốn thuê căn hộ trong tin quảng cáo. Viết email 50–60 từ cho chủ nhà: " +
                    "giới thiệu bản thân, hỏi giá và hỏi khi nào có thể xem nhà.",
                "Dobrý deň, volám sa Minh Nguyen a hľadám byt v Bratislave. Videl som váš inzerát na internete. " +
                    "Mám záujem o dvojizbový byt v Petržalke. Je ešte voľný? Koľko stojí nájom s energiami? " +
                    "Pracujem v reštaurácii a bývam sám. Môžem prísť pozrieť byt v sobotu ráno? " +
                    "Ďakujem za odpoveď. S pozdravom Minh Nguyen",
                CHECK_EMAIL, "Có ít nhất hai câu hỏi", "Dùng ngôi lịch sự (váš, vy)", CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Bývam v dvojizbovom byte.", "Tôi sống trong căn hộ hai phòng."),
            say("Byt je na treťom poschodí.", "Căn hộ ở tầng ba."),
            say("Koľko stojí nájom?", "Tiền thuê nhà bao nhiêu?"),
            talk(
                "Giám khảo hỏi: Kde bývate? Opíšte váš byt.",
                "Bývam v Bratislave v malom byte. Byt má dve izby, kuchyňu a kúpeľňu. V obývačke je stôl, gauč a televízor. " +
                    "V spálni je posteľ a skriňa. Byt je na druhom poschodí. Páči sa mi, lebo je blízko centra.",
                "Nói nơi ở và số phòng", "Kể đồ đạc, dùng v, na + cách 6", CHECK_SENTENCES,
            ),
            talk(
                "Tình huống: Bạn gọi điện hỏi thuê nhà. Chào, nói bạn quan tâm căn hộ, hỏi giá và hẹn giờ xem.",
                "Dobrý deň, volám kvôli inzerátu. Mám záujem o váš byt. Je ešte voľný? Koľko stojí nájom? " +
                    "Môžem prísť pozrieť byt zajtra o piatej? Ďakujem, dovidenia.",
                CHECK_POLITE, "Hỏi giá", "Hẹn ngày giờ cụ thể",
            ),
        ),
    )
}

internal fun skillsFood(): List<Lesson> {
    val menu = "DENNÉ MENU – pondelok\nPolievka: slepačia s rezancami\n" +
        "1. Kurací rezeň so zemiakmi – 7,50 €\n2. Bravčové mäso s ryžou – 7,90 €\n" +
        "3. Zeleninové rizoto (bez mäsa) – 6,90 €\n" +
        "K menu dostanete polievku a vodu zadarmo. Menu podávame od 11.00 do 14.00."
    val orderTalk = "Dobrý deň, čo si dáte? Prosím si slepačiu polievku a kurací rezeň s ryžou. A na pitie? " +
        "Minerálku, prosím. Bude to všetko? Áno. Koľko platím? Deväť eur dvadsať."
    return pack(
        "u11", "cách 2, số lượng",
        grammar = listOf(
            Info(
                "Cách 2 (genitív)",
                "Dùng sau từ chỉ lượng và sau bez (không có), z (từ), do (vào), od (từ).\n" +
                    "• Giống cái -a thành -y: voda → fľaša vody, káva → šálka kávy. Sau phụ âm mềm thành -e: ryža → kilo ryže.\n" +
                    "• Giống đực chỉ đồ vật thường thêm -u: cukor → bez cukru, čaj → šálka čaju. " +
                    "Một số thêm -a: chlieb → kus chleba, syr → kus syra.\n" +
                    "• Giống trung -o thành -a: mlieko → liter mlieka, mäso → kilo mäsa.\n" +
                    "• Sau số 5 trở lên dùng cách 2 số nhiều: päť jabĺk, šesť vajec, desať eur.\n\n" +
                    "Gọi món dùng cách 4: Prosím si polievku a kávu. Dám si rezeň.\n" +
                    "S (với) đi với cách 7: čaj s citrónom, káva s mliekom.",
            ),
            gap("Kúpim si fľašu (voda) ___.", "vody"),
            gap("Prosím si kávu bez (cukor) ___.", "cukru"),
            gap("Potrebujem liter (mlieko) ___.", "mlieka"),
            gap("Dám si kilo (ryža) ___.", "ryže"),
            q("Kúpil som päť ___.", "jabĺk", "jablká", "jablko"),
            gap("Prosím si (polievka) ___.", "polievku"),
            q("Dám si čaj s ___.", "citrónom", "citrón", "citrónu"),
            q("To stojí desať ___.", "eur", "euro", "eurá"),
        ),
        reading = listOf(
            read(menu, "Ktoré jedlo je bez mäsa?", "zeleninové rizoto", "kurací rezeň", "bravčové mäso s ryžou"),
            read(menu, "Čo je zadarmo?", "polievka a voda", "káva", "dezert"),
            read(menu, "Dokedy podávajú menu?", "do druhej", "do jedenástej", "do štvrtej"),
            readTf(menu, "Najlacnejšie jedlo stojí 6,90 €.", true),
            sign("Platba kartou možná od 5 €.", "v reštaurácii alebo v obchode", "v škole", "u lekára"),
            sign("Spotrebujte do 12. 5.", "na potravinách", "na dverách", "na lístku na vlak"),
        ),
        listening = listOf(
            hear(orderTalk, "Čo si objednal na pitie?", "minerálku", "kávu", "pivo"),
            hear(orderTalk, "Koľko platí?", "9,20 €", "9,12 €", "19,20 €"),
            hearTf(orderTalk, "Zákazník si objednal rezeň so zemiakmi.", false),
            hearGap(
                "Dnes máme v akcii jablká. Kilo stojí jedno euro päťdesiat.",
                "Kilo jabĺk stojí ___ €. (viết bằng số)", "1,50", "1.50", "1,5", "1.5",
            ),
            react("Dáte si ešte niečo?", "Nie, ďakujem. Zaplatím.", "Áno, bolo to chutné.", "Dobrý deň."),
            react("Chutilo vám?", "Áno, bolo to výborné.", "Áno, prosím si účet.", "Nie, nie som hladný."),
        ),
        writing = listOf(
            order("Cho tôi một súp và một cà phê không đường.", "Prosím si polievku a kávu bez cukru."),
            order("Tôi muốn đặt bàn cho bốn người.", "Chcel by som rezervovať stôl pre štyri osoby."),
            order("Tôi không ăn thịt.", "Nejem mäso."),
            write(
                "Viết tin nhắn 40–50 từ mời bạn Peter đến nhà ăn tối: khi nào, ở đâu, bạn sẽ nấu món gì.",
                "Ahoj Peter, pozývam ťa v sobotu na večeru. Príď o šiestej k nám domov. Bývame na Hlavnej ulici 27. " +
                    "Uvarím vietnamskú polievku pho a jarné závitky. Máš rád kuracie mäso? Môžeš priniesť fľašu vína. " +
                    "Napíš mi, či prídeš. Teším sa! Minh",
                "Có ngày, giờ và địa chỉ", "Có tên món ăn", "Dùng ngôi thân mật (ty)", CHECK_LENGTH,
                words = 40..50,
            ),
        ),
        speaking = listOf(
            say("Prosím si jedálny lístok.", "Cho tôi xin thực đơn."),
            say("Dám si kurací rezeň s ryžou.", "Tôi lấy thịt gà chiên xù với cơm."),
            say("Zaplatím, prosím.", "Cho tôi thanh toán."),
            talk(
                "Tình huống: Bạn ở nhà hàng. Gọi một món súp, một món chính, đồ uống, rồi xin thanh toán.",
                "Dobrý deň. Prosím si jedálny lístok. Dám si paradajkovú polievku a kurací rezeň so zemiakmi. " +
                    "Na pitie si prosím minerálku. Ďakujem, bolo to veľmi chutné. Zaplatím, prosím. Môžem platiť kartou?",
                CHECK_POLITE, "Gọi món bằng Prosím si... hoặc Dám si...", "Xin thanh toán",
            ),
            talk(
                "Giám khảo hỏi: Aké jedlo máte rád? Čo varíte doma?",
                "Mám rád vietnamské jedlo, hlavne polievku pho. Doma varím často ryžu s mäsom a zeleninou. " +
                    "Slovenské jedlo mi tiež chutí, napríklad halušky. Na raňajky jem chlieb a pijem čaj. Nemám rád sladké jedlá.",
                "Dùng mám rád hoặc chutí mi", "Kể món nấu ở nhà", CHECK_SENTENCES,
            ),
        ),
    )
}
