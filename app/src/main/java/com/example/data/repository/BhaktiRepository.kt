package com.example.data.repository

import com.example.data.models.Bhajan
import com.example.data.models.BhaktiVideo
import com.example.data.models.GitaChapter
import com.example.data.models.GitaVerse
import com.example.data.models.KrishnaUpdesh
import com.example.data.models.MantraJaap
import com.example.data.models.SpiritualVichar

object BhaktiRepository {

    val dailyUpdeshList: List<KrishnaUpdesh> = listOf(
        KrishnaUpdesh(
            id = "updesh_1",
            title = "कर्मण्येवाधिकारस्ते — निष्काम कर्म",
            shlokaSanskrit = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥",
            hindiTranslation = "तेरा अधिकार केवल कर्म करने में है, उसके फलों में कभी नहीं। इसलिए कर्म के फल की इच्छा मत कर और न ही कर्म न करने में तेरी आसक्ति हो।",
            practicalMeaning = "वर्तमान में पूरी लगन और ईमानदारी से अपना कर्तव्य निभाएं। परिणाम की अत्यधिक चिंता मन में तनाव पैदा करती है। ईश्वर पर विश्वास रखकर कर्म करें।",
            sourceChapter = "श्रीमद्भगवद्गीता — अध्याय 2, श्लोक 47",
            tags = listOf("कर्म योग", "सफलता", "मानसिक शांति")
        ),
        KrishnaUpdesh(
            id = "updesh_2",
            title = "यदा यदा हि धर्मस्य — धर्म की रक्षा",
            shlokaSanskrit = "यदा यदा हि धर्मस्य ग्लानिर्भवति भारत।\nअभ्युत्थानमधर्मस्य तदात्मानं सृजाम्यहम्॥",
            hindiTranslation = "हे भारत! जब-जब धर्म की हानि और अधर्म की वृद्धि होती है, तब-तब मैं अपने रूप की रचना करता हूँ अर्थात अवतार लेता हूँ।",
            practicalMeaning = "जब भी जीवन में अंधकार और अन्याय दिखे, सत्य और धर्म के पथ पर अडिग रहें। ईश्वर सदा धर्म के साथ हैं।",
            sourceChapter = "श्रीमद्भगवद्गीता — अध्याय 4, श्लोक 7",
            tags = listOf("धर्म", "आस्था", "ईश्वर कृपा")
        ),
        KrishnaUpdesh(
            id = "updesh_3",
            title = "ध्यायतो विषयान्पुंसः — क्रोध व संयम",
            shlokaSanskrit = "ध्यायतो विषयान्पुंसः सङ्गस्तेषूपजायते।\nसङ्गात्सञ्जायते कामः कामात्क्रोधोऽभिजायते॥",
            hindiTranslation = "विषयों का चिंतन करने वाले पुरुष की उनमें आसक्ति हो जाती है। आसक्ति से कामना उत्पन्न होती है और कामना में बाधा आने से क्रोध उत्पन्न होता है।",
            practicalMeaning = "अपनी इच्छाओं और मन को वश में रखें। इच्छाओं की अति से क्रोध और बुद्धि का नाश होता है।",
            sourceChapter = "श्रीमद्भगवद्गीता — अध्याय 2, श्लोक 62",
            tags = listOf("क्रोध नियंत्रण", "आत्मसंयम", "ध्यान")
        ),
        KrishnaUpdesh(
            id = "updesh_4",
            title = "नैनं छिन्दन्ति शस्त्राणि — अमर आत्मा",
            shlokaSanskrit = "नैनं छिन्दन्ति शस्त्राणि नैनं दहति पावकः।\nन चैनं क्लेदयन्त्यापो न शोषयति मारुतः॥",
            hindiTranslation = "इस आत्मा को न शस्त्र काट सकते हैं, न अग्नि जला सकती है, न जल गीला कर सकता है और न वायु सुखा सकती है। यह अमर और नित्य है।",
            practicalMeaning = "शारीरिक कष्टों और सांसारिक हानि-लाभ से विचलित न हों। आपकी आत्मा शुद्ध, अजर और अमर है।",
            sourceChapter = "श्रीमद्भगवद्गीता — अध्याय 2, श्लोक 23",
            tags = listOf("आत्मज्ञान", "निर्भयता", "अमरता")
        ),
        KrishnaUpdesh(
            id = "updesh_5",
            title = "सर्वधर्मान्परित्यज्य — पूर्ण शरणागति",
            shlokaSanskrit = "सर्वधर्मान्परित्यज्य मामेकं शरणं व्रज।\nअहं त्वां सर्वपापेभ्यो मोक्षयिष्यामि मा शुचः॥",
            hindiTranslation = "सब धर्मों को छोड़कर केवल मेरी शरण में आ जाओ। मैं तुम्हें समस्त पापों से मुक्त कर दूँगा, शोक मत करो।",
            practicalMeaning = "अहंकार और चिंताओं को त्यागकर पूर्ण रूप से परमात्मा को समर्पित हो जाएं। प्रभु अपने भक्त की हर विपत्ति में रक्षा करते हैं।",
            sourceChapter = "श्रीमद्भगवद्गीता — अध्याय 18, श्लोक 66",
            tags = listOf("भक्ति योग", "समर्पण", "मुक्ति")
        )
    )

    val spiritualVichars: List<SpiritualVichar> = listOf(
        SpiritualVichar(
            id = "v_1",
            quote = "जहाँ विश्वास है, वहाँ श्रीकृष्ण का आशीर्वाद है। जो ईश्वर पर भरोसा रखते हैं, उनका मार्ग कभी अंधकारमय नहीं होता।",
            category = "आस्था व विश्वास"
        ),
        SpiritualVichar(
            id = "v_2",
            quote = "परिवर्तन संसार का नियम है। जिसे तुम मृत्यु समझते हो, वही तो जीवन की नई शुरुआत है।",
            category = "गीता सार"
        ),
        SpiritualVichar(
            id = "v_3",
            quote = "शांत मन से लिए गए निर्णय सदा कल्याणकारी होते हैं। अशांत मन समुद्र की उफनती लहरों की तरह सब कुछ डुबो देता है।",
            category = "मानसिक शांति"
        ),
        SpiritualVichar(
            id = "v_4",
            quote = "समय से पहले और भाग्य से अधिक किसी को कुछ नहीं मिलता। अपने कर्म पर ध्यान दो, ईश्वर उचित समय पर सब कुछ प्रदान करेंगे।",
            category = "कर्म व भाग्य"
        ),
        SpiritualVichar(
            id = "v_5",
            quote = "जो हुआ वह अच्छा हुआ, जो हो रहा है वह अच्छा हो रहा है, जो होगा वह भी अच्छा ही होगा।",
            category = "सकारात्मक विचार"
        ),
        SpiritualVichar(
            id = "v_6",
            quote = "तुम्हारा क्या गया जो तुम रोते हो? तुम क्या लाए थे जो तुमने खो दिया? सब कुछ यहीं से लिया और यहीं लौटाना है।",
            category = "त्याग व संतोष"
        )
    )

    val gitaChapters: List<GitaChapter> = listOf(
        GitaChapter(
            chapterNumber = 1,
            sanskritName = "अर्जुनविषादयोग",
            englishName = "Arjuna Vishada Yoga",
            hindiMeaning = "अर्जुन का मोह और विषाद",
            versesCount = 47,
            summary = "कुरुक्षेत्र के मैदान में दोनों सेनाओं को देखकर अर्जुन अपने सगे-संबंधियों के प्रति मोह और शोक में डूब जाते हैं और गांडीव धनुष त्याग देते हैं।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 1,
                    verse = 28,
                    sanskrit = "दृष्ट्वेमं स्वजनं कृष्ण युयुत्सुं समुपस्थितम्।\nसीदन्ति मम गात्राणि मुखं च परिशुष्यति॥",
                    transliteration = "dṛṣṭvemaṁ svajanaṁ kṛṣṇa yuyutsuṁ samupasthitam...",
                    hindiBhavarth = "हे कृष्ण! युद्ध की इच्छा वाले इस स्वजन समुदाय को उपस्थित देखकर मेरे अंग शिथिल हो रहे हैं और मुख सूख रहा है।",
                    lifeApplication = "संसार में अत्यधिक मोह कर्तव्य मार्ग में बाधा बनता है।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 2,
            sanskritName = "सांख्ययोग",
            englishName = "Sankhya Yoga",
            hindiMeaning = "आत्मज्ञान और निष्काम कर्म",
            versesCount = 72,
            summary = "श्रीकृष्ण अर्जुन को आत्मा की अमरता, सुख-दुःख की नश्वरता, और निष्काम कर्म योग का परम उपदेश देते हैं तथा स्थितप्रज्ञ के लक्षण बताते हैं।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 2,
                    verse = 20,
                    sanskrit = "न जायते म्रियते वा कदाचिन्नायं भूत्वा भविता वा न भूयः।\nअजो नित्यः शाश्वतोऽयं पुराणो न हन्यते हन्यमाने शरीरे॥",
                    transliteration = "na jāyate mriyate vā kadācin...",
                    hindiBhavarth = "आत्मा न कभी जन्म लेती है और न मरती है। यह अजन्मा, नित्य, सनातन और पुरातन है। शरीर के नष्ट होने पर भी आत्मा का नाश नहीं होता।",
                    lifeApplication = "शारीरिक भय से मुक्त होकर सत्य और आत्मा के शाश्वत स्वरूप को पहचानें।"
                ),
                GitaVerse(
                    chapter = 2,
                    verse = 47,
                    sanskrit = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।\nमा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि॥",
                    transliteration = "karmaṇy-evādhikāras te mā phaleṣu kadācana...",
                    hindiBhavarth = "तुम्हारा अधिकार केवल कर्म करने में है, फल में कभी नहीं।",
                    lifeApplication = "फल की चिंता छोड़कर आज के कर्तव्य को सर्वोत्तम ढंग से करें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 3,
            sanskritName = "कर्मयोग",
            englishName = "Karma Yoga",
            hindiMeaning = "कर्तव्य पालन और लोकसंग्रह",
            versesCount = 43,
            summary = "कर्म का परित्याग करने से नहीं, बल्कि अनासक्त भाव से निष्काम कर्म करने से ही परम सिद्धि की प्राप्ति होती है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 3,
                    verse = 19,
                    sanskrit = "तस्मादसक्तः सततं कार्यं कर्म समाचर।\nअसक्तो ह्याचरन्कर्म परमाप्नोति पूरुषः॥",
                    transliteration = "tasmād asaktaḥ satataṁ kāryaṁ karma samācara...",
                    hindiBhavarth = "इसलिए आसक्ति रहित होकर निरंतर अपने कर्तव्य कर्म का भली-भांति आचरण करो।",
                    lifeApplication = "स्वार्थ रहित सेवा और कर्म ही सर्वोच्च आध्यात्मिक साधना है।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 4,
            sanskritName = "ज्ञानकर्मसंन्यासयोग",
            englishName = "Jnana Karma Sanyasa Yoga",
            hindiMeaning = "ईश्वरीय अवतार और ज्ञान की अग्नि",
            versesCount = 42,
            summary = "श्रीकृष्ण अपने दिव्य जन्म और कर्म का रहस्य समझाते हैं और बताते हैं कि ज्ञान की अग्नि समस्त पापों व कर्म बंधनों को भस्म कर देती है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 4,
                    verse = 7,
                    sanskrit = "यदा यदा हि धर्मस्य ग्लानिर्भवति भारत।\nअभ्युत्थानमधर्मस्य तदात्मानं सृजाम्यहम्॥",
                    transliteration = "yadā yadā hi dharmasya glānir bhavati bhārata...",
                    hindiBhavarth = "जब-जब धर्म की हानि होती है, तब-तब मैं अधर्म का नाश करने हेतु प्रकट होता हूँ।",
                    lifeApplication = "सत्य और न्याय की विजय निश्चित है।"
                ),
                GitaVerse(
                    chapter = 4,
                    verse = 38,
                    sanskrit = "न हि ज्ञानेन सदृशं पवित्रमिह विद्यते।\nतत्स्वयं योगसंसिद्धः कालेनात्मनि विन्दति॥",
                    transliteration = "na hi jñānena sadṛśaṁ pavitram iha vidyate...",
                    hindiBhavarth = "इस संसार में ज्ञान के समान पवित्र करने वाला कुछ भी नहीं है।",
                    lifeApplication = "सद्ज्ञान का अर्जन ही मानव जीवन का सर्वोच्च उद्देश्य है।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 5,
            sanskritName = "कर्मसंन्यासयोग",
            englishName = "Karma Sanyasa Yoga",
            hindiMeaning = "संन्यास और कर्मयोग का समन्वय",
            versesCount = 29,
            summary = "कर्मयोग और संन्यास दोनों ही मोक्ष प्रदान करने वाले हैं, परंतु कर्मयोग अधिक सुगम और श्रेयस्कर है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 5,
                    verse = 10,
                    sanskrit = "ब्रह्मण्याधाय कर्माणि सङ्गं त्यक्त्वा करोति यः।\nलिप्यते न स पापेन पद्मपत्रमिवाम्भसा॥",
                    transliteration = "brahmaṇy ādhāya karmāṇi saṅgaṁ tyaktvā karoti yaḥ...",
                    hindiBhavarth = "जो व्यक्ति सभी कर्मों को परमात्मा में अर्पण करके अनासक्त होकर कर्म करता है, वह पाप से वैसे ही अछूता रहता है जैसे जल में कमल का पत्ता।",
                    lifeApplication = "संसार में रहते हुए भी कमल के समान निर्लिप्त रहें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 6,
            sanskritName = "आत्मसंयमयोग (ध्यानयोग)",
            englishName = "Dhyana Yoga",
            hindiMeaning = "मन का नियंत्रण और ध्यान साधना",
            versesCount = 47,
            summary = "मन की चंचलता को अभ्यास और वैराग्य द्वारा वश में करके आत्मा में स्थित होने की विधि।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 6,
                    verse = 5,
                    sanskrit = "उद्धरेदात्मनात्मानं नात्मानमवसादयेत्।\nआत्मैव ह्यात्मनो बन्धुरात्मैव रिपुरात्मनः॥",
                    transliteration = "uddhared ātmanātmānaṁ nātmānam avasādayet...",
                    hindiBhavarth = "मनुष्य को चाहिए कि वह अपने मन द्वारा अपना उद्धार करे, अपना पतन न होने दे। क्योंकि मन ही मनुष्य का मित्र है और मन ही शत्रु।",
                    lifeApplication = "आपका मन आपका सबसे बड़ा मित्र बन सकता है यदि आप उसे वश में रखें।"
                ),
                GitaVerse(
                    chapter = 6,
                    verse = 26,
                    sanskrit = "यतो यतो निश्चरति मनश्चञ्चलमस्थिरम्।\nततस्ततो नियम्यैतदात्मन्येव वशं नयेत्॥",
                    transliteration = "yato yato niścarati manaś cañcalam asthiram...",
                    hindiBhavarth = "यह चंचल और अस्थिर मन जहाँ-जहाँ भटके, वहाँ-वहाँ से इसे रोककर बार-बार आत्मा में ही स्थिर करे।",
                    lifeApplication = "ध्यान और निरंतर अभ्यास से मन की एकाग्रता प्राप्त करें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 7,
            sanskritName = "ज्ञानविज्ञानयोग",
            englishName = "Jnana Vijnana Yoga",
            hindiMeaning = "प्रकृति, परमात्मा और चार प्रकार के भक्त",
            versesCount = 30,
            summary = "श्रीकृष्ण की परा और अपरा प्रकृति का ज्ञान, और आर्त, जिज्ञासु, अर्थार्थी तथा ज्ञानी भक्तों का वर्णन।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 7,
                    verse = 16,
                    sanskrit = "चतुर्विधा भजन्ते मां जनाः सुकृतिनोऽर्जुन।\nआर्तो जिज्ञासुरर्थार्थी ज्ञानी च भरतर्षभ॥",
                    transliteration = "catur-vidhā bhajante māṁ janāḥ sukṛtino 'rjuna...",
                    hindiBhavarth = "हे अर्जुन! चार प्रकार के पुण्यात्मा मेरा भजन करते हैं—आर्त (दुखी), जिज्ञासु, अर्थार्थी (इच्छा रखने वाला) और ज्ञानी।",
                    lifeApplication = "ईश्वर से केवल भौतिक वस्तुएं न मांगें, बल्कि उन्हें प्रेम और ज्ञान से भजें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 8,
            sanskritName = "अक्षरब्रह्मयोग",
            englishName = "Akshara Brahma Yoga",
            hindiMeaning = "मृत्यु के समय ईश्वर स्मरण और परम पद",
            versesCount = 28,
            summary = "अंतिम समय में भगवान का स्मरण करने की महिमा और परम दिव्य धाम की प्राप्ति का मार्ग।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 8,
                    verse = 7,
                    sanskrit = "तस्मात्सर्वेषु कालेषु मामनुस्मर युध्य च।\nमय्यर्पितमनोबुद्धिर्मामेवैष्यस्यसंशयम्॥",
                    transliteration = "tasmāt sarveṣu kāleṣu mām anusmara yudhya ca...",
                    hindiBhavarth = "इसलिए हर समय मेरा स्मरण करो और अपना कर्तव्य युद्ध करो। मन-बुद्धि मुझे समर्पित करने पर तुम निश्चित ही मुझे प्राप्त होगे।",
                    lifeApplication = "कार्य करते हुए भी अंतरंग में ईश्वर का निरंतर स्मरण रखें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 9,
            sanskritName = "राजविद्याराजगुह्ययोग",
            englishName = "Raja Vidya Raja Guhya Yoga",
            hindiMeaning = "परम गोपनीय ज्ञान और सहज भक्ति",
            versesCount = 34,
            summary = "ईश्वर को प्रेम से दिया गया एक पत्ता, फूल, फल या जल भी वे अत्यंत प्रसन्नता से स्वीकार करते हैं।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 9,
                    verse = 26,
                    sanskrit = "पत्रं पुष्पं फलं तोयं यो मे भक्त्या प्रयच्छति।\nतदहं भक्त्युपहृतमश्नामि प्रयतात्मनः॥",
                    transliteration = "patraṁ puṣpaṁ phalaṁ toyaṁ yo me bhaktyā prayacchati...",
                    hindiBhavarth = "जो भक्त मुझे प्रेम से पत्ता, फूल, फल या जल भी अर्पित करता है, उस शुद्ध बुद्धि वाले निष्काम भक्त का वह उपहार मैं सहर्ष स्वीकार करता हूँ।",
                    lifeApplication = "ईश्वर आडंबर नहीं, केवल सच्ची भक्ति और श्रद्धा देखते हैं।"
                ),
                GitaVerse(
                    chapter = 9,
                    verse = 22,
                    sanskrit = "अनन्याश्चिन्तयन्तो मां ये जनाः पर्युपासते।\nतेषां नित्याभियुक्तानां योगक्षेमं वहाम्यहम्॥",
                    transliteration = "ananyāś cintayanto māṁ ye janāḥ paryupāsate...",
                    hindiBhavarth = "जो अनन्य भाव से मेरा निरंतर चिंतन करते हुए मेरी उपासना करते हैं, उनके योग और क्षेम (सुरक्षा और आवश्यकताओं) का वहन मैं स्वयं करता हूँ।",
                    lifeApplication = "प्रभु के प्रति पूर्ण विश्वास रखें, वे आपकी हर जरूरत का ध्यान रखते हैं।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 10,
            sanskritName = "विभूतियोग",
            englishName = "Vibhuti Yoga",
            hindiMeaning = "सृष्टि में श्रीकृष्ण के दिव्य ऐश्वर्य",
            versesCount = 42,
            summary = "सृष्टि के समस्त तेज, बल, सौंदर्य और उत्कृष्टता में परमात्मा की ही दिव्य विभूति विद्यमान है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 10,
                    verse = 41,
                    sanskrit = "यद्यद्विभूतिमत्सत्त्वं श्रीमदूर्जितमेव वा।\nतत्तदेवावगच्छ त्वं मम तेजोंऽशसम्भवम्॥",
                    transliteration = "yad yad vibhūtimat sattvaṁ śrīmad ūrjitam eva vā...",
                    hindiBhavarth = "जो-जो भी ऐश्वर्ययुक्त, कांतियुक्त और शक्तियुक्त वस्तु है, उसे तुम मेरे ही तेज के अंश से उत्पन्न जानो।",
                    lifeApplication = "प्रकृति और मनुष्य की हर खूबी में ईश्वर के दर्शन करें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 11,
            sanskritName = "विश्वरूपदर्शनयोग",
            englishName = "Vishwaroopa Darshana Yoga",
            hindiMeaning = "श्रीकृष्ण का विराट विश्वरूप दर्शन",
            versesCount = 55,
            summary = "भगवान श्रीकृष्ण अर्जुन को दिव्य दृष्टि प्रदान कर अपने अनंत कोटि ब्रह्मांड नायक विराट रूप के दर्शन कराते हैं।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 11,
                    verse = 12,
                    sanskrit = "दिवि सूर्यसहस्रस्य भवेद्युगपदुत्थिता।\nयदि भाः सदृशी सा स्याद्भासस्तस्य महात्मनः॥",
                    transliteration = "divi sūrya-sahasrasya bhaved yugapad utthitā...",
                    hindiBhavarth = "यदि आकाश में एक साथ हजार सूर्यों का प्रकाश उदय हो जाए, तो वह भी उस परमात्मा के विराट स्वरूप के प्रकाश के समान शायद ही हो।",
                    lifeApplication = "समस्त चराचर जगत परमात्मा के भीतर ही समाया हुआ है।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 12,
            sanskritName = "भक्तियोग",
            englishName = "Bhakti Yoga",
            hindiMeaning = "सर्वोच्च भक्ति मार्ग और प्रिय भक्त के गुण",
            versesCount = 20,
            summary = "साकार और निराकार उपासना में साकार भक्ति की सुगमता, तथा जो भक्त किसी से द्वेष नहीं करता वह प्रभु को अत्यंत प्रिय है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 12,
                    verse = 13,
                    sanskrit = "अद्वेष्टा सर्वभूतानां मैत्रः करुण एव च।\nनिर्ममो निरहङ्कारः समदुःखसुखः क्षमी॥",
                    transliteration = "adveṣṭā sarva-bhūtānāṁ maitraḥ karuṇa eva ca...",
                    hindiBhavarth = "जो समस्त प्राणियों से द्वेष रहित, सबका मित्र, दयालु, ममता और अहंकार से मुक्त, सुख-दुःख में सम और क्षमाशील है, वह भक्त मुझे अति प्रिय है।",
                    lifeApplication = "सबके प्रति करुणा, प्रेम और क्षमा का भाव रखें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 13,
            sanskritName = "क्षेत्रक्षेत्रज्ञविभागयोग",
            englishName = "Kshetra Kshetrajna Vibhaga Yoga",
            hindiMeaning = "शरीर (क्षेत्र) और आत्मा (क्षेत्रज्ञ) का भेद",
            versesCount = 35,
            summary = "शरीर नाशवान क्षेत्र है और इसमें निवास करने वाली चेतना क्षेत्रज्ञ है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 13,
                    verse = 2,
                    sanskrit = "इदं शरीरं कौन्तेय क्षेत्रमित्यभिधीयते।\nएतद्यो वेत्ति तं प्राहुः क्षेत्रज्ञ इति तद्विदः॥",
                    transliteration = "idaṁ śarīraṁ kaunteya kṣetram ity abhidhīyate...",
                    hindiBhavarth = "यह शरीर 'क्षेत्र' (खेत) कहलाता है और जो इसे जानता है, उसे तत्वज्ञानी 'क्षेत्रज्ञ' कहते हैं।",
                    lifeApplication = "शरीर साधन है, आत्म-साक्षात्कार ही साध्य है।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 14,
            sanskritName = "गुणत्रयविभागयोग",
            englishName = "Gunatraya Vibhaga Yoga",
            hindiMeaning = "तीन गुण—सत्त्व, रज और तम",
            versesCount = 27,
            summary = "मनुष्य के स्वभाव को बांधने वाले तीन गुणों की व्याख्या और गुणातीत होने का उपाय।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 14,
                    verse = 6,
                    sanskrit = "तत्र सत्त्वं निर्मलत्वात्प्रकाशकमनामयम्।\nसुखसङ्गेन बध्नाति ज्ञानसङ्गेन चानघ॥",
                    transliteration = "tatra sattvaṁ nirmalatvāt prakāśakam anāmayam...",
                    hindiBhavarth = "सत्त्व गुण निर्मल होने के कारण प्रकाशक और विकार रहित है, यह मनुष्य को सुख और ज्ञान की आसक्ति से बांधता है।",
                    lifeApplication = "सात्विक आहार, विचार और आचरण अपनाएं।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 15,
            sanskritName = "पुरुषोत्तमयोग",
            englishName = "Purushottama Yoga",
            hindiMeaning = "संसार रूपी अश्वत्थ वृक्ष और सर्वोच्च परमात्मा",
            versesCount = 20,
            summary = "ऊर्ध्वमूल संसार रूपी वृक्ष का वैराग्य रूपी शस्त्र से छेदन और क्षर-अक्षर से परे पुरुषोत्तम की महिमा।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 15,
                    verse = 15,
                    sanskrit = "सर्वस्य चाहं हृदि सन्निविष्टो मत्तः स्मृतिर्ज्ञानमपोहनं च।\nवेदैश्च सर्वैरहमेव वेद्यो वेदान्तकृद्वेदविदेव चाहम्॥",
                    transliteration = "sarvasya cāhaṁ hṛdi sanniviṣṭo mattaḥ smṛtir...",
                    hindiBhavarth = "मैं ही समस्त प्राणियों के हृदय में अंतर्यामी रूप से स्थित हूँ। मुझसे ही स्मृति, ज्ञान और विस्मृति होती है।",
                    lifeApplication = "प्रत्येक प्राणी के भीतर विराजमान ईश्वर का सम्मान करें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 16,
            sanskritName = "दैवासुरसम्पद्विभागयोग",
            englishName = "Daivasura Sampad Vibhaga Yoga",
            hindiMeaning = "दैवी और आसुरी प्रवृत्तियों का अंतर",
            versesCount = 24,
            summary = "अभय, अहिंसा, सत्य और दया दैवी गुण हैं, जबकि दंभ, दर्प, क्रोध और अज्ञान आसुरी गुण हैं। नरक के तीन द्वार—काम, क्रोध और लोभ।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 16,
                    verse = 21,
                    sanskrit = "त्रिविधं नरकस्येदं द्वारं नाशनमात्मनः।\nकामः क्रोधस्तथा लोभस्तस्मादेतत्त्रयं त्यजेत्॥",
                    transliteration = "tri-vidhaṁ narakasyedaṁ dvāraṁ nāśanam ātmanaḥ...",
                    hindiBhavarth = "काम, क्रोध और लोभ—ये आत्मा का नाश करने वाले नरक के तीन द्वार हैं। इसलिए इन तीनों का त्याग कर देना चाहिए।",
                    lifeApplication = "अति काम, क्रोध और लोभ से बचें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 17,
            sanskritName = "श्रद्धात्रयविभागयोग",
            englishName = "Shraddhatraya Vibhaga Yoga",
            hindiMeaning = "तीन प्रकार की श्रद्धा, आहार, यज्ञ व ॐ तत्सत्",
            versesCount = 28,
            summary = "मनुष्य की जैसी श्रद्धा होती है वैसा ही उसका स्वरूप होता है। सात्विक, राजसिक और तामसिक आहार व तप का भेद।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 17,
                    verse = 3,
                    sanskrit = "सत्त्वानुरूपा सर्वस्य श्रद्धा भवति भारत।\nश्रद्धामयोऽयं पुरुषो यो यच्छ्रद्धः स एव सः॥",
                    transliteration = "sattvānurūpā sarvasya śraddhā bhavati bhārata...",
                    hindiBhavarth = "हे भारत! सभी मनुष्यों की श्रद्धा उनके अंतःकरण के अनुरूप होती है। मनुष्य श्रद्धामय है; जैसी जिसकी श्रद्धा है, वह वैसा ही बन जाता है।",
                    lifeApplication = "सदा पवित्र और सकारात्मक विचारों में दृढ़ विश्वास रखें।"
                )
            )
        ),
        GitaChapter(
            chapterNumber = 18,
            sanskritName = "मोक्षसंन्यासयोग",
            englishName = "Moksha Sanyasa Yoga",
            hindiMeaning = "त्याग का वास्तविक अर्थ और मोक्ष की प्राप्ति",
            versesCount = 78,
            summary = "गीता का निष्कर्ष—कर्मफल का त्याग ही सच्चा त्याग है। भगवान की शरणागति ही जीवन का परम लक्ष्य है।",
            keyVerses = listOf(
                GitaVerse(
                    chapter = 18,
                    verse = 66,
                    sanskrit = "सर्वधर्मान्परित्यज्य मामेकं शरणं व्रज।\nअहं त्वां सर्वपापेभ्यो मोक्षयिष्यामि मा शुचः॥",
                    transliteration = "sarva-dharmān parityajya mām ekaṁ śaraṇaṁ vraja...",
                    hindiBhavarth = "सब धर्मों (कर्तव्यों) के अहंकार को छोड़कर केवल मेरी शरण में आ जाओ। मैं तुम्हें समस्त पापों से मुक्त कर दूँगा, शोक मत करो।",
                    lifeApplication = "पूर्ण शरणागति से ही परम शांति और मुक्ति संभव है।"
                ),
                GitaVerse(
                    chapter = 18,
                    verse = 78,
                    sanskrit = "यत्र योगेश्वरः कृष्णो यत्र पार्थो धनुर्धरः।\nतत्र श्रीर्विजयो भूतिर्ध्रुवा नीतिर्मतिर्मम॥",
                    transliteration = "yatra yogeśvaraḥ kṛṣṇo yatra pārtho dhanur-dharaḥ...",
                    hindiBhavarth = "जहाँ योगेश्वर श्रीकृष्ण हैं और जहाँ धनुर्धारी अर्जुन हैं, वहीं श्री, विजय, विभूति और अचल नीति है।",
                    lifeApplication = "जहाँ ईश्वरीय कृपा और पुरुषार्थ का मिलन होता है, विजय वहीं होती है।"
                )
            )
        )
    )

    val videoList: List<BhaktiVideo> = listOf(
        BhaktiVideo(
            id = "vid_1",
            title = "श्री कृष्ण के दिव्य उपदेश — जीवन जीने की कला",
            subtitle = "कुरुक्षेत्र में अर्जुन को दिए गए अमूल्य संदेश",
            duration = "18:42",
            category = "उपदेश",
            youtubeUrl = "https://www.youtube.com/results?search_query=krishna+updesh+bhakti+darshan",
            views = "120K+ दर्शन",
            highlightBadge = "लोकप्रिय"
        ),
        BhaktiVideo(
            id = "vid_2",
            title = "संपूर्ण भगवद गीता का सार — 18 अध्यायों की सीख",
            subtitle = "सरल हिंदी में गीता का संपूर्ण रहस्य",
            duration = "45:10",
            category = "गीता ज्ञान",
            youtubeUrl = "https://www.youtube.com/results?search_query=bhagavad+gita+full+summary+hindi",
            views = "85K+ दर्शन",
            highlightBadge = "ज्ञानवर्धक"
        ),
        BhaktiVideo(
            id = "vid_3",
            title = "महाभारत से 5 सबसे महत्वपूर्ण जीवन सीख",
            subtitle = "धर्म, सत्य और कर्म का अनमोल मार्ग",
            duration = "14:20",
            category = "महाभारत",
            youtubeUrl = "https://www.youtube.com/results?search_query=mahabharat+krishna+teachings+hindi",
            views = "65K+ दर्शन"
        ),
        BhaktiVideo(
            id = "vid_4",
            title = "राधे राधे कृष्ण भजन — मनमोहक संकीर्तन",
            subtitle = "मुरलीधर कन्हैया के मधुर भक्ति गीत",
            duration = "12:05",
            category = "भजन",
            youtubeUrl = "https://www.youtube.com/results?search_query=radhe+krishna+bhajan",
            views = "210K+ दर्शन",
            highlightBadge = "मनमोहक"
        ),
        BhaktiVideo(
            id = "vid_5",
            title = "द्वारकाधीश की महिमा — श्री रणछोड़ राय",
            subtitle = "भगवान श्रीकृष्ण की द्वारका लीला",
            duration = "22:15",
            category = "उपदेश",
            youtubeUrl = "https://www.youtube.com/results?search_query=dwarkadhish+krishna+katha",
            views = "48K+ दर्शन"
        ),
        BhaktiVideo(
            id = "vid_6",
            title = "मन की अशांति और क्रोध कैसे दूर करें? — कृष्ण उपदेश",
            subtitle = "तनाव मुक्ति और सकारात्मक सोच के उपाय",
            duration = "16:30",
            category = "गीता ज्ञान",
            youtubeUrl = "https://www.youtube.com/results?search_query=krishna+peace+of+mind+updesh",
            views = "92K+ दर्शन"
        )
    )

    val bhajansAndAartis: List<Bhajan> = listOf(
        Bhajan(
            id = "bhajan_1",
            title = "राधे राधे जपो चले आएंगे बिहारी",
            subtitle = "श्री राधा-कृष्ण मधुर संकीर्तन",
            deity = "श्री राधा कृष्ण",
            category = "भजन",
            duration = "6:30",
            lyrics = """राधे राधे जपो चले आएंगे बिहारी।
आएंगे बिहारी चले आएंगे बिहारी॥

राधा मेरी चंदा, चकोर है बिहारी।
राधे राधे जपो चले आएंगे बिहारी॥

राधा मेरी मिश्री तो माखन हैं बिहारी।
राधा मेरी गंगा तो पावन हैं बिहारी॥

राधा मेरी नैनन तो कजरा हैं बिहारी।
राधा मेरी मुरली तो तान हैं बिहारी॥

राधे राधे जपो चले आएंगे बिहारी।
आएंगे बिहारी चले आएंगे बिहारी॥"""
        ),
        Bhajan(
            id = "bhajan_2",
            title = "अच्युतम केशवम कृष्ण दामोदरम",
            subtitle = "भगवान विष्णु व श्रीकृष्ण स्तुति",
            deity = "श्री कृष्ण",
            category = "भजन",
            duration = "5:45",
            lyrics = """अच्युतं केशवं कृष्ण दामोदरं,
राम नारायणं जानकी वल्लभम्॥

कौन कहते हैं भगवान आते नहीं,
तुम मीरा के जैसे बुलाते नहीं।
अच्युतं केशवं कृष्ण दामोदरं,
राम नारायणं जानकी वल्लभम्॥

कौन कहते हैं भगवान खाते नहीं,
बेर शबरी के जैसे खिलाते नहीं।
अच्युतं केशवं कृष्ण दामोदरं,
राम नारायणं जानकी वल्लभम्॥

कौन कहते हैं भगवान सोते नहीं,
गोपियों की तरह तुम सुलाते नहीं।
अच्युतं केशवं कृष्ण दामोदरं,
राम नारायणं जानकी वल्लभम्॥

कौन कहते हैं भगवान नाचते नहीं,
तुम गोपियों की तरह नचाते नहीं।
अच्युतं केशवं कृष्ण दामोदरं,
राम नारायणं जानकी वल्लभम्॥"""
        ),
        Bhajan(
            id = "bhajan_3",
            title = "द्वारका के नाथ श्री रणछोड़",
            subtitle = "द्वारकाधीश कन्हैया की वंदना",
            deity = "द्वारकाधीश",
            category = "भजन",
            duration = "5:10",
            lyrics = """द्वारका के नाथ श्री रणछोड़ राय।
तेरी शरण में जो भी नर नारी आए॥

माखन चोर यशोदा नंदन,
भक्तों के संकट हरण कन्हैया।
द्वारका के नाथ श्री रणछोड़ राय॥

सुदामा के तुम मीत कहाए,
द्रौपदी की लाज बचाए।
हाथ जोड़ विनती करूं मैं,
पार करो मेरी जीवन नैया॥

द्वारका के नाथ श्री रणछोड़ राय।
जय श्री कृष्ण जय रणछोड़ राय॥"""
        ),
        Bhajan(
            id = "aarti_1",
            title = "आरती कुंजबिहारी की",
            subtitle = "श्री गिरिधर कृष्ण मुरारी की पावन आरती",
            deity = "श्री कृष्ण",
            category = "आरती",
            duration = "4:50",
            lyrics = """आरती कुंजबिहारी की,
श्री गिरिधर कृष्ण मुरारी की ॥

गले में बैजंती माला, बजावै मुरली मधुर बाला ।
श्रवण में कुण्डल झलकाला, नंद के आनंद नंदलाला ।
गगन सम अंग कांति काली, राधिका चमक रही आली ।
लतन में ठाढ़े बनमाली;
भ्रमर सी अलक, कस्तूरी तिलक,
चंद्र सी झलक;
ललित छवि श्यामा प्यारी की ॥
श्री गिरिधर कृष्ण मुरारी की…

कनकमय मुकुट बिलस रह्यो,
मकर आकृति कुंडल सोहैं ।
कमल सम नैनन रस बरसे,
सकल गोपीजन मन मोहे ॥
आरती कुंजबिहारी की,
श्री गिरिधर कृष्ण मुरारी की ॥"""
        ),
        Bhajan(
            id = "aarti_2",
            title = "ॐ जय जगदीश हरे",
            subtitle = "सर्वमंगल भगवान श्री हरि विष्णु आरती",
            deity = "श्री हरि विष्णु",
            category = "आरती",
            duration = "5:20",
            lyrics = """ॐ जय जगदीश हरे, स्वामी जय जगदीश हरे ।
भक्त जनों के संकट, क्षण में दूर करे ॥ ॐ जय जगदीश हरे ॥

जो ध्यावै फल पावै, दुःख बिनसे मन का ।
सुख सम्पत्ति घर आवै, कष्ट मिटे तन का ॥ ॐ जय जगदीश हरे ॥

मात-पिता तुम मेरे, शरण गहूँ किसकी ।
तुम बिन और न दूजा, आस करूँ जिसकी ॥ ॐ जय जगदीश हरे ॥

तुम पूरण परमात्मा, तुम अन्तर्यामी ।
पारब्रह्म परमेश्वर, तुम सबके स्वामी ॥ ॐ जय जगदीश हरे ॥

तुम करुणा के सागर, तुम पालनकर्ता ।
मैं मूरख खल कामी, कृपा करो भर्ता ॥ ॐ जय जगदीश हरे ॥"""
        ),
        Bhajan(
            id = "chalisa_1",
            title = "श्री हनुमान चालीसा",
            subtitle = "संकट मोचन श्री हनुमान जी की स्तुति",
            deity = "श्री हनुमान",
            category = "चालीसा",
            duration = "7:15",
            lyrics = """॥ दोहा ॥
श्रीगुरु चरन सरोज रज, निज मनु मुकुरु सुधारि।
बरनऊं रघुबर बिमल जसु, जो दायकु फल चारि॥
बुद्धिहीन तनु जानिके, सुमिरौं पवन-कुमार।
बल बुद्धि बिद्या देहु मोहिं, हरहु कलेस बिकार॥

॥ चौपाई ॥
जय हनुमान ज्ञान गुन सागर। जय कपीस तिहुं लोक उजागर॥
रामदूत अतुलित बल धामा। अंजनि-पुत्र पवनसुत नामा॥
महाबीर बिक्रम बजरंगी। कुमति निवार सुमति के संगी॥
कंचन बरन बिराज सुबेसा। कानन कुंडल कुंचित केसा॥
हाथ बज्र औ ध्वजा बिराजै। कांधे मूंज जनेऊ साजै॥
संकर सुवन केसरीनंदन। तेज प्रताप महा जग बन्दन॥
विद्यावान गुनी अति चातुर। राम काज करिबे को आतुर॥
प्रभु चरित्र सुनिबे को रसिया। राम लखन सीता मन बसिया॥

संकट कटै मिटै सब पीरा। जो सुमिरै हनुमत बलबीरा॥
जय जय जय हनुमान गोसाईं। कृपा करहु गुरुदेव की नाईं॥"""
        ),
        Bhajan(
            id = "stotra_1",
            title = "श्री रामचन्द्र कृपालु भजु मन",
            subtitle = "गोस्वामी तुलसीदास कृत पावन स्तुति",
            deity = "श्री राम",
            category = "स्तोत्र",
            duration = "4:40",
            lyrics = """श्रीरामचन्द्र कृपालु भजु मन हरण भवभय दारुणं।
नवकंज लोचन, कंज मुख, कर कंज, पद कंजारुणं॥

कन्दर्प अगणित अमित छबि, नवनील नीरद सुन्दरं।
पट पीत मानहु तड़ित रुचि शुचि नौमि जनक सुतावरं॥

भजु दीनबन्धु दिनेश दानव दैत्य वंश निकन्दनं।
रघुनन्द आनन्दकन्द कोशलचन्द दशरथ नन्दनं॥

सिर मुकुट कुण्डल तिलक चारु उदारु अङ्ग विभूषणं।
आजानुभुज शर चाप धर, संग्राम-जित-खरदूषणं॥

इति वदति तुलसीदास शंकर शेष मुनि मन रंजनं।
मम हृदय कंज निवास कुरु, कामादि खल दल गंजनं॥"""
        )
    )

    val mantras: List<MantraJaap> = listOf(
        MantraJaap(
            id = "m_1",
            name = "महामंत्र (हरे कृष्ण)",
            mantraText = "हरे कृष्ण हरे कृष्ण, कृष्ण कृष्ण हरे हरे।\nहरे राम हरे राम, राम राम हरे हरे॥",
            meaning = "कलियुग में समस्त पापों से मुक्ति और मन की परम शांति प्रदान करने वाला महामंत्र।"
        ),
        MantraJaap(
            id = "m_2",
            name = "वासुदेव द्वादशाक्षर मंत्र",
            mantraText = "ॐ नमो भगवते वासुदेवाय",
            meaning = "भगवान श्रीकृष्ण और विष्णु जी का परम फलदायी द्वादशाक्षर सिद्ध मंत्र।"
        ),
        MantraJaap(
            id = "m_3",
            name = "गायत्री महामंत्र",
            mantraText = "ॐ भूर्भुवः स्वः तत्सवितुर्वरेण्यं\nभर्गो देवस्य धीमहि धियो यो नः प्रचोदयात्॥",
            meaning = "बुद्धि को सन्मार्ग पर प्रेरित करने वाला और तेज प्रदान करने वाला परम पावन वैदिक मंत्र।"
        ),
        MantraJaap(
            id = "m_4",
            name = "महामृत्युंजय मंत्र",
            mantraText = "ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम्।\nउर्वारुकमिव बन्धनान्मृत्य pushर्मुक्षीय मामृतात्॥",
            meaning = "समस्त भय, रोग और अकाल मृत्यु के संकटों को हरने वाला भगवान शिव का महामंत्र।"
        ),
        MantraJaap(
            id = "m_5",
            name = "राधे कृष्ण मंत्र",
            mantraText = "राधे राधे • जय श्री कृष्णा",
            meaning = "प्रेम, भक्ति और आनंद का संचार करने वाला श्री राधा-कृष्ण का युगल नाम।"
        ),
        MantraJaap(
            id = "m_6",
            name = "श्री राम जय राम मंत्र",
            mantraText = "श्री राम जय राम जय जय राम",
            meaning = "मन को शक्ति, धैर्य और मर्यादा प्रदान करने वाला तारक मंत्र।"
        )
    )
}
