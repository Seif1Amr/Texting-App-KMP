package chatly.data.model

data class Message(
    val id: String,
    val senderId: String,
    val recipientId: String,
    val text: String,
    val timestamp: Long,
    val isRead: Boolean
)
