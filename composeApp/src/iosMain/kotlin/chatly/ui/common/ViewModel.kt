package chatly.ui.common

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel

actual open class ViewModel() {
    actual val viewModelScope: CoroutineScope = CoroutineScope(Dispatchers.Main.immediate + SupervisorJob())

    /**
     * Call this when the ViewModel is no longer used to cancel the scope.
     */
    fun onCleared() {
        viewModelScope.cancel()
    }
}
