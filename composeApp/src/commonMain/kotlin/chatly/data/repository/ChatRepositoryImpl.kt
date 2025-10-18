package chatly.data.repository

import chatly.data.model.Conversation
import chatly.data.model.Message
import chatly.data.model.User

class ChatRepositoryImpl : ChatRepository {

    private val mockUsers = listOf(
        User("1", "Alice", "https://i.pravatar.cc/100?img=1"),
        User("2", "Bob", "https://i.pravatar.cc/100?img=2"),
        User("BOT", "Bot", "")
    )

    private val mockMessages = mutableListOf(
        Message("m1", "1", "YOU", "Hey! How are you?", 1696500000000, true),
        Message("m2", "YOU", "1", "I’m good! You?", 1696501000000, true),
        Message("m3", "2", "YOU", "See you tomorrow!", 1696400000000, true)
    )

    private val mockConversations = mutableListOf(
        Conversation(
            id = "1",
            participants = listOf(mockUsers[0]),
            lastMessage = mockMessages[0]
        ),
        Conversation(
            id = "2",
            participants = listOf(mockUsers[1]),
            lastMessage = mockMessages[2]
        )
    )

    override fun getConversations(): List<Conversation> {
        return mockConversations
    }

    override fun getMessages(conversationId: String): List<Message> {
        return mockMessages.filter { it.senderId == conversationId || it.recipientId == conversationId }
    }

    override fun sendMessage(message: Message) {
        mockMessages.add(message)
        // Simulate a bot reply
        if (message.recipientId != "BOT") {
            val botReply = Message(
                id = "msg${mockMessages.size + 1}",
                senderId = "BOT",
                recipientId = "YOU",
                text = "Got it!",
                timestamp = System.currentTimeMillis(),
                isRead = false
            )
            mockMessages.add(botReply)
        }
    }
}
