package com.example.messenger

import com.example.messenger.data.MessengerRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MessengerRepositoryTest {
    @Test
    fun initialChatsContainsMockConversations() {
        val chats = MessengerRepository.initialChats()

        assertEquals(4, chats.size)
        assertTrue(chats.all { it.messages.isNotEmpty() })
    }

    @Test
    fun sendMessageUpdatesPreviewAndAddsOutgoingMessage() {
        val chat = MessengerRepository.initialChats().first()
        val updated = MessengerRepository.sendMessage(chat, "  Новый ответ  ", 100, "13:00")

        assertEquals("Новый ответ", updated.preview)
        assertEquals("Новый ответ", updated.messages.last().text)
        assertTrue(updated.messages.last().fromMe)
    }

    @Test
    fun blankMessageDoesNotChangeChat() {
        val chat = MessengerRepository.initialChats().first()
        val updated = MessengerRepository.sendMessage(chat, "   ", 100, "13:00")

        assertEquals(chat, updated)
    }
}
