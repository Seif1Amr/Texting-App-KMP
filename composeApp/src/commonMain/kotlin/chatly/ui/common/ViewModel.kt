package chatly.ui.common

import kotlinx.coroutines.CoroutineScope

/**
 * A multiplatform ViewModel class.
 */
expect abstract class ViewModel() {
    /**
     * The CoroutineScope for this ViewModel.
     */
    val viewModelScope: CoroutineScope
}
