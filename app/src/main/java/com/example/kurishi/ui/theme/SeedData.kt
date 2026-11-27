package com.example.kurishi

object SeedData {

    val courses: List<Course> = listOf(
        Course(
            id = 1,
            title = "Kotlin asoslari",
            description = "Kotlin dasturlash tilining boshlangich tushunchalari",
            emoji = "💻",
            lessons = listOf(
                Lesson(
                    id = 101, title = "Ozgaruvchilar", topic = "val va var", emoji = "📦",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+variables+val+var",
                    text = """
                        Kotlinda ozgaruvchi ikkita kalit sozdan biri bilan elon qilinadi.

                        val — qiymati bir marta beriladi va keyin ozgarmaydi.
                        var — qiymatini keyin ozgartirish mumkin.

                        Misol:
                        val nom = "Ali"
                        var yosh = 20
                        yosh = 21

                        Turni kopincha yozish shart emas, Kotlin uni qiymatdan ozi aniqlaydi.
                    """.trimIndent()
                ),
                Lesson(
                    id = 102, title = "Funksiyalar", topic = "fun kalit sozi", emoji = "⚙️",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+functions+tutorial",
                    text = """
                        Funksiya qayta ishlatish mumkin bolgan kod bolagidir. fun kalit sozi bilan elon qilinadi.

                        fun qosh(a: Int, b: Int): Int {
                            return a + b
                        }

                        Chaqirish: qosh(2, 3) natijasi 5 boladi.
                        Qiymat qaytarmaydigan funksiyada qaytish turi yozilmaydi.
                    """.trimIndent()
                ),
                Lesson(
                    id = 103, title = "Shartlar va sikllar", topic = "if, for, when", emoji = "🔁",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+if+for+when",
                    text = """
                        Shart: if (yosh >= 18) { ... } else { ... }

                        Sikl: for (i in 1..3) { println(i) }
                        Bu sikl 1, 2 va 3 sonlarini chiqaradi.

                        when — bir nechta variantdan birini tanlash uchun qulay konstruksiya.
                        switch orniga ishlatiladi.
                    """.trimIndent()
                ),
                Lesson(
                    id = 104, title = "Klasslar va OOP", topic = "class, object, data class", emoji = "🏗️",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+classes+oop+tutorial",
                    text = """
                        Klass — obyekt yaratish uchun qolip.

                        class Odam(val nom: String, var yosh: Int) {
                            fun salomlash() = println("Salom, men ${'$'}{nom}!")
                        }

                        val ali = Odam("Ali", 20)
                        ali.salomlash()

                        data class avtomatik equals, hashCode va toString yaratadi.
                        object yagona nusxa (singleton) yaratadi.
                    """.trimIndent()
                ),
                Lesson(
                    id = 105, title = "To'plamlar", topic = "List, Map, Set", emoji = "📋",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+collections+list+map+set",
                    text = """
                        List — tartiblangan elementlar royxati.
                        val royxat = listOf(1, 2, 3)
                        val ozgaruvchan = mutableListOf(1, 2, 3)

                        Map — kalit-qiymat juftliklari.
                        val xarita = mapOf("ali" to 20, "vali" to 25)

                        Set — takrorlanmaydigan elementlar.
                        val toplam = setOf(1, 2, 2, 3) // faqat 3 element boladi

                        filter, map, forEach kabi funksiyalar bilan ishlash mumkin.
                    """.trimIndent()
                ),
                Lesson(
                    id = 106, title = "Null xavfsizligi", topic = "?, !!, ?., ?:", emoji = "🛡️",
                    videoUrl = "https://www.youtube.com/results?search_query=kotlin+null+safety+tutorial",
                    text = """
                        Kotlin null xatolarini kompilyatsiya vaqtida oldini oladi.

                        val x: String? = null  // null bolishi mumkin
                        val y: String = "Salom" // null bolishi mumkin emas

                        Xavfsiz chaqiruv: x?.length  (null bolsa chaqirmaydi)
                        Elvis operatori: x ?: "standart"  (null bolsa standart qiymat)
                        Majburiy: x!!.length  (null bolsa xato tashlaydi)

                        let bilan: x?.let { println(it) }
                    """.trimIndent()
                )
            ),
            questions = listOf(
                Question("Qiymati keyin ozgarmaydigan ozgaruvchi qaysi kalit soz bilan elon qilinadi?", listOf("var", "val", "let", "const"), 1),
                Question("var bilan elon qilingan ozgaruvchining qiymatini ozgartirish mumkinmi?", listOf("Yoq", "Ha", "Faqat funksiya ichida", "Faqat bir marta"), 1),
                Question("Kotlinda ozgaruvchi turini yozish majburiy?", listOf("Ha, doim", "Yoq, Kotlin ozi aniqlaydi", "Faqat Int uchun", "Faqat String uchun"), 1),
                Question("val x = 5 — bu qanday tur?", listOf("Double", "String", "Int", "Boolean"), 2),
                Question("val va var orasidagi asosiy farq nima?", listOf("val tezroq ishlaydi", "var faqat raqamlar uchun", "val ozgarmas, var ozgaruvchan", "Farqi yoq"), 2),
                Question("Kotlinda funksiya qaysi kalit soz bilan elon qilinadi?", listOf("function", "def", "fun", "func"), 2),
                Question("Qiymat qaytarmaydigan funksiyada qaytish turi nima?", listOf("void", "null", "Unit yoki yozilmaydi", "Nothing"), 2),
                Question("fun f(a: Int, b: Int = 5) — b parametri standart qiymati nima?", listOf("0", "null", "5", "1"), 2),
                Question("return kalit sozi nimani bajaradi?", listOf("Funksiyani ochiradi", "Funksiyani chaqiradi", "Funksiyadan qiymat qaytaradi", "Parametr beradi"), 2),
                Question("for (i in 1..5) — bu sikl necha marta ishlaydi?", listOf("4", "5", "6", "1"), 1),
                Question("for (i in 1 until 5) — bu sikl necha marta ishlaydi?", listOf("5", "4", "3", "6"), 1),
                Question("break kalit sozi nima qiladi?", listOf("Siklni davom ettiradi", "Sikldan chiqadi", "Funksiyani toxtatadi", "Keyingi iteratsiyaga otadi"), 1),
                Question("continue kalit sozi nima qiladi?", listOf("Sikldan chiqadi", "Funksiyani chaqiradi", "Joriy iteratsiyani otkazib keyingisiga otadi", "Hech narsa"), 2),
                Question("when Kotlinda nimaning orni bosadi?", listOf("for", "while", "switch", "if"), 2),
                Question("Kotlinda class nima?", listOf("Funksiya", "Ozgaruvchi", "Obyekt sxemasi", "Modul"), 2),
                Question("data class nima beradi?", listOf("Hech narsa qoshimcha", "equals hashCode toString copy avtomatik yaratadi", "Faqat toString", "Faqat copy"), 1),
                Question("object kalit sozi nima yaratadi?", listOf("Kop nusxa", "Yagona nusxa singleton", "Abstract klass", "Interface"), 1),
                Question("interface nima?", listOf("Konkret klass", "Shartnoma: qanday metodlar bolishi kerakligini belgilaydi", "Ozgaruvchi turi", "Funksiya"), 1),
                Question("listOf(1,2,3) — bu qanday toplam?", listOf("Ozgaruvchan royxat", "Ozgarmas royxat", "Toplam", "Xarita"), 1),
                Question("mutableListOf() — listOf() dan farqi nima?", listOf("Farqi yoq", "mutableListOf elementlar qoshish va ochirish mumkin", "mutableListOf faqat raqamlar uchun", "mutableListOf sekinroq"), 1),
                Question("val r = listOf(10,20,30) — r[1] nima?", listOf("10", "20", "30", "null"), 1),
                Question("mapOf — bu nima?", listOf("Royxat", "Kalit-qiymat juftligi", "Toplam", "Qator"), 1),
                Question("setOf(1,1,2,2) — nechta element boladi?", listOf("4", "2", "1", "0"), 1),
                Question("list.filter — nima qiladi?", listOf("Saralaydi", "Shartga mos elementlarni qaytaradi", "Hisoblaydi", "Ochiradi"), 1),
                Question("list.map — nima qiladi?", listOf("Filtrlaydi", "Har bir elementni ozgartiradi", "Saralaydi", "Yigadi"), 1),
                Question("?. operatori nima qiladi?", listOf("Majburiy chaqiruv", "Null bolsa chaqirmaydi", "Xatoni tashlaydi", "Hech narsa"), 1),
                Question("!! operatori nima qiladi?", listOf("Null bolsa xato tashlaydi", "Null ni 0 ga aylantiradi", "Ikki marta chaqiradi", "Null tekshirmaydi"), 0),
                Question("?: Elvis operatori nima qiladi?", listOf("Ikki sonni qoshadi", "Null bolsa standart qiymat beradi", "Ikki qiymatni solishtiradi", "Null qiladi"), 1),
                Question("val x: Int? = null — ? belgisi nimani bildiradi?", listOf("Majburiy emas", "Ozgaruvchi null bolishi mumkin", "Xato belgi", "Savol"), 1),
                Question("suspend funksiya nima?", listOf("Oddiy funksiya", "Koroutin ichida toxtatilishi va davom ettirilishi mumkin bolgan funksiya", "Lambda", "Interface metodi"), 1),
                Question("@Composable annotatsiya nima uchun?", listOf("Funksiyani tezlashtiradi", "UI elementi ekanini bildiradi", "Test uchun", "Null qollab-quvvatlaydi"), 1),
                Question("remember nima qiladi?", listOf("Ozgaruvchini bazaga saqlaydi", "Recomposition paytida qiymatni eslab qoladi", "Internet sorov yuboradi", "Faylga yozadi"), 1),
                Question("LazyColumn va Column farqi?", listOf("Farqi yoq", "LazyColumn katta royxatlar uchun faqat korinadigan elementlarni chizadi", "Column tezroq", "LazyColumn faqat raqamlar uchun"), 1),
                Question("Kotlin null-safety nima beradi?", listOf("Hech narsa", "NullPointerException xatolarini kompilyatsiya vaqtida oldini oladi", "Dasturni tezlashtiradi", "Faqat Android uchun"), 1),
                Question("extension funksiya nima?", listOf("Mavjud klassni meros qilib oladi", "Mavjud klassga yangi funksiya qoshadi klassni ozgartirmasdan", "Lambda turi", "Interfeys"), 1),
                Question("Lambda nima?", listOf("Oddiy funksiya", "Nom berilmagan funksiya ifodasi", "Klass", "Interfeys"), 1),
                Question("list.forEach — nima qiladi?", listOf("Filtrlaydi", "Har bir element uchun blokni bajaradi", "Saralaydi", "Hisoblaydi"), 1),
                Question("is kalit sozi nima qiladi?", listOf("Qiymat beradi", "Tur tekshiradi", "Nusxa kochiradi", "Ochiradi"), 1),
                Question("as kalit sozi nima qiladi?", listOf("Solishtiradi", "Turni ozgartiradi cast", "Nusxa kochiradi", "Null qiladi"), 1),
                Question("Kotlin skript faylining kengaytmasi qanday?", listOf(".java", ".py", ".kt", ".js"), 2)
            )
        ),
        Course(
            id = 2,
            title = "Matematika: algebra asoslari",
            description = "Tenglamalar, foizlar va kvadrat ildiz",
            emoji = "➗",
            lessons = listOf(
                Lesson(
                    id = 201, title = "Tenglamalar", topic = "Chiziqli tenglama", emoji = "⚖️",
                    videoUrl = "https://www.youtube.com/results?search_query=chiziqli+tenglamalar",
                    text = """
                        Bir nomaumli chiziqli tenglama ax + b = c korinishida boladi.

                        Yechish uchun nomaumni bir tomonga, sonlarni ikkinchi tomonga otkazamiz.

                        Misol: 2x + 4 = 10
                        2x = 10 - 4
                        2x = 6
                        x = 3
                    """.trimIndent()
                ),
                Lesson(
                    id = 202, title = "Foizlar", topic = "Sonning foizini topish", emoji = "💯",
                    videoUrl = "https://www.youtube.com/results?search_query=foizlar+matematika",
                    text = """
                        Foiz — sonning yuzdan bir ulushi.

                        Sonning foizini topish: son x foiz / 100.

                        Misol: 200 ning 15 foizi = 200 x 15 / 100 = 30.

                        Foiz oshishi: yangi / eski x 100 - 100.
                        Foiz kamayishi: (eski - yangi) / eski x 100.
                    """.trimIndent()
                ),
                Lesson(
                    id = 203, title = "Kvadrat va ildiz", topic = "Darajaga kotarish", emoji = "√",
                    videoUrl = "https://www.youtube.com/results?search_query=kvadrat+ildiz",
                    text = """
                        Sonning kvadrati — uni oziga kopaytirish: 5 kv = 25.

                        Kvadrat ildiz teskari amal: 49 ning kvadrat ildizi 7, chunki 7 x 7 = 49.

                        Kub: 2 ning kubi = 2 x 2 x 2 = 8.
                        Daraja: a ning n-darajasi = a ni n marta oziga kopaytirish.
                    """.trimIndent()
                ),
                Lesson(
                    id = 204, title = "Kasrlar", topic = "Oddiy va onlik kasrlar", emoji = "🔢",
                    videoUrl = "https://www.youtube.com/results?search_query=kasrlar+matematika+uzbek",
                    text = """
                        Oddiy kasr: surat / maxraj (masalan 3/4).

                        Kasrlarni qoshish: maxrajlar teng bolishi kerak.
                        1/4 + 2/4 = 3/4

                        Kasrlarni kopaytirish: surat x surat / maxraj x maxraj.
                        2/3 x 3/4 = 6/12 = 1/2

                        Onlik kasr: 0.75 = 3/4, 0.5 = 1/2, 0.25 = 1/4.
                    """.trimIndent()
                ),
                Lesson(
                    id = 205, title = "Geometriya asoslari", topic = "Yuzalar va perimetrlar", emoji = "📐",
                    videoUrl = "https://www.youtube.com/results?search_query=geometriya+yuzasi+perimetri",
                    text = """
                        Kvadrat: yuzasi = tomon x tomon, perimetri = 4 x tomon.

                        Tortburchak: yuzasi = uzunlik x kenglik, perimetri = 2 x (uzunlik + kenglik).

                        Uchburchak: yuzasi = asos x balandlik / 2.

                        Doira: yuzasi = pi x r x r, uzunligi = 2 x pi x r.
                        pi taxminan 3.14 ga teng.

                        Pifagor teoremasi: a kv + b kv = c kv (togri burchakli uchburchak).
                    """.trimIndent()
                ),
                Lesson(
                    id = 206, title = "Statistika asoslari", topic = "Orta, Moda, Median", emoji = "📊",
                    videoUrl = "https://www.youtube.com/results?search_query=statistika+orta+moda+median",
                    text = """
                        Orta arifmetik: barcha sonlar yigindisini sonlar soniga bolish.
                        2+4+6 / 3 = 4.

                        Moda: eng kop takrorlanadigan son.
                        1,2,2,3,4 da moda = 2.

                        Median: tartibga solingan qatordagi orta son.
                        1,3,5,7,9 da median = 5.

                        Diapazon: eng katta - eng kichik son.
                    """.trimIndent()
                )
            ),
            questions = listOf(
                Question("2x + 4 = 10 tenglamada x nimaga teng?", listOf("2", "3", "4", "6"), 1),
                Question("3x - 6 = 9 tenglamada x nimaga teng?", listOf("3", "4", "5", "6"), 2),
                Question("x + 7 = 15 tenglamada x nimaga teng?", listOf("6", "7", "8", "22"), 2),
                Question("5x = 25 tenglamada x nimaga teng?", listOf("4", "5", "6", "20"), 1),
                Question("x/3 = 4 tenglamada x nimaga teng?", listOf("7", "12", "1", "4"), 1),
                Question("2x + 3 = 11 tenglamada x nimaga teng?", listOf("3", "4", "5", "7"), 1),
                Question("4x - 8 = 0 tenglamada x nimaga teng?", listOf("0", "2", "4", "8"), 1),
                Question("7x = 42 tenglamada x nimaga teng?", listOf("5", "6", "7", "8"), 1),
                Question("x/2 + 3 = 7 tenglamada x nimaga teng?", listOf("4", "8", "2", "10"), 1),
                Question("3x + 9 = 0 tenglamada x nimaga teng?", listOf("-3", "3", "-9", "0"), 0),
                Question("200 ning 15 foizi nechaga teng?", listOf("15", "20", "30", "40"), 2),
                Question("500 ning 20 foizi nechaga teng?", listOf("50", "80", "100", "120"), 2),
                Question("80 ning 25 foizi nechaga teng?", listOf("15", "20", "25", "30"), 1),
                Question("1000 ning 5 foizi nechaga teng?", listOf("5", "50", "500", "5000"), 1),
                Question("400 ning 10 foizi nechaga teng?", listOf("4", "40", "400", "10"), 1),
                Question("150 ning 40 foizi nechaga teng?", listOf("40", "50", "60", "70"), 2),
                Question("600 ning 15 foizi nechaga teng?", listOf("60", "75", "90", "100"), 2),
                Question("Narxi 500 dan 600 ga oshdi. Osish foizi necha?", listOf("10%", "15%", "20%", "25%"), 2),
                Question("100 dan 80 ga tushdi. Kamayish foizi necha?", listOf("10%", "15%", "20%", "25%"), 2),
                Question("1200 ning 25 foizi nechaga teng?", listOf("200", "250", "300", "350"), 2),
                Question("49 ning kvadrat ildizi nechaga teng?", listOf("6", "7", "8", "9"), 1),
                Question("81 ning kvadrat ildizi nechaga teng?", listOf("7", "8", "9", "10"), 2),
                Question("144 ning kvadrat ildizi nechaga teng?", listOf("10", "11", "12", "13"), 2),
                Question("6 ning kvadrati nechaga teng?", listOf("12", "18", "36", "42"), 2),
                Question("2 ning kubi nechaga teng?", listOf("6", "8", "9", "12"), 1),
                Question("100 ning kvadrat ildizi nechaga teng?", listOf("5", "10", "20", "50"), 1),
                Question("5 ning kvadrati nechaga teng?", listOf("10", "15", "25", "30"), 2),
                Question("64 ning kvadrat ildizi nechaga teng?", listOf("6", "7", "8", "9"), 2),
                Question("4 ning kubi nechaga teng?", listOf("12", "16", "32", "64"), 3),
                Question("169 ning kvadrat ildizi nechaga teng?", listOf("11", "12", "13", "14"), 2),
                Question("1/2 + 1/4 nechaga teng?", listOf("1/6", "2/6", "3/4", "1/3"), 2),
                Question("3/4 - 1/4 nechaga teng?", listOf("1/4", "1/2", "3/8", "2/8"), 1),
                Question("1/2 bolish 1/4 nechaga teng?", listOf("1/8", "1/2", "2", "4"), 2),
                Question("0.5 + 0.25 nechaga teng?", listOf("0.5", "0.7", "0.75", "1"), 2),
                Question("3/5 ni onlik kasrga otkazsak?", listOf("0.3", "0.5", "0.6", "0.35"), 2),
                Question("0.75 ni oddiy kasrga otkazsak?", listOf("3/5", "7/5", "3/4", "1/4"), 2),
                Question("2/5 + 1/5 nechaga teng?", listOf("3/10", "3/5", "1/5", "2/5"), 1),
                Question("Tortburchak perimetri: a=5, b=3 bolsa?", listOf("8", "15", "16", "20"), 2),
                Question("Kvadrat yuzasi: tomon=4 bolsa?", listOf("8", "12", "16", "20"), 2),
                Question("Togri burchakli uchburchakda katetlar 3 va 4, gipotenuz necha?", listOf("5", "6", "7", "8"), 0),
                Question("Kubning hajmi: qirra=3 bolsa?", listOf("9", "18", "27", "36"), 2),
                Question("Tortburchak yuzasi: a=8, b=5 bolsa?", listOf("26", "30", "40", "13"), 2),
                Question("Doira uzunligi: r=7, pi=3.14 bolsa taxminan?", listOf("22", "44", "154", "14"), 1),
                Question("Parallelogramm yuzasi: asos=10, balandlik=6 bolsa?", listOf("16", "30", "60", "32"), 2),
                Question("12 x 12 nechaga teng?", listOf("124", "144", "132", "140"), 1),
                Question("15 x 8 nechaga teng?", listOf("100", "110", "120", "130"), 2),
                Question("144 bolish 12 nechaga teng?", listOf("10", "11", "12", "13"), 2),
                Question("EKUB(12, 8) nechaga teng?", listOf("2", "4", "8", "24"), 1),
                Question("EKUK(4, 6) nechaga teng?", listOf("6", "10", "12", "24"), 2),
                Question("2 ning 5-darajasi nechaga teng?", listOf("10", "16", "32", "64"), 2),
                Question("(-3) x (-4) nechaga teng?", listOf("-12", "-7", "7", "12"), 3),
                Question("5 ta son: 2, 4, 6, 8, 10 — orta arifmetik necha?", listOf("4", "5", "6", "8"), 2),
                Question("3, 3, 5, 7, 7 — moda eng kop takrorlanadigan son?", listOf("3", "5", "7", "3 va 7"), 3),
                Question("1, 3, 5, 7, 9 — median orta qiymat?", listOf("3", "5", "7", "9"), 1),
                Question("Tanga otilganda oltin tushish ehtimolligi?", listOf("1/4", "1/3", "1/2", "2/3"), 2),
                Question("Zar otilganda 6 tushish ehtimolligi?", listOf("1/3", "1/4", "1/5", "1/6"), 3),
                Question("2, 4, 4, 4, 5, 5, 7, 9 — orta arifmetik?", listOf("4", "5", "5.5", "4.5"), 1),
                Question("Diapazon: 2, 5, 8, 11, 14 uchun?", listOf("5", "7", "10", "12"), 3),
                Question("Orta arifmetik 6, sonlar 4 va x — x necha?", listOf("6", "7", "8", "9"), 2),
                Question("2x > 8 tengsizligida x uchun?", listOf("x < 4", "x > 4", "x = 4", "x >= 4"), 1),
                Question("x + 3 < 7 tengsizligida x uchun?", listOf("x < 4", "x > 4", "x < 10", "x > 10"), 0)
            )
        ),
        Course(
            id = 3,
            title = "Ingliz tili: boshlangich",
            description = "Salomlashish, sonlar va ozingiz haqingizda gapirish",
            emoji = "📚",
            lessons = listOf(
                Lesson(
                    id = 301, title = "Salomlashish", topic = "Greetings", emoji = "👋",
                    videoUrl = "https://www.youtube.com/results?search_query=english+greetings+for+beginners",
                    text = """
                        Hello — salom.
                        Good morning — xayrli tong.
                        Good evening — xayrli kech.
                        How are you? — Ishlaringiz qalay?
                        I am fine, thank you — Yaxshiman, rahmat.
                        Nice to meet you — Korishganimdan xursandman.
                        Goodbye / Bye — xayr.
                    """.trimIndent()
                ),
                Lesson(
                    id = 302, title = "Sonlar", topic = "Numbers 1-100", emoji = "🔢",
                    videoUrl = "https://www.youtube.com/results?search_query=english+numbers+1+to+100",
                    text = """
                        1-10: one, two, three, four, five, six, seven, eight, nine, ten.

                        11-20: eleven, twelve, thirteen, fourteen, fifteen,
                               sixteen, seventeen, eighteen, nineteen, twenty.

                        Onlar: thirty(30), forty(40), fifty(50), sixty(60),
                               seventy(70), eighty(80), ninety(90), hundred(100).

                        Tartib sonlar: first(1-chi), second(2-chi), third(3-chi), fourth(4-chi).
                    """.trimIndent()
                ),
                Lesson(
                    id = 303, title = "Ozim haqimda", topic = "Introducing yourself", emoji = "🙋",
                    videoUrl = "https://www.youtube.com/results?search_query=english+introduce+yourself",
                    text = """
                        My name is Ali. — Mening ismim Ali.
                        I am 20 years old. — Men 20 yoshdaman.
                        I am from Uzbekistan. — Men Ozbekistondanman.
                        I am a student. — Men talabaman.
                        I live in Tashkent. — Men Toshkentda yashayman.
                        I speak Uzbek and Russian. — Men ozbek va rus tillarida gaplashaman.
                    """.trimIndent()
                ),
                Lesson(
                    id = 304, title = "Ranglar va sifatlar", topic = "Colors and Adjectives", emoji = "🎨",
                    videoUrl = "https://www.youtube.com/results?search_query=english+colors+adjectives+beginners",
                    text = """
                        Ranglar: red(qizil), blue(kok), green(yashil), yellow(sariq),
                                 black(qora), white(oq), orange(toq sariq), purple(binafsha).

                        Sifatlar: big(katta), small(kichik), hot(issiq), cold(sovuq),
                                  fast(tez), slow(sekin), good(yaxshi), bad(yomon),
                                  beautiful(chiroyli), new(yangi), old(eski).

                        Misol: This is a big red apple. (Bu katta qizil olma.)
                    """.trimIndent()
                ),
                Lesson(
                    id = 305, title = "Kundalik hayot", topic = "Daily Life and Food", emoji = "🍎",
                    videoUrl = "https://www.youtube.com/results?search_query=english+daily+life+food+vocabulary",
                    text = """
                        Kunlar: Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday.

                        Oziq-ovqat: water(suv), bread(non), apple(olma), milk(sut),
                                     rice(guruch), chicken(tovuq), egg(tuxum).

                        Vaqt: yesterday(kecha), today(bugun), tomorrow(ertaga),
                              now(hozir), always(doim), never(hech qachon).

                        I am hungry. — Men ochdim.
                        I am thirsty. — Men chanqadim.
                    """.trimIndent()
                ),
                Lesson(
                    id = 306, title = "To be va grammatika", topic = "Grammar: To Be", emoji = "📝",
                    videoUrl = "https://www.youtube.com/results?search_query=english+to+be+grammar+am+is+are",
                    text = """
                        To be felining shakllari:
                        I am (men ...man)
                        He/She/It is (u ...dir)
                        You/We/They are (siz/biz/ular ...dir)

                        Inkor: I am not, He is not (isnt), They are not (arent).

                        Savol: Are you a student? — Yes, I am. / No, I am not.
                               Is she happy? — Yes, she is. / No, she isnt.

                        Misol: I am a teacher. She is not sad. Are they students?
                    """.trimIndent()
                )
            ),
            questions = listOf(
                Question("Good morning qanday tarjima qilinadi?", listOf("Xayrli tong", "Xayrli kech", "Xayr", "Rahmat"), 0),
                Question("Goodbye qanday tarjima qilinadi?", listOf("Salom", "Xayr", "Rahmat", "Iltimos"), 1),
                Question("How are you? ga odatiy javob?", listOf("My name is Ali", "I am fine, thank you", "I am from Uzbekistan", "Nice to meet you"), 1),
                Question("Nice to meet you nimani bildiradi?", listOf("Rahmat", "Korishganimdan xursandman", "Xayr", "Iltimos"), 1),
                Question("Please qanday tarjima qilinadi?", listOf("Rahmat", "Xayr", "Iltimos", "Uzr"), 2),
                Question("Thank you ga odatiy javob?", listOf("Please", "You are welcome", "Sorry", "Excuse me"), 1),
                Question("Seven qaysi sonni bildiradi?", listOf("5", "6", "7", "8"), 2),
                Question("Thirteen qaysi sonni bildiradi?", listOf("3", "13", "30", "31"), 1),
                Question("Twenty qaysi sonni bildiradi?", listOf("2", "12", "20", "22"), 2),
                Question("Fifty qaysi sonni bildiradi?", listOf("5", "15", "50", "55"), 2),
                Question("15 inglizcha qanday aytiladi?", listOf("Fifty", "Fiveteen", "Fifteen", "Fiftteen"), 2),
                Question("40 inglizcha qanday aytiladi?", listOf("Fourteen", "Forty", "Four hundred", "Fourty"), 1),
                Question("First tartibi nimani bildiradi?", listOf("Ikkinchi", "Birinchi", "Uchinchi", "Tortinchi"), 1),
                Question("Third tartibi nimani bildiradi?", listOf("Birinchi", "Ikkinchi", "Uchinchi", "Tortinchi"), 2),
                Question("I am from Uzbekistan jumlasining manosi?", listOf("Men Ozbekistondanman", "Men ozbek tilini organyapman", "Men Toshkentdaman", "Men talabaman"), 0),
                Question("I am a student nimani bildiradi?", listOf("Men oquvchiman", "Men talabaman", "Men ishlayman", "Men oqimayman"), 1),
                Question("How old are you? savoli nimani soradi?", listOf("Qayerdansiz", "Ismingiz nima", "Nechanchi yoshdasiz", "Kasbing nima"), 2),
                Question("I am twenty years old nimani bildiradi?", listOf("Men 2 yoshdaman", "Men 12 yoshdaman", "Men 20 yoshdaman", "Men 200 yoshdaman"), 2),
                Question("I live in Tashkent nimani bildiradi?", listOf("Men Toshkentdanman", "Men Toshkentda yashayman", "Men Toshkentga boraman", "Men Toshkentni yaxshi koraman"), 1),
                Question("I speak Uzbek nimani bildiradi?", listOf("Men ozbek tilini organaman", "Men ozbek tilida gaplashaman", "Men ozbek kitob oqiyman", "Men ozbekman"), 1),
                Question("Red qanday rang?", listOf("Kok", "Yashil", "Qizil", "Sariq"), 2),
                Question("Blue qanday rang?", listOf("Kok", "Yashil", "Qizil", "Sariq"), 0),
                Question("Yellow qanday rang?", listOf("Kok", "Yashil", "Qizil", "Sariq"), 3),
                Question("Black qanday rang?", listOf("Oq", "Qora", "Kulrang", "Jigarrang"), 1),
                Question("Big qanday tarjima qilinadi?", listOf("Kichik", "Baland", "Katta", "Uzun"), 2),
                Question("Hot qanday tarjima qilinadi?", listOf("Sovuq", "Iliq", "Issiq", "Quruq"), 2),
                Question("Cold qanday tarjima qilinadi?", listOf("Issiq", "Sovuq", "Nam", "Quruq"), 1),
                Question("Monday qaysi kun?", listOf("Yakshanba", "Dushanba", "Seshanba", "Chorshanba"), 1),
                Question("Friday qaysi kun?", listOf("Chorshanba", "Payshanba", "Juma", "Shanba"), 2),
                Question("Sunday qaysi kun?", listOf("Shanba", "Yakshanba", "Dushanba", "Seshanba"), 1),
                Question("Yesterday nimani bildiradi?", listOf("Bugun", "Kecha", "Ertaga", "Hozir"), 1),
                Question("Tomorrow nimani bildiradi?", listOf("Bugun", "Kecha", "Ertaga", "Hozir"), 2),
                Question("Always nimani bildiradi?", listOf("Hech qachon", "Bazam", "Doim", "Tez-tez"), 2),
                Question("Never nimani bildiradi?", listOf("Doim", "Hech qachon", "Bazam", "Kopincha"), 1),
                Question("Water nimani bildiradi?", listOf("Choy", "Suv", "Qahva", "Sharbat"), 1),
                Question("Bread nimani bildiradi?", listOf("Pishloq", "Tuxum", "Non", "Sariyog"), 2),
                Question("Apple nimani bildiradi?", listOf("Olcha", "Nok", "Olma", "Gilos"), 2),
                Question("Milk nimani bildiradi?", listOf("Kefir", "Qatiq", "Sut", "Qaymoq"), 2),
                Question("I am hungry nimani bildiradi?", listOf("Men chanqadim", "Men toydim", "Men ochdim", "Men charchadim"), 2),
                Question("I am thirsty nimani bildiradi?", listOf("Men ochdim", "Men chanqadim", "Men toydim", "Men uyquchanman"), 1),
                Question("I am bilan he is she is farqi qanday?", listOf("am", "is he she it uchun, are you we they uchun", "be", "was"), 1),
                Question("They bilan ishlatiladigan to be shakli qaysi?", listOf("They is", "They am", "They are", "They be"), 2),
                Question("Are you a student? — togri javob?", listOf("Yes, I am", "Yes, I is", "Yes, I are", "Yes, he is"), 0),
                Question("She is not happy — qisqartirilgan shakli?", listOf("She isnt happy", "She arent happy", "She amnt happy", "She not happy"), 0),
                Question("Is it cold today? — togri javob?", listOf("Yes, it am", "Yes, it are", "Yes, it is", "Yes, is it"), 2),
                Question("I am tired — tired qaysi soz turkumi?", listOf("Ot", "Fel", "Sifat", "Ravish"), 2),
                Question("Table nimani bildiradi?", listOf("Stul", "Shkaf", "Stol", "Karavot"), 2),
                Question("Door nimani bildiradi?", listOf("Deraza", "Eshik", "Pol", "Shift"), 1),
                Question("Book nimani bildiradi?", listOf("Daftar", "Qalam", "Kitob", "Kalit"), 2),
                Question("I dont understand nimani bildiradi?", listOf("Men tushundim", "Men tushunmadim", "Men bilaman", "Men bilmayman"), 1),
                Question("Can you help me? nimani bildiradi?", listOf("Menga yordam berdingizmi", "Siz yordam bera olasizmi", "Men sizga yordam beraman", "Yordam kerakmi"), 1),
                Question("I am sorry nimani bildiradi?", listOf("Rahmat", "Iltimos", "Uzr soraman", "Xayr"), 2),
                Question("Happy nimani bildiradi?", listOf("Gamgin", "Xursand yoki baxtli", "Charchagan", "Qorqqan"), 1),
                Question("Beautiful nimani bildiradi?", listOf("Xunuk", "Chiroyli", "Katta", "Kichik"), 1),
                Question("Good luck nimani bildiradi?", listOf("Rahmat", "Omad tilayman", "Baxt tilayman", "Omad va baxt tilayman"), 3),
                Question("Airport nimani bildiradi?", listOf("Temir yol stantsiyasi", "Avtobus bekat", "Aeroport", "Bozor"), 2),
                Question("Hospital nimani bildiradi?", listOf("Mehmonxona", "Dokon", "Kasalxona", "Bank"), 2),
                Question("Left nimani bildiradi?", listOf("Ong", "Togri", "Chap", "Orqa"), 2),
                Question("Right nimani bildiradi?", listOf("Chap", "Ong", "Togri", "Orqa"), 1),
                Question("Near nimani bildiradi?", listOf("Uzoq", "Yaqin", "Orta", "Katta"), 1),
                Question("Far nimani bildiradi?", listOf("Yaqin", "Uzoq", "Orta", "Kichik"), 1),
                Question("I love you nimani bildiradi?", listOf("Men sizni yaxshi koraman", "Men seni sogindim", "Men sizni taniyman", "Men sizga ishonaman"), 0)
            )
        )
    )

    fun course(id: Int): Course = courses.first { it.id == id }
    fun allLessons(): List<Lesson> = courses.flatMap { it.lessons }
    fun lesson(id: Int): Lesson? = allLessons().firstOrNull { it.id == id }
    fun courseOfLesson(lessonId: Int): Course? = courses.firstOrNull { c -> c.lessons.any { it.id == lessonId } }
}