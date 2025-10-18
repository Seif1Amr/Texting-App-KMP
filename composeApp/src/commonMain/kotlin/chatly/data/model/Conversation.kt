package chatly.data.model

data class Conversation(
    val id: String,
    val participants: List<User>,
    val lastMessage: Message
)
