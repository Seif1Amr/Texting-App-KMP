package chatly.ui.chat

import chatly.data.model.Message
import chatly.data.repository.ChatRepository
import chatly.ui.common.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ChatViewModel(private val chatRepository: ChatRepository, private val conversationId: String) : ViewModel() {

    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    val messages: StateFlow<List<Message>> = _messages

    init {
        viewModelScope.launch {
            _messages.value = chatRepository.getMessages(conversationId)
        }
    }

    fun sendMessage(text: String) {
        viewModelScope.launch {
            val message = Message(
                id = "msg${System.currentTimeMillis()}",
                senderId = "YOU",
                recipientId = conversationId,
                text = text,
                timestamp = System.currentTimeMillis(),
                isRead = true
            )
            chatRepository.sendMessage(message)
            _messages.value = chatRepository.getMessages(conversationId)
        }
    }
}
