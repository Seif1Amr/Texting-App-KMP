package chatly.data.repository

import chatly.data.model.Conversation
import chatly.data.model.Message

interface ChatRepository {
    fun getConversations(): List<Conversation>
    fun getMessages(conversationId: String): List<Message>
    fun sendMessage(message: Message)
}
