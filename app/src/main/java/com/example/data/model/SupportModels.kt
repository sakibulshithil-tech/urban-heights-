package com.example.data.model

enum class TicketCategory(val displayName: String) {
    ORDER_ISSUE("Order Issue"),
    PAYMENT_ISSUE("Payment Issue"),
    REFUND_REQUEST("Refund Request"),
    RETURN_REQUEST("Return Request"),
    DELIVERY_PROBLEM("Delivery Problem"),
    PRODUCT_COMPLAINT("Product Complaint"),
    SELLER_COMPLAINT("Seller Complaint"),
    ACCOUNT_PROBLEM("Account Problem"),
    TECHNICAL_ISSUE("Technical Issue"),
    OTHER("Other")
}

enum class TicketStatus(val displayName: String) {
    OPEN("Open"),
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved"),
    CLOSED("Closed")
}

enum class ChatSender {
    USER, AI_BOT, HUMAN_AGENT
}

data class TicketReply(
    val id: String,
    val senderName: String,
    val senderType: String, // "USER" or "SUPPORT AGENT" or "ADMIN"
    val message: String,
    val timestamp: String,
    val attachmentUrl: String? = null
)

data class SupportTicket(
    val id: String,
    val category: TicketCategory,
    val subject: String,
    val description: String,
    val status: TicketStatus,
    val priority: String = "Normal", // Low, Normal, High, Urgent
    val createdAt: String,
    val updatedAt: String,
    val replies: List<TicketReply> = emptyList(),
    val attachments: List<String> = emptyList()
)

data class FaqItem(
    val id: String,
    val category: String, // "Order & Delivery", "Payment Issues", "Refund & Return", "Seller Support", "Buyer Support", "Warranty", "Account & Login", "Privacy & Security"
    val questionEn: String,
    val questionBn: String,
    val answerEn: String,
    val answerBn: String,
    val isFeatured: Boolean = false
)

data class SupportChatMessage(
    val id: String,
    val sender: ChatSender,
    val text: String,
    val timestamp: String,
    val attachmentUrl: String? = null,
    val isVoiceMessage: Boolean = false,
    val isRead: Boolean = true,
    val language: String = "EN" // "EN" or "BN"
)

data class SupportAgent(
    val id: String,
    val name: String,
    val role: String,
    val avatarUrl: String,
    val isOnline: Boolean = true,
    val rating: Double = 4.9,
    val responseTimeMinutes: Int = 3
)

data class CallbackRequest(
    val id: String,
    val customerName: String,
    val phone: String,
    val preferredTime: String,
    val issueCategory: String,
    val status: String = "PENDING"
)
