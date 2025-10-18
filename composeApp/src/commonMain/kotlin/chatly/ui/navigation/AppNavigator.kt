package chatly.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import chatly.data.repository.ChatRepositoryImpl
import chatly.ui.chat.ChatScreen
import chatly.ui.chat.ChatViewModel
import chatly.ui.chatlist.ChatListScreen
import chatly.ui.chatlist.ChatListViewModel
import chatly.ui.login.LoginScreen
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun AppNavigator() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }
    val chatRepository = remember { ChatRepositoryImpl() }

    try {
        when (val screen = currentScreen) {
            is Screen.Login -> {
                LoginScreen(
                    onLoginSuccess = { currentScreen = Screen.ChatList }
                )
            }
            is Screen.ChatList -> {
                val viewModel = remember { ChatListViewModel(chatRepository) }
                val conversations by viewModel.conversations.collectAsState()
                ChatListScreen(
                    conversations = conversations,
                    onConversationClick = { currentScreen = Screen.Chat(it.id) }
                )
            }
            is Screen.Chat -> {
                val viewModel = remember { ChatViewModel(chatRepository, screen.conversationId) }
                val messages by viewModel.messages.collectAsState()
                ChatScreen(
                    messages = messages,
                    onSendMessage = { viewModel.sendMessage(it) }
                )
            }
        }
    } catch (e: Exception) {
        if (e is CancellationException) {
            throw e
        }
        currentScreen = Screen.Login
    }
}

sealed class Screen {
    object Login : Screen()
    object ChatList : Screen()
    data class Chat(val conversationId: String) : Screen()
}
