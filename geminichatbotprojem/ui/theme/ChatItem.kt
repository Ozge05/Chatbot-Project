package com.example.geminichatbotprojem.ui.theme

data class ChatItem(val message: String, val type: ChatType) {
}

enum class ChatType {
    AI,
    USER
}