package com.sundaysudoku.ahoj

internal fun skillsPast(): List<Lesson> {
    val email = "Ahoj Zuzka, ako sa máš? Minulý víkend som bola s rodinou vo Vysokých Tatrách. " +
        "V sobotu sme išli na Štrbské pleso. Počasie bolo krásne, svietilo slnko. " +
        "Obedovali sme v malej reštaurácii a jedli sme halušky. V nedeľu pršalo, tak sme boli v aquaparku. " +
        "Deťom sa to veľmi páčilo. Domov sme prišli v nedeľu večer. Pozdravujem, Lan"
    val peter = "Ahoj Peter, čo si robil včera? Dopoludnia som pracoval a poobede som bol s manželkou v meste. " +
        "Kúpili sme darček pre syna. A večer? Večer sme boli v kine. Film bol veľmi dobrý."
    val hoa = "Volám sa Hoa. Na Slovensko som prišla v roku dvetisíc devätnásť. " +
        "Najprv som bývala v Nitre, teraz bývam v Bratislave."
    return pack(
        "u2", "thì quá khứ",
        grammar = listOf(
            Info(
                "Thì quá khứ",
                "Bỏ -ť của động từ nguyên mẫu rồi thêm:\n" +
                    "• -l (nam), -la (nữ), -lo (trung), -li (số nhiều): robiť → robil, robila, robilo, robili.\n\n" +
                    "Ngôi 1 và 2 cần trợ động từ byť: som, si, sme, ste. Ngôi 3 không có.\n" +
                    "• ja: robil som, robila som\n• ty: robil si, robila si\n• on: robil, ona: robila\n" +
                    "• my: robili sme\n• vy: robili ste\n• oni: robili\n\n" +
                    "Som, si, sme, ste đứng ở vị trí thứ hai: Včera som pracoval. Pracoval som včera.\n" +
                    "Phủ định thêm ne- vào động từ chính: nerobil som.\n\n" +
                    "Bất quy tắc: ísť → išiel, išla, išli; byť → bol, bola, boli; mať → mal; " +
                    "jesť → jedol, jedla, jedli; môcť → mohol, mohla; prísť → prišiel, prišla.",
            ),
            gap("Včera som (pracovať, nam) ___.", "pracoval"),
            gap("Lan (byť) ___ včera doma.", "bola"),
            q("My ___ boli v kine.", "sme", "som", "ste"),
            q("Peter ___ do práce autobusom.", "išiel", "išla", "išli"),
            gap("Deti (jesť) ___ polievku.", "jedli"),
            q("Jana, čo ___ robila cez víkend?", "si", "som", "sme"),
            q("Včera ___ nepracoval, bol som chorý.", "som", "si", "je"),
            gap("Minulý rok sme (bývať) ___ v Košiciach.", "bývali"),
        ),
        reading = listOf(
            read(email, "Kde bola Lan minulý víkend?", "vo Vysokých Tatrách", "v Bratislave", "vo Vietname"),
            read(email, "Aké bolo počasie v sobotu?", "svietilo slnko", "pršalo", "snežilo"),
            read(email, "Čo robili v nedeľu?", "boli v aquaparku", "išli na Štrbské pleso", "boli doma"),
            read(email, "Čo jedli v reštaurácii?", "halušky", "polievku", "rezeň"),
            readTf(email, "Lan bola v Tatrách sama.", false),
        ),
        listening = listOf(
            hear(peter, "S kým bol Peter v meste?", "s manželkou", "so synom", "sám"),
            hear(peter, "Čo kúpili?", "darček pre syna", "lístky do kina", "jedlo"),
            hear(peter, "Kde boli večer?", "v kine", "v reštaurácii", "doma"),
            hearGap(hoa, "Hoa prišla na Slovensko v roku ___. (viết bằng số)", "2019"),
            hear(hoa, "Kde bývala najprv?", "v Nitre", "v Bratislave", "v Košiciach"),
            react("Čo ste robili cez víkend?", "Bol som s rodinou na výlete.", "Budem pracovať.", "Každý deň vstávam o šiestej."),
            react("Kedy ste prišli na Slovensko?", "Pred piatimi rokmi.", "O piatej.", "Budúci rok."),
        ),
        writing = listOf(
            order("Hôm qua tôi đã làm việc đến sáu giờ.", "Včera som pracoval do šiestej."),
            order("Cuối tuần trước chúng tôi đã đi dã ngoại.", "Minulý víkend sme boli na výlete."),
            order("Tôi đến Slovakia năm năm trước.", "Na Slovensko som prišiel pred piatimi rokmi."),
            write(
                "Viết email 60–70 từ cho bạn kể về cuối tuần trước: đi đâu, với ai, làm gì, thời tiết thế nào.",
                "Ahoj Peter, ako sa máš? Minulý víkend som bol s rodinou v Banskej Štiavnici. Išli sme autom. " +
                    "V sobotu sme sa prechádzali po meste a obedovali sme v peknej reštaurácii. " +
                    "Počasie bolo dobré, bolo teplo a svietilo slnko. V nedeľu sme boli pri jazere a deti plávali. " +
                    "Večer sme prišli domov. Bol to krásny výlet. A čo si robil ty? Minh",
                "Động từ ở thì quá khứ với som, sme", "Có nơi chốn, người đi cùng, thời tiết", CHECK_EMAIL, CHECK_LENGTH,
                words = 60..70,
            ),
        ),
        speaking = listOf(
            say("Včera som pracoval do šiestej.", "Hôm qua tôi đã làm việc đến sáu giờ."),
            say("Minulý víkend sme boli na výlete.", "Cuối tuần trước chúng tôi đã đi dã ngoại."),
            say("Na Slovensko som prišiel pred piatimi rokmi.", "Tôi đến Slovakia năm năm trước."),
            talk(
                "Giám khảo hỏi: Čo ste robili včera?",
                "Včera som vstal o šiestej. Ráno som išiel do práce autobusom. Pracoval som do štvrtej. " +
                    "Po práci som bol v obchode a kúpil som zeleninu a mäso. Večer som varil večeru " +
                    "a potom som sa učil slovenčinu. Spať som išiel o jedenástej.",
                "Tất cả động từ ở thì quá khứ", "Som đứng ở vị trí thứ hai", CHECK_SENTENCES,
            ),
            talk(
                "Giám khảo hỏi: Kde ste boli na dovolenke? Hãy kể 5–6 câu ở thì quá khứ.",
                "Minulý rok v lete som bol na dovolenke vo Vietname. Bol som tam tri týždne s manželkou a deťmi. " +
                    "Navštívili sme mojich rodičov. Jedli sme veľa dobrého jedla. Bolo veľmi teplo. " +
                    "Deťom sa páčilo more. Bola to pekná dovolenka.",
                "Nói đi đâu, khi nào, với ai", "Có một câu nhận xét: Bolo to...", CHECK_SENTENCES,
            ),
        ),
    )
}

internal fun skillsFuture(): List<Lesson> {
    val picnic = "Milí kolegovia, v piatok 14. júna bude firemný piknik pri jazere Zlaté piesky. " +
        "Začíname o štvrtej poobede. Firma zaplatí jedlo a nápoje. Môžete priniesť rodinu. " +
        "Budeme grilovať, hrať futbal a volejbal. Ak bude pršať, piknik bude o týždeň neskôr. " +
        "Napíšte mi do stredy, či prídete a koľko vás bude. Ďakujem, Katarína"
    val weekend = "Ahoj Jana, čo budeš robiť cez víkend? V sobotu budem upratovať a v nedeľu pôjdem k rodičom do Trnavy. " +
        "A ty? Ja pôjdem v sobotu na futbal a v nedeľu budem doma. Tak sa uvidíme v pondelok v práci."
    val forecast = "Predpoveď počasia na zajtra: ráno bude hmla, cez deň bude slnečno " +
        "a teploty vystúpia na dvadsaťštyri stupňov. Večer bude pršať."
    return pack(
        "u3", "thì tương lai",
        grammar = listOf(
            Info(
                "Thì tương lai",
                "Có hai cách:\n" +
                    "1) Động từ chưa hoàn thành: byť ở tương lai + nguyên mẫu.\n" +
                    "budem, budeš, bude, budeme, budete, budú + pracovať → Zajtra budem pracovať.\n\n" +
                    "2) Động từ hoàn thành: dạng hiện tại đã mang nghĩa tương lai, không dùng budem.\n" +
                    "kúpim (tôi sẽ mua), napíšem (tôi sẽ viết), zavolám (tôi sẽ gọi), prídem (tôi sẽ đến), urobím (tôi sẽ làm).\n\n" +
                    "Động từ đi: ísť → pôjdem, pôjdeš, pôjde, pôjdeme, pôjdete, pôjdu.\n" +
                    "Byť: budem doma (tôi sẽ ở nhà). Không nói budem byť.\n\n" +
                    "Dự định: Chcem + nguyên mẫu, Plánujem + nguyên mẫu.\n" +
                    "Điều kiện: Ak bude pršať, zostanem doma (nếu trời mưa, tôi sẽ ở nhà).",
            ),
            q("Zajtra ___ pracovať.", "budem", "som", "bol"),
            gap("V sobotu (ísť, ja) ___ do kina.", "pôjdem"),
            q("Čo ___ robiť cez víkend?", "budeš", "si", "bol si"),
            q("Budúci týždeň ___ doma.", "budeme", "budeme byť", "sme boli"),
            gap("Zajtra ti (zavolať, ja) ___.", "zavolám"),
            q("Deti ___ v lete u starých rodičov.", "budú", "bude", "budeme"),
            q("Večer ___ mame e-mail.", "napíšem", "budem napísať", "napísal"),
            gap("Kedy (prísť, ty) ___?", "prídeš"),
        ),
        reading = listOf(
            read(picnic, "Kedy bude piknik?", "v piatok o štvrtej", "v stredu o štvrtej", "v sobotu ráno"),
            read(picnic, "Kto zaplatí jedlo?", "firma", "kolegovia", "Katarína"),
            read(picnic, "Čo sa stane, ak bude pršať?", "piknik bude o týždeň neskôr", "piknik bude v reštaurácii", "piknik nebude"),
            read(picnic, "Dokedy treba odpovedať?", "do stredy", "do piatka", "do 14. júna"),
            readTf(picnic, "Na piknik môžu prísť aj deti a manželia.", true),
        ),
        listening = listOf(
            hear(weekend, "Čo bude Jana robiť v sobotu?", "upratovať", "pracovať", "cestovať"),
            hear(weekend, "Kam pôjde Jana v nedeľu?", "k rodičom do Trnavy", "na futbal", "do práce"),
            hearTf(weekend, "V pondelok sa uvidia v práci.", true),
            hearGap(forecast, "Zajtra bude ___ stupňov. (viết bằng số)", "24"),
            hear(forecast, "Kedy bude pršať?", "večer", "ráno", "cez deň"),
            react("Prídete zajtra na stretnutie?", "Áno, prídem o deviatej.", "Áno, bol som tam.", "Včera som nemal čas."),
            react("Čo budete robiť v lete?", "Pôjdem na dovolenku do Vietnamu.", "Bol som pri mori.", "V lete je teplo."),
        ),
        writing = listOf(
            order("Ngày mai tôi sẽ làm việc từ tám giờ.", "Zajtra budem pracovať od ôsmej."),
            order("Thứ bảy chúng tôi sẽ đi xem phim.", "V sobotu pôjdeme do kina."),
            order("Tôi sẽ gọi cho bạn tối nay.", "Zavolám ti dnes večer."),
            write(
                "Katarína mời bạn dự buổi dã ngoại của công ty vào thứ sáu. Viết email trả lời 60–70 từ: " +
                    "cảm ơn, bạn sẽ đến, đi cùng ai, bạn sẽ mang gì, hỏi một câu.",
                "Dobrý deň, Katarína, ďakujem za pozvanie na firemný piknik. Rád prídem. " +
                    "Prídem s manželkou a dvoma deťmi, spolu budeme štyria. Prinesiem vietnamské jarné závitky a ovocie. " +
                    "Deti sa tešia na futbal. Chcem sa opýtať, či je pri jazere parkovisko. Pôjdeme totiž autom. " +
                    "Manželka upečie koláč. Ešte raz ďakujem za pozvanie. Teším sa na piatok. S pozdravom Minh",
                "Có lời cảm ơn", "Động từ ở thì tương lai: prídem, prinesiem, budeme", "Có một câu hỏi", CHECK_LENGTH,
                words = 60..70,
            ),
        ),
        speaking = listOf(
            say("Zajtra budem pracovať od ôsmej.", "Ngày mai tôi sẽ làm việc từ tám giờ."),
            say("V sobotu pôjdeme do kina.", "Thứ bảy chúng tôi sẽ đi xem phim."),
            say("Čo budete robiť cez víkend?", "Cuối tuần bạn sẽ làm gì?"),
            talk(
                "Giám khảo hỏi: Čo budete robiť cez víkend?",
                "V sobotu ráno budem dlho spať. Potom pôjdem nakupovať a uvarím obed. " +
                    "Poobede pôjdeme s rodinou do parku. Večer budeme pozerať film. V nedeľu navštívime kamarátov. " +
                    "Ak bude pekne, pôjdeme na výlet.",
                "Dùng budem + nguyên mẫu", "Dùng pôjdem cho việc đi", CHECK_SENTENCES,
            ),
            talk(
                "Giám khảo hỏi: Aké máte plány do budúcnosti?",
                "Chcem zostať na Slovensku. Budúci rok chcem urobiť skúšku zo slovenčiny. Plánujem nájsť lepšiu prácu. " +
                    "Chcel by som si otvoriť malú reštauráciu. Moje deti budú chodiť do slovenskej školy. " +
                    "V lete pôjdeme na dovolenku do Vietnamu.",
                "Dùng chcem, plánujem, chcel by som", "Có mốc thời gian: budúci rok, v lete", CHECK_SENTENCES,
            ),
        ),
    )
}

internal fun skillsFreeTime(): List<Lesson> {
    val cinema = "KINO MLADOSŤ – program na sobotu\n" +
        "15.00 Zvieratká v meste – animovaný film pre deti, slovenský dabing, vstupné 5 €\n" +
        "17.30 Dlhá cesta – rodinná komédia, 7 €\n" +
        "20.00 Noc v Tatrách – slovenská dráma, anglické titulky, 7 €\n" +
        "Študenti a seniori majú zľavu 2 €. Lístky kupujte online alebo v pokladni hodinu pred filmom."
    val course = "KURZ SLOVENČINY pre cudzincov, úroveň A2. Kurz je každý utorok a štvrtok od 18.00 do 19.30. " +
        "Začíname 5. septembra. Cena je 180 eur za tri mesiace. " +
        "Na konci kurzu môžete urobiť skúšku a dostanete certifikát. Prihláste sa e-mailom."
    val hobby = "Čo robíš vo voľnom čase, Tomáš? Veľmi rád športujem. V utorok a vo štvrtok hrám futbal " +
        "a cez víkend chodím plávať. A máš rád hudbu? Áno, rád počúvam hudbu, ale nehrám na nič. A ty? " +
        "Ja rada čítam a chodím do kina."
    val tickets = "Dobrý deň, chcel by som dva lístky na film Dlhá cesta o pol šiestej. Nech sa páči. " +
        "Rad sedem, miesta štyri a päť. Štrnásť eur, prosím."
    return pack(
        "u12", "sở thích",
        grammar = listOf(
            Info(
                "Sở thích: rád, páči sa mi, chutí mi",
                "• rád (nam), rada (nữ), radi (số nhiều) + động từ đã chia: Rád čítam. Rada varím. Radi cestujeme.\n" +
                    "• mať rád + cách 4: Mám rád futbal. Mám rada hudbu.\n" +
                    "• páči sa mi + cách 1, cho thứ mình nhìn, nghe, trải nghiệm: Páči sa mi Bratislava. " +
                    "Số nhiều: Páčia sa mi slovenské hory.\n" +
                    "• chutí mi + cách 1, cho đồ ăn uống: Chutí mi káva.\n" +
                    "• Phủ định: nerád, nemám rád, nepáči sa mi.\n\n" +
                    "Câu hỏi hay gặp: Čo rád robíte? Čo robíte vo voľnom čase? Aké máte záľuby?\n\n" +
                    "Hrať + cách 4 cho môn thể thao: hrám futbal. Hrať na + cách 6 cho nhạc cụ: hrám na gitare.",
            ),
            q("Lan hovorí: ___ varím.", "Rada", "Rád", "Radi"),
            q("Minh hovorí: ___ plávam.", "Rád", "Rada", "Radi"),
            q("___ sa mi tento film.", "Páči", "Páčia", "Mám rád"),
            q("___ sa mi slovenské hory.", "Páčia", "Páči", "Chutí"),
            gap("Mám rád (hudba) ___.", "hudbu"),
            q("My ___ cestujeme.", "radi", "rád", "rada"),
            q("V sobotu hrám ___.", "futbal", "na futbal", "futbale"),
            gap("Vo voľnom čase (čítať, ja) ___ knihy.", "čítam"),
        ),
        reading = listOf(
            read(cinema, "Ktorý film je vhodný pre malé deti?", "Zvieratká v meste", "Dlhá cesta", "Noc v Tatrách"),
            read(cinema, "Koľko zaplatí študent za film o 20.00?", "5 €", "7 €", "2 €"),
            read(cinema, "Kedy otvárajú pokladňu?", "hodinu pred filmom", "ráno o ôsmej", "po filme"),
            readTf(cinema, "Film o 20.00 má anglické titulky.", true),
            read(course, "Koľkokrát do týždňa je kurz?", "dvakrát", "raz", "trikrát"),
            readTf(course, "Kurz trvá tri mesiace.", true),
        ),
        listening = listOf(
            hear(hobby, "Kedy hrá Tomáš futbal?", "v utorok a vo štvrtok", "cez víkend", "každý deň"),
            hearTf(hobby, "Tomáš hrá na gitare.", false),
            hear(hobby, "Čo rada robí žena?", "číta a chodí do kina", "športuje", "varí"),
            hearGap(tickets, "Lístky stoja spolu ___ eur. (viết bằng số)", "14"),
            hear(tickets, "Koľko lístkov kupuje?", "dva", "jeden", "štyri"),
            react("Čo rád robíte vo voľnom čase?", "Rád plávam a čítam.", "V sobotu o piatej.", "Áno, mám rád."),
            react("Pôjdeš s nami v sobotu do kina?", "Áno, rád. O koľkej?", "Áno, bol som.", "Film bol dobrý."),
        ),
        writing = listOf(
            order("Lúc rảnh tôi thích đọc sách.", "Vo voľnom čase rád čítam knihy."),
            order("Tôi thích bộ phim này.", "Tento film sa mi páči."),
            order("Tôi học tiếng Slovak hai lần một tuần.", "Dvakrát do týždňa sa učím slovenčinu."),
            write(
                "Bạn muốn đăng ký khóa tiếng Slovak A2 trong thông báo. Viết email 50–60 từ: " +
                    "giới thiệu, trình độ hiện tại, hỏi về sách và cách thanh toán.",
                "Dobrý deň, volám sa Minh Nguyen a som z Vietnamu. Chcel by som sa prihlásiť na kurz slovenčiny, " +
                    "úroveň A2, od 5. septembra. Slovenčinu sa učím jeden rok a mám certifikát A1. " +
                    "Potrebujem na kurz učebnicu? Môžem zaplatiť prevodom na účet? " +
                    "Prosím, pošlite mi viac informácií. Ďakujem. S pozdravom Minh Nguyen",
                CHECK_EMAIL, "Nói rõ muốn đăng ký khóa nào", "Có ít nhất hai câu hỏi", CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Vo voľnom čase rád čítam a plávam.", "Lúc rảnh tôi thích đọc sách và bơi."),
            say("Páči sa mi slovenská hudba.", "Tôi thích nhạc Slovak."),
            say("Dva lístky na film o ôsmej, prosím.", "Cho tôi hai vé xem phim lúc tám giờ."),
            talk(
                "Giám khảo hỏi: Čo robíte vo voľnom čase?",
                "Vo voľnom čase rád varím a počúvam hudbu. Cez víkend chodím s rodinou do parku alebo na výlet. " +
                    "Niekedy hrám s kamarátmi futbal. Večer rád pozerám filmy. " +
                    "Tiež sa učím slovenčinu, dvakrát do týždňa chodím na kurz.",
                "Dùng rád hoặc rada + động từ", "Có từ chỉ tần suất: niekedy, cez víkend", CHECK_SENTENCES,
            ),
            talk(
                "Mô tả tranh: Công viên ngày chủ nhật. Trẻ em chơi bóng, một cặp đôi ngồi trên ghế dài ăn kem, " +
                    "một người chạy bộ với con chó, trời nắng.",
                "Na obrázku je park. Je nedeľa a svieti slnko. Deti hrajú futbal. Na lavičke sedia muž a žena a jedia zmrzlinu. " +
                    "Vzadu beží muž so psom. Všetci majú voľný čas. Páči sa mi tento obrázok, lebo ľudia sú veselí.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsWeather(): List<Lesson> {
    val forecast = "POČASIE NA VÍKEND. V sobotu bude na celom Slovensku slnečno a teplo, teploty 24 až 28 stupňov. " +
        "Ideálny deň na výlet alebo kúpanie. V nedeľu sa počasie zmení. Od rána bude zamračené " +
        "a poobede príde dážď a búrky. Ochladí sa na 17 stupňov. " +
        "Na horách bude fúkať silný vietor, turistom odporúčame zostať doma."
    val opinion = "Ako sa ti páči Slovensko? Veľmi. Je to malá, ale pekná krajina. Páčia sa mi hory a staré mestá. " +
        "A počasie? V lete je príjemne, ale zima je pre mňa príliš studená. Vo Vietname je teplejšie."
    val flat = "Môj nový byt je väčší ako starý. Má tri izby a veľký balkón. " +
        "Je ale drahší, platím sedemsto eur mesačne."
    return pack(
        "u8", "tính từ và thời tiết",
        grammar = listOf(
            Info(
                "Tính từ và thời tiết",
                "Tính từ đổi đuôi theo giống của danh từ:\n" +
                    "• giống đực -ý: nový byt, pekný deň\n" +
                    "• giống cái -á: nová bunda, pekná žena\n" +
                    "• giống trung -é: nové auto, pekné počasie\n" +
                    "• số nhiều -é cho đồ vật, -í cho người nam: nové byty, noví kolegovia\n\n" +
                    "So sánh: väčší ako (lớn hơn), taký veľký ako (lớn bằng), najväčší (lớn nhất).\n\n" +
                    "Thời tiết: Je teplo. Je zima. Je horúco. Svieti slnko. Prší. Sneží. Fúka vietor. Je zamračené. " +
                    "Vonku je dvadsať stupňov.\n" +
                    "Bốn mùa: na jar (mùa xuân), v lete (mùa hè), na jeseň (mùa thu), v zime (mùa đông).",
            ),
            q("Mám ___ auto.", "nové", "nový", "nová"),
            q("To je ___ bunda.", "pekná", "pekný", "pekné"),
            q("Dnes je ___ počasie.", "pekné", "pekný", "pekná"),
            gap("Bratislava je (veľký, so sánh hơn) ___ ako Nitra.", "väčšia"),
            q("V zime často ___.", "sneží", "svieti horúce slnko", "je horúco"),
            q("___ lete je teplo.", "V", "Na", "Do"),
            q("___ jeseň často prší.", "Na", "V", "Do"),
            q("Môj byt je ___ ako tvoj.", "menší", "malý", "najmenší"),
        ),
        reading = listOf(
            read(forecast, "Aké počasie bude v sobotu?", "slnečno a teplo", "dážď", "zima a vietor"),
            read(forecast, "Kedy príde dážď?", "v nedeľu poobede", "v sobotu ráno", "v nedeľu ráno"),
            read(forecast, "Čo odporúčajú turistom v nedeľu?", "zostať doma", "ísť na hory", "ísť sa kúpať"),
            readTf(forecast, "V nedeľu bude teplejšie ako v sobotu.", false),
            sign("Pozor, šmykľavá podlaha!", "v obchode alebo na chodbe", "na lieku", "na jedálnom lístku"),
            sign("Pri búrke nevstupujte do lesa.", "pri turistickom chodníku", "v kine", "v lekárni"),
        ),
        listening = listOf(
            hear(opinion, "Čo sa mu páči na Slovensku?", "hory a staré mestá", "zima", "veľké mestá"),
            hearTf(opinion, "Zima na Slovensku sa mu páči.", false),
            hear(opinion, "Kde je teplejšie?", "vo Vietname", "na Slovensku", "v horách"),
            hearGap(flat, "Za byt platí ___ eur. (viết bằng số)", "700"),
            hear(flat, "Aký je nový byt?", "väčší a drahší", "menší a lacnejší", "starší"),
            react("Aké je dnes počasie?", "Je zima a prší.", "Je pondelok.", "Mám sa dobre."),
            react("Ako sa vám páči Bratislava?", "Páči sa mi, je to pekné mesto.", "Bývam tu tri roky.", "Idem autobusom."),
        ),
        writing = listOf(
            order("Hôm nay trời lạnh và có gió.", "Dnes je zima a fúka vietor."),
            order("Căn hộ mới của tôi lớn hơn căn cũ.", "Môj nový byt je väčší ako starý."),
            order("Mùa hè ở Slovakia ấm áp.", "V lete je na Slovensku teplo."),
            write(
                "Mô tả tranh bằng 50–60 từ: Mùa đông ở thành phố. Tuyết rơi, ba đứa trẻ đắp người tuyết trước một ngôi nhà, " +
                    "một người phụ nữ mặc áo khoác đỏ dắt chó đi dạo.",
                "Na obrázku je mesto v zime. Sneží a je zima. Pred domom sú tri deti. Stavajú veľkého snehuliaka a smejú sa. " +
                    "Majú teplé bundy a čiapky. Vpravo ide žena v červenom kabáte. Má malého psa. " +
                    "Vzadu vidím domy a stromy, všetko je biele. Myslím si, že je víkend, lebo deti nie sú v škole. " +
                    "Obrázok sa mi páči.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, "Có thời tiết và mùa", CHECK_PICTURE_3, CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Dnes je pekne a svieti slnko.", "Hôm nay trời đẹp và có nắng."),
            say("V zime je na Slovensku zima a sneží.", "Mùa đông ở Slovakia lạnh và có tuyết."),
            say("Môj nový byt je väčší ako starý.", "Căn hộ mới của tôi lớn hơn căn cũ."),
            talk(
                "Giám khảo hỏi: Aké počasie je vo Vietname a aké na Slovensku?",
                "Vo Vietname je teplejšie ako na Slovensku. V lete je tam veľmi horúco a často prší. Sneh tam nie je. " +
                    "Na Slovensku sú štyri ročné obdobia. V zime je zima a sneží. Mám rád jar, lebo je teplo a všetko kvitne.",
                "Có so sánh: teplejšie ako", "Nói về ít nhất hai mùa", CHECK_SENTENCES,
            ),
            talk(
                "Giám khảo hỏi: Opíšte vaše mesto alebo miesto, kde bývate.",
                "Bývam v Bratislave. Je to hlavné mesto Slovenska. Mesto nie je veľmi veľké, ale je pekné. " +
                    "V centre je staré mesto a hrad. Cez mesto tečie rieka Dunaj. Sú tu dobré obchody a reštaurácie. " +
                    "Páči sa mi tu, ale byty sú drahé.",
                "Dùng tính từ đúng giống", "Nói điều bạn thích và không thích", CHECK_SENTENCES,
            ),
        ),
    )
}
