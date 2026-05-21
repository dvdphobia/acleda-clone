package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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

        with(binding) {
            balanceAmount.text = "KHR 12,450,000.00"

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
            else -> activity.openDetail(title)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
