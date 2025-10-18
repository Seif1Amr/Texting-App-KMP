package chatly.ui.chatlist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import chatly.data.model.Conversation
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource

@Composable
fun ChatListScreen(conversations: List<Conversation>, onConversationClick: (Conversation) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(conversations) { conversation ->
            ConversationItem(conversation, onConversationClick)
        }
    }
}

@Composable
fun ConversationItem(conversation: Conversation, onConversationClick: (Conversation) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onConversationClick(conversation) }
            .padding(16.dp)
    ) {
        KamelImage(
            asyncPainterResource(conversation.participants.first().avatar),
            contentDescription = "${conversation.participants.first().name} avatar",
            modifier = Modifier.size(48.dp).clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(conversation.participants.first().name, style = MaterialTheme.typography.bodyLarge)
            Text(conversation.lastMessage.text, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
