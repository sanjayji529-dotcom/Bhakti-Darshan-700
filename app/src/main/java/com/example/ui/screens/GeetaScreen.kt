package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.models.GitaChapter
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron
import com.example.ui.viewmodel.BhaktiUiState

@Composable
fun GeetaScreen(
    uiState: BhaktiUiState,
    onSearchQueryChange: (String) -> Unit,
    onSelectChapter: (GitaChapter) -> Unit,
    onShareChapter: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val query = uiState.gitaSearchQuery.trim().lowercase()
    val filteredChapters = if (query.isEmpty()) {
        uiState.gitaChapters
    } else {
        uiState.gitaChapters.filter { ch ->
            ch.sanskritName.lowercase().contains(query) ||
            ch.englishName.lowercase().contains(query) ||
            ch.hindiMeaning.lowercase().contains(query) ||
            ch.summary.lowercase().contains(query) ||
            ch.chapterNumber.toString() == query
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item { Spacer(modifier = Modifier.height(2.dp)) }

        // Hero Banner with Gita Updesh Painting
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("geeta_hero_card"),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.hero_gita),
                        contentDescription = "गीता उपदेश कुरुक्षेत्र",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Gradient overlay
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        BhaktiPurpleDark.copy(alpha = 0.9f)
                                    ),
                                    startY = 50f
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Surface(
                            color = KesariyaSaffron,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "📖 18 संपूर्ण अध्याय",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "श्रीमद्भगवद्गीता ज्ञान",
                            color = DivineGold,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "भगवान श्रीकृष्ण द्वारा अर्जुन को दिया गया सनातन उपदेश",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        // Search Gita Chapters/Topics Bar
        item {
            OutlinedTextField(
                value = uiState.gitaSearchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("geeta_search_field"),
                placeholder = { Text("अध्याय या विषय खोजें (उदा. कर्म, सांख्य, भक्ति)...", fontSize = 13.sp) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "खोजें",
                        tint = BhaktiPurple
                    )
                },
                trailingIcon = {
                    if (uiState.gitaSearchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Default.Close, contentDescription = "साफ़ करें")
                        }
                    }
                },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BhaktiPurple,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                singleLine = true
            )
        }

        // Chapters Count Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "अध्याय सूची (Chapters)",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = BhaktiPurpleDark
                )
                Text(
                    text = "${filteredChapters.size} अध्याय उपलब्ध",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = KesariyaSaffron
                )
            }
        }

        // Chapters List
        items(filteredChapters) { chapter ->
            ChapterCardItem(
                chapter = chapter,
                onClick = { onSelectChapter(chapter) },
                onShare = {
                    onShareChapter(
                        "श्रीमद्भगवद्गीता — अध्याय ${chapter.chapterNumber} (${chapter.sanskritName})",
                        "📖 अध्याय ${chapter.chapterNumber}: ${chapter.sanskritName} (${chapter.englishName})\n\nअर्थ: ${chapter.hindiMeaning}\nकुल श्लोक: ${chapter.versesCount}\n\nसार संक्षेप:\n${chapter.summary}"
                    )
                }
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun ChapterCardItem(
    chapter: GitaChapter,
    onClick: () -> Unit,
    onShare: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("gita_chapter_${chapter.chapterNumber}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Chapter Number Badge
                Surface(
                    color = BhaktiPurple.copy(alpha = 0.12f),
                    shape = CircleShape,
                    modifier = Modifier.size(46.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "${chapter.chapterNumber}",
                            color = BhaktiPurpleDark,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "अध्याय ${chapter.chapterNumber} — ${chapter.sanskritName}",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhaktiPurpleDark,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = DivineGold.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "${chapter.versesCount} श्लोक",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = BhaktiPurpleDark,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = chapter.hindiMeaning,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = KesariyaSaffron
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = chapter.summary,
                fontSize = 12.5.sp,
                lineHeight = 18.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📖 पूरा अध्याय व प्रमुख श्लोक पढ़ें →",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = BhaktiPurple
                )

                IconButton(
                    onClick = onShare,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("share_gita_chapter_${chapter.chapterNumber}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "अध्याय साझा करें",
                        tint = BhaktiPurple,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
