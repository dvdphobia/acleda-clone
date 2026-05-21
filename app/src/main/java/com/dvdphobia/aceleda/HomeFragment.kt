package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        updateBalance()
        setupCardClicks()
        renderRecentActivity()
    }

    override fun onResume() {
        super.onResume()
        updateBalance()
        renderRecentActivity()
    }

    private fun updateBalance() {
        binding.balanceAmount.text = "KHR ${String.format("%,.2f", AppState.balance)}"
    }

    private fun setupCardClicks() {
        with(binding) {
            balanceCard.setOnClickListener { openDetail("Balance") }
            paymentsCard.setOnClickListener { openDetail("Payments") }
            topUpCard.setOnClickListener { openDetail("Top-up") }
            cardsCard.setOnClickListener { openDetail("Cards") }
            scanQrCard.setOnClickListener { openDetail("Scan QR") }
            transfersCard.setOnClickListener { openDetail("Transfers") }
            depositsCard.setOnClickListener { openDetail("Deposits") }
            loansCard.setOnClickListener { openDetail("Loans") }
            quickCashCard.setOnClickListener { openDetail("Quick Cash") }
            toanchetPayCard.setOnClickListener { openDetail("Toanchet Pay") }
            publicServicesCard.setOnClickListener { openDetail("Public Services") }
            csxTradeCard.setOnClickListener { openDetail("CSX Trade") }
            cambodianMarketCard.setOnClickListener { openDetail("Cambodian Market") }
        }
    }

    private fun openDetail(title: String) {
        val activity = activity as? DashboardActivity ?: return
        when (title) {
            "Cards" -> activity.openCards()
            "Scan QR" -> activity.openScanQr()
            "Transfers" -> activity.openTransfer()
            else -> activity.openDetail(title)
        }
    }

    private fun renderRecentActivity() {
        val container = binding.recentActivityContainer
        container.removeAllViews()

        val transactions = AppState.transactions.take(5)
        if (transactions.isEmpty()) {
            val empty = TextView(requireContext()).apply {
                text = "No recent activity"
                setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white))
                textSize = 14f
                setPadding(0, 8, 0, 8)
            }
            container.addView(empty)
            return
        }

        transactions.forEach { tx ->
            val item = LayoutInflater.from(requireContext())
                .inflate(R.layout.item_recent_activity, container, false)

            val typeText = item.findViewById<TextView>(R.id.txType)
            val recipientText = item.findViewById<TextView>(R.id.txRecipient)
            val amountText = item.findViewById<TextView>(R.id.txAmount)
            val timeText = item.findViewById<TextView>(R.id.txTime)

            typeText.text = tx.type.name.replace("_", " ")
            recipientText.text = tx.recipient
            amountText.text = tx.formattedAmount()
            timeText.text = tx.formattedTime()

            val amountColor = when (tx.type) {
                TransactionType.TOP_UP, TransactionType.DEPOSIT -> android.R.color.holo_green_light
                else -> android.R.color.holo_red_light
            }
            amountText.setTextColor(ContextCompat.getColor(requireContext(), amountColor))

            container.addView(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
