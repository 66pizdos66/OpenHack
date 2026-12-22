package com.example.messenger.data

data class Message(
    val id: Long,
    val text: String,
    val fromMe: Boolean,
    val time: String,
)

data class Chat(
    val id: Long,
    val name: String,
    val initials: String,
    val preview: String,
    val time: String,
    val unread: Int = 0,
    val messages: List<Message>,
)

object MessengerRepository {
    fun initialChats(): List<Chat> = listOf(
        Chat(
            id = 1,
            name = "Алексей Иванов",
            initials = "АИ",
            preview = "Привет! Посмотри макет",
            time = "12:40",
            unread = 2,
            messages = listOf(
                Message(1, "Привет! Как продвигается работа?", false, "12:31"),
                Message(2, "Привет. Почти готов новый экран.", true, "12:34"),
                Message(3, "Отлично. Посмотри макет в конце дня.", false, "12:40"),
            ),
        ),
        Chat(
            id = 2,
            name = "Мария Смирнова",
            initials = "МС",
            preview = "Завтра созвонимся",
            time = "11:18",
            messages = listOf(
                Message(11, "Готова отправить финальный вариант.", false, "11:10"),
                Message(12, "Супер, посмотришь до завтра?", true, "11:12"),
                Message(13, "Да, созвонимся в десять.", false, "11:18"),
            ),
        ),
        Chat(
            id = 3,
            name = "Команда разработки",
            initials = "КР",
            preview = "Релиз перенесён на пятницу",
            time = "Вчера",
            unread = 5,
            messages = listOf(
                Message(21, "Провели финальное тестирование.", false, "Вчера"),
                Message(22, "Есть одна критическая ошибка.", false, "Вчера"),
                Message(23, "Релиз перенесён на пятницу.", false, "Вчера"),
            ),
        ),
        Chat(
            id = 4,
            name = "Дмитрий Петров",
            initials = "ДП",
            preview = "Спасибо!",
            time = "Пн",
            messages = listOf(
                Message(31, "Отправил тебе документы.", false, "Пн"),
                Message(32, "Получил, спасибо!", true, "Пн"),
            ),
        ),
    )

    fun sendMessage(chat: Chat, text: String, id: Long, time: String): Chat {
        val cleanText = text.trim()
        if (cleanText.isBlank()) return chat
        return chat.copy(
            preview = cleanText,
            time = time,
            unread = 0,
            messages = chat.messages + Message(id, cleanText, true, time),
        )
    }
}
