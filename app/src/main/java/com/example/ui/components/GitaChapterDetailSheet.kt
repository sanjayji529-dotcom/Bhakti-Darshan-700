package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.models.GitaChapter
import com.example.data.models.GitaVerse
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron

@Composable
fun GitaChapterDetailSheet(
    chapter: GitaChapter,
    isSpeaking: Boolean,
    onSpeakVerse: (String) -> Unit,
    onStopAudio: () -> Unit,
    onShareVerse: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .clip(RoundedCornerShape(24.dp)),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            color = KesariyaSaffron,
                            shape = CircleShape,
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${chapter.chapterNumber}",
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "अध्याय ${chapter.chapterNumber} — ${chapter.sanskritName}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = BhaktiPurpleDark
                            )
                            Text(
                                text = "${chapter.englishName} • ${chapter.versesCount} श्लोक",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_gita_chapter_dialog")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "बंद करें")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Chapter Summary Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = BhaktiPurple.copy(alpha = 0.08f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "📖 अध्याय का सार (Summary):",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhaktiPurple
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = chapter.summary,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "प्रमुख दिव्य श्लोक व भावार्थ (Key Verses):",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = KesariyaSaffron
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Verses List
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f, fill = false)
                        .height(320.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(chapter.keyVerses) { verse ->
                        VerseCardItem(
                            verse = verse,
                            isSpeaking = isSpeaking,
                            onSpeak = {
                                onSpeakVerse("${verse.sanskrit}\n\nभावार्थ:\n${verse.hindiBhavarth}")
                            },
                            onStopAudio = onStopAudio,
                            onShare = {
                                onShareVerse(
                                    "भगवद गीता अध्याय ${verse.chapter}, श्लोक ${verse.verse}",
                                    "${verse.sanskrit}\n\nहिंदी भावार्थ:\n${verse.hindiBhavarth}\n\nजीवन में सीख:\n${verse.lifeApplication}"
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BhaktiPurple)
                ) {
                    Text("अध्याय पूरा हुआ (Close)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun VerseCardItem(
    verse: GitaVerse,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    onStopAudio: () -> Unit,
    onShare: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = KesariyaSaffron.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "श्लोक ${verse.chapter}.${verse.verse}",
                        color = KesariyaSaffron,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Row {
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier.size(32.dp).testTag("verse_audio_btn_${verse.chapter}_${verse.verse}")
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "श्लोक सुनें",
                            tint = BhaktiPurple,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = onShare,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "साझा करें",
                            tint = BhaktiPurple,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Sanskrit Shloka
            Text(
                text = verse.sanskrit,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = BhaktiPurpleDark,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Hindi Meaning
            Text(
                text = "भावार्थ: ${verse.hindiBhavarth}",
                fontSize = 13.sp,
                lineHeight = 18.5.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Practical application
            Surface(
                color = DivineGold.copy(alpha = 0.12f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "💡 सीख: ${verse.lifeApplication}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = BhaktiPurpleDark,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
