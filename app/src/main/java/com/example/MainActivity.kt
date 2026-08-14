package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.BhajanLyricSheet
import com.example.ui.components.BhaktiHeader
import com.example.ui.components.FlowerShowerEffect
import com.example.ui.components.GitaChapterDetailSheet
import com.example.ui.components.JaapMalaDialog
import com.example.ui.components.VirtualPujaSheet
import com.example.ui.screens.BhajanScreen
import com.example.ui.screens.GeetaScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.VideosScreen
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.BhaktiViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: BhaktiViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BhaktiAppContent(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun BhaktiAppContent(viewModel: BhaktiViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.audioEngine.isSpeaking
    val isAmbientPlaying by viewModel.audioEngine.isAmbientPlaying

    var showMalaDialog by remember { mutableStateOf(false) }
    var showPujaDialog by remember { mutableStateOf(false) }

    val navItems = listOf(
        NavigationItemData("मुख्य", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        NavigationItemData("वीडियो", Icons.Filled.PlayCircle, Icons.Outlined.PlayCircle, "nav_videos"),
        NavigationItemData("गीता ज्ञान", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_geeta"),
        NavigationItemData("भजन", Icons.Filled.MusicNote, Icons.Outlined.MusicNote, "nav_bhajan")
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BhaktiHeader(
                dateString = uiState.dateDisplayString,
                panchangString = uiState.panchangString,
                isAmbientPlaying = isAmbientPlaying,
                onToggleAmbient = { viewModel.toggleAmbientChant() },
                onShareApp = {
                    viewModel.shareContent(
                        "Bhakti Darshan 700 — भक्ति, ज्ञान व श्रीकृष्ण उपदेश",
                        "हर दिन भक्ति, ज्ञान, संपूर्ण भगवद गीता सार, कृष्ण उपदेश और मनमोहक भजनों के लिए 'Bhakti Darshan 700' ऐप डाउनलोड करें। जय श्री कृष्ण! 🙏"
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.navigationBarsPadding(),
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                navItems.forEachIndexed { index, item ->
                    val isSelected = uiState.currentTab == index
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(index) },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.label
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontSize = 11.5.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = BhaktiPurpleDark,
                            indicatorColor = BhaktiPurple,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag(item.testTag)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (uiState.currentTab) {
                0 -> HomeScreen(
                    uiState = uiState,
                    isSpeaking = isSpeaking,
                    onNextUpdesh = { viewModel.nextUpdesh() },
                    onPrevUpdesh = { viewModel.prevUpdesh() },
                    onNextVichar = { viewModel.nextVichar() },
                    onToggleFavorite = { viewModel.toggleFavorite(it) },
                    onSpeakUpdesh = { viewModel.speakText(it) },
                    onStopSpeech = { viewModel.stopAudio() },
                    onShare = { title, body -> viewModel.shareContent(title, body) },
                    onOpenMala = { showMalaDialog = true },
                    onOpenPuja = { showPujaDialog = true },
                    onRingBell = { viewModel.ringTempleBell() },
                    onFlowerShower = { viewModel.triggerFlowerShower() },
                    onOpenYouTube = { viewModel.openYouTubeChannel() }
                )
                1 -> VideosScreen(
                    uiState = uiState,
                    onSelectCategory = { viewModel.setVideoCategory(it) },
                    onPlayVideo = { viewModel.openYouTubeChannel(it) },
                    onShareVideo = { title, body -> viewModel.shareContent(title, body) }
                )
                2 -> GeetaScreen(
                    uiState = uiState,
                    onSearchQueryChange = { viewModel.setGitaSearchQuery(it) },
                    onSelectChapter = { viewModel.selectGitaChapter(it) },
                    onShareChapter = { title, body -> viewModel.shareContent(title, body) }
                )
                3 -> BhajanScreen(
                    uiState = uiState,
                    onSelectCategory = { viewModel.setBhajanCategory(it) },
                    onSelectBhajan = { viewModel.openBhajanReader(it) },
                    onToggleFavorite = { viewModel.toggleFavorite(it) }
                )
            }

            // Global floating flower shower animation
            FlowerShowerEffect(isActive = uiState.isFlowerShowerActive)
        }
    }

    // Jaap Mala Dialog
    if (showMalaDialog) {
        JaapMalaDialog(
            mantras = uiState.mantras,
            selectedMantraIndex = uiState.selectedMantraIndex,
            currentCount = uiState.malaBeadCount,
            completedRounds = uiState.malaCompletedRounds,
            onSelectMantra = { viewModel.selectMantra(it) },
            onCountBead = { viewModel.countMalaBead() },
            onReset = { viewModel.resetMalaCounter() },
            onDismiss = { showMalaDialog = false }
        )
    }

    // Virtual Puja & Aarti Sheet
    if (showPujaDialog) {
        VirtualPujaSheet(
            isDiyaLit = uiState.isVirtualDiyaLit,
            isFlowerShowerActive = uiState.isFlowerShowerActive,
            isAartiSpeaking = isSpeaking,
            onToggleDiya = { viewModel.toggleDiya() },
            onRingBell = { viewModel.ringTempleBell() },
            onOfferFlowers = { viewModel.triggerFlowerShower() },
            onPlayAartiAudio = {
                if (isSpeaking) {
                    viewModel.stopAudio()
                } else {
                    val aarti = uiState.bhajans.firstOrNull { it.category == "आरती" }
                    if (aarti != null) {
                        viewModel.speakText("${aarti.title}\n\n${aarti.lyrics}")
                    }
                }
            },
            onDismiss = { showPujaDialog = false }
        )
    }

    // Selected Gita Chapter Detail Sheet
    uiState.selectedChapter?.let { chapter ->
        GitaChapterDetailSheet(
            chapter = chapter,
            isSpeaking = isSpeaking,
            onSpeakVerse = { viewModel.speakText(it) },
            onStopAudio = { viewModel.stopAudio() },
            onShareVerse = { title, body -> viewModel.shareContent(title, body) },
            onDismiss = { viewModel.selectGitaChapter(null) }
        )
    }

    // Active Bhajan Lyric Sheet
    uiState.activeBhajanReader?.let { bhajan ->
        BhajanLyricSheet(
            bhajan = bhajan,
            isFavorite = viewModel.isFavorite(bhajan.id),
            isSpeaking = isSpeaking,
            fontSizeDelta = uiState.lyricsFontSizeDelta,
            onToggleFavorite = { viewModel.toggleFavorite(bhajan.id) },
            onSpeakLyrics = {
                if (isSpeaking) {
                    viewModel.stopAudio()
                } else {
                    viewModel.speakText("${bhajan.title}\n\n${bhajan.lyrics}")
                }
            },
            onAdjustFontSize = { viewModel.adjustFontSize(it) },
            onShare = {
                viewModel.shareContent(
                    bhajan.title,
                    "${bhajan.title} (${bhajan.deity})\n\n${bhajan.lyrics}"
                )
            },
            onDismiss = { viewModel.openBhajanReader(null) }
        )
    }
}

private data class NavigationItemData(
    val label: String,
    val selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val testTag: String
)
