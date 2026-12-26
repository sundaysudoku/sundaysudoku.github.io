package com.sundaysudoku.ahoj

internal fun skillsShopping(): List<Lesson> {
    val sale = "VÝPREDAJ v obchode Móda! Od pondelka do soboty zľava 30 % na všetky zimné bundy a topánky. " +
        "Tričká už od 5 eur. Pri nákupe nad 50 eur dostanete tašku zadarmo. " +
        "Otvorené máme od 9.00 do 20.00, v nedeľu zatvorené. Tovar môžete vrátiť do 14 dní s účtenkou."
    val shop = "Dobrý deň, môžem vám pomôcť? Áno, hľadám zimnú bundu, veľkosť M. Máme túto čiernu a túto modrú. " +
        "Koľko stojí tá modrá? Šesťdesiatdeväť eur, ale dnes je v zľave za päťdesiatdeväť. " +
        "Dobre, vezmem si ju. Môžem platiť kartou? Samozrejme."
    return pack(
        "u4", "cách 7 và so sánh",
        grammar = listOf(
            Info(
                "Cách 7 (inštrumentál) và so sánh",
                "Cách 7 trả lời câu hỏi bằng gì, với ai (čím, s kým).\n" +
                    "• Giống cái -a thành -ou: karta → kartou, mama → s mamou, električka → električkou.\n" +
                    "• Giống đực và trung thêm -om: autobus → autobusom, brat → s bratom, mlieko → s mliekom.\n\n" +
                    "So sánh hơn thêm -ší hoặc -ejší: lacný → lacnejší, drahý → drahší, nový → novší.\n" +
                    "Bất quy tắc: dobrý → lepší, zlý → horší, veľký → väčší, malý → menší.\n" +
                    "So sánh nhất thêm naj-: najlacnejší, najlepší.\n" +
                    "Tính từ so sánh vẫn đổi theo giống: lacnejší kabát, lacnejšia bunda, lacnejšie tričko.",
            ),
            gap("Platím (karta) ___.", "kartou"),
            gap("Idem do obchodu s (brat) ___.", "bratom"),
            gap("Kávu s (mlieko) ___, prosím.", "mliekom"),
            q("Táto bunda je ___ ako tamtá.", "lacnejšia", "lacná", "najlacnejšia"),
            q("Máte ___ veľkosť? Táto je mi malá.", "väčšiu", "menšiu", "veľkú"),
            gap("Cestujem (autobus) ___.", "autobusom"),
            q("Toto je ___ obchod v meste.", "najlepší", "lepší", "dobrý"),
            q("Tieto topánky sú ___ ako tie čierne.", "drahšie", "drahé", "najdrahšie"),
        ),
        reading = listOf(
            read(sale, "Na čo je zľava 30 %?", "na zimné bundy a topánky", "na tričká", "na všetko"),
            read(sale, "Kedy je obchod zatvorený?", "v nedeľu", "v sobotu", "v pondelok"),
            read(sale, "Čo potrebujete, keď chcete vrátiť tovar?", "účtenku", "kartu", "tašku"),
            readTf(sale, "Tašku zadarmo dostane každý zákazník.", false),
            sign("Skúšobné kabínky – najviac 3 kusy.", "v obchode s oblečením", "v lekárni", "na stanici"),
            sign("Pokladňa 5 – len platba kartou.", "v supermarkete", "v knižnici", "v parku"),
        ),
        listening = listOf(
            hear(shop, "Akú veľkosť hľadá?", "M", "L", "S"),
            hear(shop, "Koľko stojí modrá bunda dnes?", "59 eur", "69 eur", "49 eur"),
            hearTf(shop, "Zákazník platí v hotovosti.", false),
            hearGap(
                "Vážení zákazníci, obchod zatvárame o dvadsať minút, o ôsmej večer.",
                "Obchod zatvárajú o ___ večer. (viết bằng số)", "8", "20", "ôsmej",
            ),
            react("Môžem vám pomôcť?", "Áno, hľadám tričko.", "Áno, ďakujem, dovidenia.", "Je to príliš drahé."),
            react("Platíte kartou alebo v hotovosti?", "Kartou, prosím.", "Áno, platím.", "Veľkosť M."),
        ),
        writing = listOf(
            order("Tôi có thể trả bằng thẻ không?", "Môžem platiť kartou?"),
            order("Cái áo khoác này rẻ hơn cái kia.", "Táto bunda je lacnejšia ako tamtá."),
            order("Tôi muốn trả lại đôi giày này.", "Chcel by som vrátiť tieto topánky."),
            write(
                "Bạn mua giày trên mạng nhưng giày bị nhỏ. Viết email 50–60 từ cho cửa hàng: " +
                    "mua gì, vấn đề gì, bạn muốn đổi cỡ lớn hơn.",
                "Dobrý deň, minulý týždeň som si vo vašom internetovom obchode kúpil čierne topánky, veľkosť 41. " +
                    "Bohužiaľ, sú mi malé. Chcel by som ich vymeniť za väčšiu veľkosť, číslo 42. Je to možné? " +
                    "Topánky som nenosil a mám účtenku. Prosím, napíšte mi, ako ich mám poslať späť. " +
                    "Ďakujem. S pozdravom Minh Nguyen",
                CHECK_EMAIL, "Nói rõ đã mua gì và vấn đề", "Nêu yêu cầu bằng Chcel by som...", CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Hľadám zimnú bundu.", "Tôi đang tìm áo khoác mùa đông."),
            say("Máte väčšiu veľkosť?", "Bạn có cỡ lớn hơn không?"),
            say("Môžem si to vyskúšať?", "Tôi có thể mặc thử không?"),
            talk(
                "Tình huống: Bạn ở cửa hàng quần áo, muốn mua áo khoác. Hỏi cỡ, màu, giá và cách thanh toán.",
                "Dobrý deň, hľadám zimnú bundu. Máte veľkosť L? Páči sa mi táto modrá. Môžem si ju vyskúšať? " +
                    "Je mi dobrá. Koľko stojí? Je v zľave? Dobre, vezmem si ju. Môžem platiť kartou? Ďakujem, dovidenia.",
                CHECK_POLITE, "Hỏi cỡ và giá", "Nói quyết định mua: Vezmem si ju",
            ),
            talk(
                "Mô tả tranh: Trong siêu thị. Một phụ nữ đẩy xe hàng có rau và bánh mì, " +
                    "một đứa bé chỉ vào kệ sô-cô-la, phía sau là quầy thanh toán.",
                "Na obrázku je supermarket. Žena nakupuje. Má vozík a v ňom zeleninu a chlieb. Vedľa nej je dieťa. " +
                    "Dieťa chce čokoládu. Vzadu vidím pokladňu a ľudí. Myslím si, že nakupujú na víkend.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsCity(): List<Lesson> {
    val notice = "OZNAM PRE CESTUJÚCICH: Od 3. do 10. júna električka číslo 4 nepremáva pre opravu trate. " +
        "Namiesto nej jazdí náhradný autobus X4. Autobus stojí na všetkých zastávkach električky. " +
        "Cestovné lístky platia aj v náhradnom autobuse. Ďakujeme za pochopenie."
    val train = "Vážení cestujúci, osobný vlak z Trnavy do Bratislavy bude meškať približne pätnásť minút. " +
        "Vlak príde na tretie nástupište. Ospravedlňujeme sa."
    val way = "Prepáčte, ako sa dostanem na hlavnú stanicu? Choďte rovno po tejto ulici, " +
        "na druhej križovatke zabočte doprava. Stanica je vedľa pošty. Je to ďaleko? Nie, asi desať minút pešo."
    return pack(
        "u6", "đi đâu, mệnh lệnh",
        grammar = listOf(
            Info(
                "Đi đâu? và câu mệnh lệnh",
                "Hỏi Kam? (đi đâu):\n" +
                    "• do + cách 2 cho nơi kín, thành phố, đất nước: do obchodu, do školy, do Bratislavy.\n" +
                    "• na + cách 4 cho nơi mở, cơ quan, sự kiện: na stanicu, na poštu, na námestie, na koncert.\n" +
                    "• k + cách 3 khi đến chỗ một người: k lekárovi, k mame.\n\n" +
                    "So với Kde? (ở đâu) dùng cách 6: som v škole, som na stanici.\n\n" +
                    "Mệnh lệnh lịch sự kết thúc bằng -te: choďte (hãy đi), zabočte (hãy rẽ), prejdite (hãy đi qua), " +
                    "vystúpte (hãy xuống xe), počkajte (hãy đợi). Với bạn bè bỏ -te: choď, zaboč, počkaj.\n\n" +
                    "Hướng: doprava (sang phải), doľava (sang trái), rovno (thẳng).",
            ),
            q("Idem ___ obchodu.", "do", "na", "k"),
            q("Idem ___ poštu.", "na", "do", "v"),
            q("Zajtra idem ___ lekárovi.", "k", "do", "na"),
            gap("Cestujem do (Bratislava) ___.", "Bratislavy"),
            gap("Idem na (stanica) ___.", "stanicu"),
            q("___ rovno a potom doľava.", "Choďte", "Idete", "Ísť"),
            q("Teraz som ___ stanici.", "na", "do", "k"),
            gap("Deti idú do (škola) ___.", "školy"),
        ),
        reading = listOf(
            read(notice, "Prečo električka nepremáva?", "opravujú trať", "je sviatok", "je zlé počasie"),
            read(notice, "Čo jazdí namiesto električky číslo 4?", "autobus X4", "električka X4", "nič"),
            readTf(notice, "V autobuse potrebujete nový lístok.", false),
            readTf(notice, "Autobus stojí na tých istých zastávkach.", true),
            sign("Nástupište 2 – vlak do Košíc mešká 20 minút.", "na železničnej stanici", "na letisku", "v električke"),
            sign("Označte si cestovný lístok.", "v autobuse", "v obchode", "v banke"),
        ),
        listening = listOf(
            hear(train, "Kam ide vlak?", "do Bratislavy", "do Trnavy", "do Košíc"),
            hearGap(train, "Vlak mešká ___ minút. (viết bằng số)", "15"),
            hear(train, "Na ktoré nástupište príde vlak?", "na tretie", "na prvé", "na piate"),
            hearTf(way, "Na druhej križovatke treba zabočiť doľava.", false),
            hear(way, "Kde je stanica?", "vedľa pošty", "oproti banke", "za mostom"),
            react("Prepáčte, kde je zastávka autobusu?", "Hneď za rohom, vľavo.", "O piatej.", "Jeden lístok, prosím."),
            react("Kedy ide ďalší autobus do centra?", "O desať minút.", "Na druhej zastávke.", "Dve eurá."),
        ),
        writing = listOf(
            order("Hãy đi thẳng rồi rẽ trái ở ngã tư.", "Choďte rovno a na križovatke zabočte doľava."),
            order("Tôi đi làm bằng xe điện.", "Do práce chodím električkou."),
            order("Tàu đi Košice trễ hai mươi phút.", "Vlak do Košíc mešká dvadsať minút."),
            write(
                "Bạn của bạn sắp đến thăm. Viết tin nhắn 50–60 từ chỉ đường từ ga tàu đến nhà bạn.",
                "Ahoj Peter, teším sa, že prídeš. Zo stanice choď autobusom číslo 93. Vystúp na tretej zastávke, " +
                    "volá sa Námestie. Potom choď rovno asi sto metrov a pri banke zaboč doľava. " +
                    "Bývam na Hlavnej ulici 27, na druhom poschodí. Cesta trvá asi dvadsať minút. " +
                    "Zavolaj mi, keď budeš na stanici. Minh",
                "Có phương tiện và trạm xuống", "Dùng mệnh lệnh: choď, vystúp, zaboč", "Có địa chỉ", CHECK_LENGTH,
                words = 50..60,
            ),
        ),
        speaking = listOf(
            say("Prepáčte, ako sa dostanem na stanicu?", "Xin lỗi, tôi đến nhà ga bằng cách nào?"),
            say("Jeden lístok do Košíc, prosím.", "Cho tôi một vé đi Košice."),
            say("Z ktorého nástupišťa ide vlak?", "Tàu chạy từ sân ga nào?"),
            talk(
                "Tình huống: Bạn ở quầy vé ga tàu. Mua vé đi Košice ngày mai, hỏi giờ tàu chạy, giá và sân ga.",
                "Dobrý deň. Prosím si jeden lístok do Košíc na zajtra. O koľkej ide ranný vlak? " +
                    "Koľko stojí lístok? Z ktorého nástupišťa vlak odchádza? Ďakujem pekne, dovidenia.",
                CHECK_POLITE, "Nói điểm đến và ngày đi", "Hỏi giờ, giá, sân ga",
            ),
            talk(
                "Mô tả tranh: Trạm xe buýt trong thành phố. Vài người đang đợi, một người đàn ông nhìn đồng hồ, " +
                    "xe buýt số 39 đang đến, trời mưa.",
                "Na obrázku je autobusová zastávka v meste. Ľudia čakajú na autobus. Jeden muž sa pozerá na hodinky. " +
                    "Myslím si, že autobus mešká. Vpravo prichádza autobus číslo 39. Prší a ľudia majú dáždniky.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsHealth(): List<Lesson> {
    val hours = "MUDr. Jana Kováčová – všeobecný lekár\n" +
        "Ordinačné hodiny: pondelok až štvrtok 7.00 – 13.00, piatok 7.00 – 11.00.\n" +
        "Odber krvi: denne 7.00 – 8.00.\n" +
        "Na vyšetrenie sa objednajte telefonicky alebo cez internet. Prineste si kartu poistenca. " +
        "Pri horúčke a kašli noste, prosím, rúško."
    val doctor = "Dobrý deň, čo vás trápi? Dobrý deň, pán doktor. Už tri dni ma bolí hrdlo a mám kašeľ. " +
        "Máte aj horúčku? Áno, včera večer som mal tridsaťosem päť. Dobre. Predpíšem vám sirup a tabletky. " +
        "Tabletky užívajte trikrát denne po jedle. Príďte na kontrolu v pondelok."
    return pack(
        "u5", "bolí ma, phải và có thể",
        grammar = listOf(
            Info(
                "Bolí ma... và động từ khuyết thiếu",
                "Bolí ma hlava: nghĩa đen là đầu làm tôi đau. Nhiều chỗ đau dùng số nhiều: Bolia ma nohy.\n" +
                    "Đại từ cách 4: ma (tôi), ťa (bạn), ho (anh ấy), ju (cô ấy), nás, vás, ich.\n" +
                    "Đại từ cách 3: mi, ti, mu, jej, nám, vám, im. Je mi zle (tôi thấy mệt). Je mi zima (tôi lạnh).\n\n" +
                    "Động từ khuyết thiếu + nguyên mẫu:\n" +
                    "• musieť (phải): musím, musíš, musí, musíme, musíte, musia\n" +
                    "• môcť (có thể): môžem, môžeš, môže, môžeme, môžete, môžu\n" +
                    "• nesmieť (không được phép): nesmiem, nesmieš, nesmie\n" +
                    "• mať (nên): Máte piť veľa vody.\n\n" +
                    "Uống thuốc: užívať liek, trikrát denne (ba lần mỗi ngày), po jedle (sau khi ăn), pred jedlom (trước khi ăn).",
            ),
            q("___ ma hlava.", "Bolí", "Bolia", "Bolím"),
            q("___ ma zuby.", "Bolia", "Bolí", "Bolím"),
            q("Je ___ zle.", "mi", "ma", "ja"),
            gap("(musieť, ja) ___ ísť k lekárovi.", "musím"),
            q("Tu ___ fajčiť.", "nesmiete", "nemusíte", "nemáte"),
            gap("(môcť, vy) ___ prísť zajtra?", "môžete"),
            q("Syna bolí hrdlo. Bolí ___ hrdlo.", "ho", "mu", "on"),
            q("Liek užívajte trikrát ___.", "denne", "deň", "dní"),
        ),
        reading = listOf(
            read(hours, "Kedy lekárka pracuje najkratšie?", "v piatok", "v pondelok", "vo štvrtok"),
            read(hours, "Kedy je odber krvi?", "od siedmej do ôsmej", "od siedmej do jednej", "len v piatok"),
            read(hours, "Čo si máte priniesť?", "kartu poistenca", "lieky", "peniaze"),
            readTf(hours, "Na vyšetrenie môžete prísť bez objednania.", false),
            sign("Lieky na predpis vydávame pri okienku 2.", "v lekárni", "v pekárni", "na pošte"),
            sign("Užívajte dvakrát denne po jedle.", "na lieku", "na dverách obchodu", "na cestovnom lístku"),
        ),
        listening = listOf(
            hear(doctor, "Čo bolí pacienta?", "hrdlo", "hlava", "brucho"),
            hearGap(doctor, "Pacienta bolí hrdlo už ___ dni. (viết bằng số)", "3", "tri"),
            hear(doctor, "Ako často má užívať tabletky?", "trikrát denne", "dvakrát denne", "raz denne"),
            hearTf(doctor, "Pacient má prísť na kontrolu v piatok.", false),
            react("Čo vás bolí?", "Bolí ma brucho.", "Mám sa dobre.", "Som alergický."),
            react("Máte kartu poistenca?", "Áno, nech sa páči.", "Áno, mám horúčku.", "Nie, nebolí."),
        ),
        writing = listOf(
            order("Tôi bị đau họng đã ba ngày.", "Už tri dni ma bolí hrdlo."),
            order("Tôi cần đặt lịch khám bác sĩ.", "Potrebujem sa objednať k lekárovi."),
            order("Hãy uống thuốc ba lần mỗi ngày sau khi ăn.", "Užívajte liek trikrát denne po jedle."),
            write(
                "Bạn bị ốm và không thể đi làm. Viết tin nhắn 40–50 từ cho sếp: bị gì, đi bác sĩ khi nào, khi nào đi làm lại.",
                "Dobrý deň, pán Kováč, dnes nemôžem prísť do práce. Som chorý. Mám horúčku a bolí ma hrdlo. " +
                    "O deviatej idem k lekárovi. Myslím si, že budem doma do piatka. V pondelok prídem do práce. " +
                    "Potvrdenie od lekára prinesiem. Ďakujem za pochopenie. Minh Nguyen",
                "Nói triệu chứng: bolí ma..., mám...", "Nói khi nào đi làm lại", "Lịch sự: Dobrý deň, ďakujem", CHECK_LENGTH,
                words = 40..50,
            ),
        ),
        speaking = listOf(
            say("Potrebujem sa objednať k lekárovi.", "Tôi cần đặt lịch khám bác sĩ."),
            say("Už tri dni mám horúčku a kašeľ.", "Tôi bị sốt và ho đã ba ngày."),
            say("Ako často mám užívať tento liek?", "Tôi phải uống thuốc này bao lâu một lần?"),
            talk(
                "Tình huống: Bạn gọi điện đến phòng khám để đặt lịch. Nói tên, triệu chứng, hỏi giờ khám sớm nhất.",
                "Dobrý deň, volám sa Minh Nguyen. Potrebujem sa objednať k pani doktorke. Bolí ma brucho a mám horúčku. " +
                    "Kedy môžem prísť? Zajtra o ôsmej? Áno, to mi vyhovuje. Mám si niečo priniesť? " +
                    "Dobre, prinesiem kartu poistenca. Ďakujem, dovidenia.",
                CHECK_POLITE, "Nói tên và triệu chứng", "Hỏi và xác nhận giờ hẹn",
            ),
            talk(
                "Mô tả tranh: Phòng chờ ở phòng khám. Một phụ nữ ho, một ông cụ đọc tạp chí, " +
                    "y tá đứng ở cửa gọi bệnh nhân.",
                "Na obrázku je čakáreň u lekára. Sedia tam ľudia a čakajú. Žena kašle, asi je chorá. " +
                    "Starý pán číta časopis. Pri dverách stojí sestrička a volá pacienta. Myslím si, že ľudia čakajú dlho.",
                CHECK_PICTURE_1, CHECK_PICTURE_2, CHECK_PICTURE_3,
            ),
        ),
    )
}

internal fun skillsWork(): List<Lesson> {
    val job = "HĽADÁME kuchára alebo kuchárku do ázijskej reštaurácie v centre Košíc. " +
        "Ponúkame prácu na plný úväzok, plat 1 200 eur mesačne a obed zadarmo. " +
        "Požadujeme prax minimálne dva roky a základy slovenčiny. Pracuje sa od utorka do soboty. " +
        "Životopis pošlite na praca@restauracia.sk do 30. apríla."
    val office = "Dobrý deň, prišiel som predĺžiť povolenie na pobyt. Dobrý deň. Máte pas, fotografiu a pracovnú zmluvu? " +
        "Áno, tu sú. Ešte potrebujem potvrdenie o ubytovaní. To nemám so sebou. " +
        "Prineste ho, prosím, do piatka. Tu vyplňte tento formulár a podpíšte sa."
    val hoa = "Volám sa Hoa. Pracujem ako predavačka v obchode s potravinami. " +
        "Pracujem päť dní v týždni, od siedmej do tretej. Práca sa mi páči, lebo mám dobrých kolegov."
    return pack(
        "u7", "lịch sự, chcel by som",
        grammar = listOf(
            Info(
                "Lịch sự: vy và chcel by som",
                "Với người lạ, ở cơ quan và nơi làm việc dùng ngôi vy: Kde pracujete? Môžete mi pomôcť?\n\n" +
                    "Điều kiện cách để nói lịch sự: dạng quá khứ + by.\n" +
                    "• Chcel by som (nam), Chcela by som (nữ): tôi muốn...\n" +
                    "• Mohli by ste...? Bạn có thể... được không?\n" +
                    "• Potreboval by som (nam), Potrebovala by som (nữ): tôi cần...\n\n" +
                    "Nghề nghiệp: Pracujem ako kuchár. Som predavačka.\n\n" +
                    "Giấy tờ: vyplniť formulár (điền đơn), podpísať (ký), priniesť doklady (mang giấy tờ), " +
                    "podať žiadosť (nộp đơn), predĺžiť pobyt (gia hạn cư trú). " +
                    "Mệnh lệnh lịch sự: vyplňte, podpíšte sa, prineste, počkajte.",
            ),
            q("Pán Novák, kde ___?", "pracujete", "pracuješ", "pracujem"),
            q("Minh hovorí: ___ by som predĺžiť pobyt.", "Chcel", "Chcem", "Chcieť"),
            q("___ by ste mi pomôcť?", "Mohli", "Môžete", "Môcť"),
            q("Pracujem ___ kuchár.", "ako", "na", "pre"),
            q("Tu sa, prosím, ___.", "podpíšte", "podpísať", "podpisujem"),
            q("Musíte ___ tento formulár.", "vyplniť", "vyplňte", "vyplním"),
            q("Lan hovorí: ___ by som sa opýtať.", "Chcela", "Chcel", "Chceli"),
            gap("(môcť, vy) ___ to zopakovať?", "môžete"),
        ),
        reading = listOf(
            read(job, "Akú prácu ponúkajú?", "kuchár", "čašník", "predavač"),
            read(job, "Aká prax je potrebná?", "najmenej dva roky", "žiadna", "päť rokov"),
            read(job, "Čo treba poslať?", "životopis", "pas", "fotografiu"),
            readTf(job, "V nedeľu a v pondelok sa nepracuje.", true),
            sign("Stránkové hodiny: pondelok a streda 8.00 – 15.00.", "na úrade", "v kine", "v reštaurácii"),
            sign("Vezmite si poradové číslo a počkajte.", "na cudzineckej polícii", "v parku", "v autobuse"),
        ),
        listening = listOf(
            hear(office, "Prečo prišiel na úrad?", "predĺžiť pobyt", "kúpiť lístok", "hľadať prácu"),
            hear(office, "Čo mu chýba?", "potvrdenie o ubytovaní", "pas", "fotografia"),
            hearTf(office, "Musí vyplniť formulár.", true),
            hear(hoa, "Kde pracuje Hoa?", "v obchode s potravinami", "v reštaurácii", "v škole"),
            hearGap(hoa, "Hoa pracuje ___ dní v týždni. (viết bằng số)", "5", "päť"),
            react("Aké je vaše zamestnanie?", "Pracujem ako kuchár.", "Bývam v Bratislave päť rokov.", "Áno, mám čas."),
            react("Môžete to, prosím, vyplniť?", "Áno, samozrejme. Máte pero?", "Áno, som z Vietnamu.", "Nie, nie som hladný."),
        ),
        writing = listOf(
            order("Tôi muốn gia hạn giấy phép cư trú.", "Chcel by som predĺžiť povolenie na pobyt."),
            order("Tôi làm đầu bếp trong một nhà hàng đã ba năm.", "Tri roky pracujem ako kuchár v reštaurácii."),
            order("Bạn có thể giúp tôi được không?", "Mohli by ste mi pomôcť?"),
            write(
                "Bạn muốn ứng tuyển vị trí đầu bếp trong tin tuyển dụng. Viết email 60–70 từ: " +
                    "giới thiệu, kinh nghiệm, trình độ tiếng Slovak, khi nào có thể bắt đầu.",
                "Dobrý deň, volám sa Minh Nguyen a mám tridsaťpäť rokov. Píšem vám, lebo mám záujem o prácu kuchára " +
                    "vo vašej reštaurácii. Som z Vietnamu a na Slovensku žijem päť rokov. " +
                    "Štyri roky som pracoval ako kuchár v Bratislave. Hovorím po slovensky na úrovni A2 a trochu po anglicky. " +
                    "Môžem začať od mája. V prílohe posielam životopis. Teším sa na vašu odpoveď. S pozdravom Minh Nguyen",
                CHECK_EMAIL, "Có kinh nghiệm làm việc (thì quá khứ)", "Nói khi nào bắt đầu được", CHECK_LENGTH,
                words = 60..70,
            ),
        ),
        speaking = listOf(
            say("Chcel by som predĺžiť povolenie na pobyt.", "Tôi muốn gia hạn giấy phép cư trú."),
            say("Pracujem ako kuchár v reštaurácii.", "Tôi làm đầu bếp trong nhà hàng."),
            say("Prepáčte, môžete to zopakovať?", "Xin lỗi, bạn có thể nhắc lại không?"),
            talk(
                "Giám khảo hỏi: Kde pracujete? Čo robíte v práci?",
                "Pracujem ako kuchár vo vietnamskej reštaurácii v Bratislave. Pracujem tam tri roky. " +
                    "Do práce chodím o deviatej a končím o šiestej. Varím polievky a hlavné jedlá. " +
                    "Mám dobrých kolegov a práca sa mi páči. Vo Vietname som pracoval v hoteli.",
                "Nói nghề và nơi làm", "Nói giờ làm, công việc cụ thể", CHECK_SENTENCES,
            ),
            talk(
                "Tình huống: Bạn ở phòng cảnh sát ngoại kiều, muốn gia hạn cư trú. " +
                    "Chào, nói mục đích, hỏi cần giấy tờ gì và khi nào xong.",
                "Dobrý deň. Chcel by som predĺžiť povolenie na pobyt. Aké doklady potrebujem? " +
                    "Mám pas, pracovnú zmluvu a potvrdenie o ubytovaní. Musím vyplniť formulár? Kde sa mám podpísať? " +
                    "Kedy bude nový doklad hotový? Ďakujem pekne, dovidenia.",
                CHECK_POLITE, "Nói mục đích bằng Chcel by som...", "Hỏi về giấy tờ và thời gian",
            ),
        ),
    )
}
