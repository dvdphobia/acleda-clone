package com.dvdphobia.aceleda

import java.util.Date
import java.util.UUID

enum class TransactionType {
    TRANSFER, PAYMENT, SCAN_PAY, TOP_UP, DEPOSIT
}

data class Transaction(
    val id: String = UUID.randomUUID().toString(),
    val type: TransactionType,
    val recipient: String,
    val amount: Double,
    val timestamp: Date = Date(),
    val status: String = "Completed"
) {
    fun formattedAmount(): String {
        val sign = when (type) {
            TransactionType.TOP_UP, TransactionType.DEPOSIT -> "+"
            else -> "-"
        }
        return "$sign KHR ${String.format("%,.2f", amount)}"
    }

    fun formattedTime(): String {
        val sdf = java.text.SimpleDateFormat("dd MMM, HH:mm", java.util.Locale.getDefault())
        return sdf.format(timestamp)
    }
}

object AppState {
    var balance: Double = 12_450_000.00
        private set

    private val _transactions = mutableListOf<Transaction>()
    val transactions: List<Transaction> get() = _transactions.toList()

    init {
        // Seed with one initial transaction so the list isn't empty on first launch
        _transactions.add(
            Transaction(
                type = TransactionType.DEPOSIT,
                recipient = "ACLEDA Bank",
                amount = 12_450_000.00
            )
        )
    }

    fun canDeduct(amount: Double): Boolean = balance >= amount

    fun deduct(amount: Double, recipient: String, type: TransactionType): Boolean {
        if (!canDeduct(amount)) return false
        balance -= amount
        _transactions.add(0, Transaction(type = type, recipient = recipient, amount = amount))
        return true
    }

    fun topUp(amount: Double) {
        balance += amount
        _transactions.add(0, Transaction(type = TransactionType.TOP_UP, recipient = "Self", amount = amount))
    }
}
