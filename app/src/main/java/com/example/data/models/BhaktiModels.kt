package com.example.data.models

data class KrishnaUpdesh(
    val id: String,
    val title: String,
    val shlokaSanskrit: String,
    val hindiTranslation: String,
    val practicalMeaning: String,
    val sourceChapter: String,
    val tags: List<String> = emptyList(),
    val isFavorite: Boolean = false
)

data class SpiritualVichar(
    val id: String,
    val quote: String,
    val author: String = "श्रीकृष्ण",
    val category: String = "जीवन दर्शन",
    val dateTag: String = "आज का विचार"
)

data class GitaChapter(
    val chapterNumber: Int,
    val sanskritName: String,
    val englishName: String,
    val hindiMeaning: String,
    val versesCount: Int,
    val summary: String,
    val keyVerses: List<GitaVerse> = emptyList()
)

data class GitaVerse(
    val chapter: Int,
    val verse: Int,
    val sanskrit: String,
    val transliteration: String,
    val hindiBhavarth: String,
    val lifeApplication: String
)

data class BhaktiVideo(
    val id: String,
    val title: String,
    val subtitle: String,
    val duration: String,
    val category: String, // "उपदेश", "गीता ज्ञान", "महाभारत", "भजन"
    val youtubeUrl: String,
    val views: String = "50K+ दर्शन",
    val highlightBadge: String? = null
)

data class Bhajan(
    val id: String,
    val title: String,
    val subtitle: String,
    val deity: String,
    val lyrics: String,
    val duration: String,
    val audioDurationSec: Int = 180,
    val category: String = "भजन", // "भजन", "आरती", "चालीसा", "स्तोत्र"
    val isFavorite: Boolean = false
)

data class MantraJaap(
    val id: String,
    val name: String,
    val mantraText: String,
    val meaning: String,
    val recommendedCount: Int = 108
)
