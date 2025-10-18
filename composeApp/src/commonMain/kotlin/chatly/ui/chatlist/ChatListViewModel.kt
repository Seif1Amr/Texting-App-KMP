package chatly.ui.chatlist

import chatly.data.model.Conversation
import chatly.data.repository.ChatRepository
import chatly.ui.common.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatListViewModel(private val chatRepository: ChatRepository) : ViewModel() {

    private val _conversations = MutableStateFlow<List<Conversation>>(emptyList())
    val conversations: StateFlow<List<Conversation>> = _conversations

    init {
        viewModelScope.launch {
            _conversations.value = chatRepository.getConversations()
        }
    }
}
