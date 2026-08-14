package com.example.ui.viewmodel

import android.app.Application
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BhaktiPreferences
import com.example.data.models.Bhajan
import com.example.data.models.BhaktiVideo
import com.example.data.models.GitaChapter
import com.example.data.models.GitaVerse
import com.example.data.models.KrishnaUpdesh
import com.example.data.models.MantraJaap
import com.example.data.models.SpiritualVichar
import com.example.data.repository.BhaktiRepository
import com.example.ui.audio.SpiritualAudioEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class BhaktiUiState(
    val currentTab: Int = 0,
    val updeshList: List<KrishnaUpdesh> = BhaktiRepository.dailyUpdeshList,
    val selectedUpdeshIndex: Int = 0,
    val vichars: List<SpiritualVichar> = BhaktiRepository.spiritualVichars,
    val selectedVicharIndex: Int = 0,
    val gitaChapters: List<GitaChapter> = BhaktiRepository.gitaChapters,
    val selectedChapter: GitaChapter? = null,
    val selectedVerse: GitaVerse? = null,
    val gitaSearchQuery: String = "",
    val videos: List<BhaktiVideo> = BhaktiRepository.videoList,
    val selectedVideoCategory: String = "सभी",
    val bhajans: List<Bhajan> = BhaktiRepository.bhajansAndAartis,
    val selectedBhajanCategory: String = "सभी",
    val activeBhajanReader: Bhajan? = null,
    val mantras: List<MantraJaap> = BhaktiRepository.mantras,
    val selectedMantraIndex: Int = 0,
    val malaBeadCount: Int = 0,
    val malaCompletedRounds: Int = 0,
    val favoriteIds: Set<String> = emptySet(),
    val isFlowerShowerActive: Boolean = false,
    val isVirtualDiyaLit: Boolean = true,
    val aartiSpeed: Float = 1f,
    val lyricsFontSizeDelta: Int = 0,
    val dateDisplayString: String = "",
    val panchangString: String = "भाद्रपद शुक्ल पक्ष • एकादशी • शुभ मुहूर्त"
)

class BhaktiViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = BhaktiPreferences(application)
    val audioEngine = SpiritualAudioEngine(application)

    private val _uiState = MutableStateFlow(BhaktiUiState())
    val uiState: StateFlow<BhaktiUiState> = _uiState.asStateFlow()

    init {
        val dateFormat = SimpleDateFormat("EEEE, d MMMM yyyy", Locale("hi", "IN"))
        val todayStr = try {
            dateFormat.format(Date())
        } catch (e: Exception) {
            "आज का पावन दिन"
        }
        _uiState.value = _uiState.value.copy(dateDisplayString = todayStr)

        viewModelScope.launch {
            prefs.favoriteIdsFlow.collectLatest { ids ->
                _uiState.value = _uiState.value.copy(favoriteIds = ids)
            }
        }

        viewModelScope.launch {
            prefs.malaCountFlow.collectLatest { count ->
                _uiState.value = _uiState.value.copy(malaBeadCount = count)
            }
        }

        viewModelScope.launch {
            prefs.totalRoundsFlow.collectLatest { rounds ->
                _uiState.value = _uiState.value.copy(malaCompletedRounds = rounds)
            }
        }

        viewModelScope.launch {
            prefs.fontSizeDeltaFlow.collectLatest { delta ->
                _uiState.value = _uiState.value.copy(lyricsFontSizeDelta = delta)
            }
        }
    }

    fun selectTab(tabIndex: Int) {
        _uiState.value = _uiState.value.copy(currentTab = tabIndex)
    }

    fun selectUpdesh(index: Int) {
        if (index in BhaktiRepository.dailyUpdeshList.indices) {
            _uiState.value = _uiState.value.copy(selectedUpdeshIndex = index)
        }
    }

    fun nextUpdesh() {
        val next = (_uiState.value.selectedUpdeshIndex + 1) % BhaktiRepository.dailyUpdeshList.size
        _uiState.value = _uiState.value.copy(selectedUpdeshIndex = next)
    }

    fun prevUpdesh() {
        val prev = if (_uiState.value.selectedUpdeshIndex - 1 < 0) {
            BhaktiRepository.dailyUpdeshList.size - 1
        } else {
            _uiState.value.selectedUpdeshIndex - 1
        }
        _uiState.value = _uiState.value.copy(selectedUpdeshIndex = prev)
    }

    fun nextVichar() {
        val next = (_uiState.value.selectedVicharIndex + 1) % BhaktiRepository.spiritualVichars.size
        _uiState.value = _uiState.value.copy(selectedVicharIndex = next)
    }

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            prefs.toggleFavorite(id)
        }
    }

    fun isFavorite(id: String): Boolean {
        return _uiState.value.favoriteIds.contains(id)
    }

    fun setVideoCategory(category: String) {
        _uiState.value = _uiState.value.copy(selectedVideoCategory = category)
    }

    fun setBhajanCategory(category: String) {
        _uiState.value = _uiState.value.copy(selectedBhajanCategory = category)
    }

    fun setGitaSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(gitaSearchQuery = query)
    }

    fun selectGitaChapter(chapter: GitaChapter?) {
        _uiState.value = _uiState.value.copy(selectedChapter = chapter)
    }

    fun selectGitaVerse(verse: GitaVerse?) {
        _uiState.value = _uiState.value.copy(selectedVerse = verse)
    }

    fun openBhajanReader(bhajan: Bhajan?) {
        _uiState.value = _uiState.value.copy(activeBhajanReader = bhajan)
    }

    fun adjustFontSize(delta: Int) {
        val newDelta = (_uiState.value.lyricsFontSizeDelta + delta).coerceIn(-4, 10)
        viewModelScope.launch {
            prefs.setFontSizeDelta(newDelta)
        }
    }

    // Jaap Mala Methods
    fun selectMantra(index: Int) {
        if (index in BhaktiRepository.mantras.indices) {
            _uiState.value = _uiState.value.copy(selectedMantraIndex = index)
        }
    }

    fun countMalaBead() {
        val current = _uiState.value.malaBeadCount + 1
        var rounds = _uiState.value.malaCompletedRounds

        if (current >= 108) {
            rounds += 1
            audioEngine.playMala108Complete()
            viewModelScope.launch {
                prefs.updateMalaCount(0, rounds)
            }
        } else {
            audioEngine.playMalaClick()
            viewModelScope.launch {
                prefs.updateMalaCount(current, rounds)
            }
        }
    }

    fun resetMalaCounter() {
        viewModelScope.launch {
            prefs.resetMala()
        }
    }

    // Puja / Aarti Ritual Methods
    fun ringTempleBell() {
        audioEngine.playTempleBell()
    }

    fun triggerFlowerShower() {
        audioEngine.playTempleBell()
        _uiState.value = _uiState.value.copy(isFlowerShowerActive = true)
        viewModelScope.launch {
            kotlinx.coroutines.delay(2500)
            _uiState.value = _uiState.value.copy(isFlowerShowerActive = false)
        }
    }

    fun toggleDiya() {
        _uiState.value = _uiState.value.copy(isVirtualDiyaLit = !_uiState.value.isVirtualDiyaLit)
    }

    fun speakText(text: String) {
        audioEngine.speak(text)
    }

    fun stopAudio() {
        audioEngine.stopSpeech()
    }

    fun toggleAmbientChant() {
        audioEngine.toggleAmbientChant(viewModelScope)
    }

    fun shareContent(title: String, body: String) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, "$title\n\n$body\n\n— Bhakti Darshan 700 (भक्ति दर्शन)")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val chooser = Intent.createChooser(shareIntent, "साझा करें (Share via)").apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        getApplication<Application>().startActivity(chooser)
    }

    fun openYouTubeChannel(url: String = "https://www.youtube.com/@BhaktiDarshan700") {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            getApplication<Application>().startActivity(intent)
        } catch (e: Exception) {
            val fallback = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/")).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            getApplication<Application>().startActivity(fallback)
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.release()
    }
}
