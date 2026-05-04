package div.zone.socialmediascan

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

data class SocialMediaUiState(
    val searchQuery: String = "",
    val searchUrlToShow: String? = null
)

class SocialMediaViewModel : ViewModel() {
    private val _uiState = mutableStateOf(SocialMediaUiState())
    val uiState: State<SocialMediaUiState> = _uiState

    fun onQueryChanged(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun search() {
        if (_uiState.value.searchQuery.isNotBlank()) {
            val url = "https://www.google.com/search?q=${_uiState.value.searchQuery.trim()}"
            _uiState.value = _uiState.value.copy(searchUrlToShow = url)
        }
    }

    fun onDialogDismissed() {
        _uiState.value = _uiState.value.copy(searchUrlToShow = null)
    }
}
