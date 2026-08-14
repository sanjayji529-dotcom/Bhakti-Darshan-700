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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Videocam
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron
import com.example.ui.theme.LotusPink
import com.example.ui.viewmodel.BhaktiUiState

@Composable
fun HomeScreen(
    uiState: BhaktiUiState,
    isSpeaking: Boolean,
    onNextUpdesh: () -> Unit,
    onPrevUpdesh: () -> Unit,
    onNextVichar: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSpeakUpdesh: (String) -> Unit,
    onStopSpeech: () -> Unit,
    onShare: (String, String) -> Unit,
    onOpenMala: () -> Unit,
    onOpenPuja: () -> Unit,
    onRingBell: () -> Unit,
    onFlowerShower: () -> Unit,
    onOpenYouTube: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentUpdesh = uiState.updeshList.getOrNull(uiState.selectedUpdeshIndex) ?: uiState.updeshList.first()
    val currentVichar = uiState.vichars.getOrNull(uiState.selectedVicharIndex) ?: uiState.vichars.first()
    val isUpdeshFav = uiState.favoriteIds.contains(currentUpdesh.id)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Spacer(modifier = Modifier.height(2.dp)) }

        // Hero Card with Krishna Devotional Artwork
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hero_krishna_card"),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.hero_krishna),
                        contentDescription = "श्री कृष्ण दर्शन",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    // Gradient overlay for high text readability
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        BhaktiPurpleDark.copy(alpha = 0.88f)
                                    ),
                                    startY = 60f
                                )
                            )
                    )

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(18.dp)
                    ) {
                        Surface(
                            color = KesariyaSaffron,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "✨ दिव्य दर्शन",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "🙏 जय श्री कृष्ण",
                            color = DivineGold,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "हर दिन भक्ति, ज्ञान और सकारात्मक विचार।",
                            color = Color.White.copy(alpha = 0.95f),
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Quick Spiritual Tools Grid (जाप माला, दैनिक दर्शन, मंदिर घंटी, पुष्प वर्षा)
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "📿 नित्य भक्ति साधना (Daily Spiritual Tools)",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = BhaktiPurpleDark
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickToolCard(
                        icon = "📿",
                        title = "जाप माला",
                        subtitle = "${uiState.malaCompletedRounds} माला पूर्ण",
                        badgeColor = KesariyaSaffron,
                        onClick = onOpenMala,
                        modifier = Modifier.weight(1f),
                        testTag = "quick_tool_mala"
                    )
                    QuickToolCard(
                        icon = "🪔",
                        title = "दैनिक आरती",
                        subtitle = "दर्शन व वंदना",
                        badgeColor = BhaktiPurple,
                        onClick = onOpenPuja,
                        modifier = Modifier.weight(1f),
                        testTag = "quick_tool_puja"
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickToolCard(
                        icon = "🔔",
                        title = "मंदिर घंटी",
                        subtitle = "ध्वनि स्पर्श",
                        badgeColor = DivineGold,
                        onClick = onRingBell,
                        modifier = Modifier.weight(1f),
                        testTag = "quick_tool_bell"
                    )
                    QuickToolCard(
                        icon = "🌸",
                        title = "पुष्प वर्षा",
                        subtitle = "प्रभु समर्पण",
                        badgeColor = LotusPink,
                        onClick = onFlowerShower,
                        modifier = Modifier.weight(1f),
                        testTag = "quick_tool_flowers"
                    )
                }
            }
        }

        // Section: आज का कृष्ण उपदेश (Today's Krishna Updesh)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("daily_updesh_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    // Title Bar with Nav Arrows
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("📖", fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = "आज का कृष्ण उपदेश",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BhaktiPurpleDark
                                )
                                Text(
                                    text = currentUpdesh.sourceChapter,
                                    fontSize = 11.5.sp,
                                    color = KesariyaSaffron,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = onPrevUpdesh,
                                modifier = Modifier.size(32.dp).testTag("prev_updesh_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "पिछला उपदेश",
                                    tint = BhaktiPurple,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = "${uiState.selectedUpdeshIndex + 1}/${uiState.updeshList.size}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            IconButton(
                                onClick = onNextUpdesh,
                                modifier = Modifier.size(32.dp).testTag("next_updesh_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "अगला उपदेश",
                                    tint = BhaktiPurple,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Sanskrit Shloka Box
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = BhaktiPurple.copy(alpha = 0.08f)
                    ) {
                        Text(
                            text = currentUpdesh.shlokaSanskrit,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhaktiPurpleDark,
                            lineHeight = 22.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Hindi Translation
                    Text(
                        text = "अनुवाद: ${currentUpdesh.hindiTranslation}",
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Practical Meaning
                    Surface(
                        color = DivineGold.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "💡 जीवन में सीख: ${currentUpdesh.practicalMeaning}",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(10.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Action Buttons (Play Audio, Favorite, Share)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = {
                                if (isSpeaking) {
                                    onStopSpeech()
                                } else {
                                    onSpeakUpdesh("${currentUpdesh.title}\n\n${currentUpdesh.shlokaSanskrit}\n\nअनुवाद:\n${currentUpdesh.hindiTranslation}\n\nजीवन में सीख:\n${currentUpdesh.practicalMeaning}")
                                }
                            },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSpeaking) KesariyaSaffron else BhaktiPurple
                            ),
                            modifier = Modifier.testTag("speak_updesh_btn")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isSpeaking) "रोकें (Stop)" else "उपदेश सुनें (Audio)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Row {
                            IconButton(
                                onClick = { onToggleFavorite(currentUpdesh.id) },
                                modifier = Modifier.testTag("fav_updesh_btn")
                            ) {
                                Icon(
                                    imageVector = if (isUpdeshFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "पसंदीदा",
                                    tint = if (isUpdeshFav) LotusPink else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            IconButton(
                                onClick = {
                                    onShare(
                                        currentUpdesh.title,
                                        "${currentUpdesh.shlokaSanskrit}\n\nअनुवाद:\n${currentUpdesh.hindiTranslation}\n\nजीवन सीख:\n${currentUpdesh.practicalMeaning}\n— ${currentUpdesh.sourceChapter}"
                                    )
                                },
                                modifier = Modifier.testTag("share_updesh_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "साझा करें",
                                    tint = BhaktiPurple
                                )
                            }
                        }
                    }
                }
            }
        }

        // Section: आज का विचार (Today's Spiritual Thought)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("daily_vichar_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = KesariyaSaffron.copy(alpha = 0.08f))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🌸", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "आज का विचार (Daily Vichar)",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = KesariyaSaffron
                            )
                        }

                        IconButton(
                            onClick = onNextVichar,
                            modifier = Modifier.size(32.dp).testTag("next_vichar_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "दूसरा विचार",
                                tint = KesariyaSaffron,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "“${currentVichar.quote}”",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 22.sp,
                        color = BhaktiPurpleDark,
                        textAlign = TextAlign.Start
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "— ${currentVichar.author} (${currentVichar.category})",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        IconButton(
                            onClick = {
                                onShare(
                                    "आज का विचार — Bhakti Darshan 700",
                                    "“${currentVichar.quote}”\n\n— ${currentVichar.author}"
                                )
                            },
                            modifier = Modifier
                                .size(32.dp)
                                .testTag("share_vichar_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "विचार साझा करें",
                                tint = KesariyaSaffron,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        // Section: YouTube Channel Link Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("youtube_channel_card"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BhaktiPurpleDark)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = Color(0xFFFF0000), // YouTube Red
                            shape = CircleShape,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Bhakti Darshan 700 Official",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "दैनिक कथा, भजन, श्रीमद्भगवद्गीता व प्रवचन",
                                color = DivineGoldLight,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = onOpenYouTube,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_youtube_btn"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF0000))
                    ) {
                        Text(
                            text = "▶ YouTube पर Bhakti Darshan देखें",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun QuickToolCard(
    icon: String,
    title: String,
    subtitle: String,
    badgeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = badgeColor.copy(alpha = 0.15f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = icon, fontSize = 20.sp)
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = BhaktiPurpleDark
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
