package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = arguments?.getString(ARG_TITLE) ?: "Detail"
        binding.detailTitle.text = title

        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val (content, buttonLabel, toast) = when (title) {
            "Balance" -> Triple("Available Balance\n\nKHR 12,450,000.00\nUSD 3,120.50", "View Statement", "Opening statement...")
            "Payments" -> Triple("Pay bills, utilities, and merchants\n\n• Electricity\n• Water\n• Internet\n• Mobile top-up", "New Payment", "Starting payment flow...")
            "Top-up" -> Triple("Mobile Top-up\n\n• Smart: 010 234 567\n• Metfone: 097 765 432\n• Cellcard: 012 345 678", "Recharge Now", "Top-up initiated")
            "Transfers" -> Triple("Transfer Funds\n\n• Own accounts\n• ACLEDA accounts\n• Other banks (NBC)\n• International", "New Transfer", "Transfer form opening...")
            "Deposits" -> Triple("Fixed Deposits\n\n• 3-month: 4.5% p.a.\n• 6-month: 5.0% p.a.\n• 12-month: 5.5% p.a.", "Open Deposit", "Deposit calculator opening...")
            "Loans" -> Triple("Loan Products\n\n• Personal Loan\n• Home Loan\n• Auto Loan\n• SME Loan", "Apply Now", "Loan application starting...")
            "Quick Cash" -> Triple("Quick Cash Withdrawal\n\nWithdraw without card\nusing QR code at ATM", "Generate QR", "Generating withdrawal QR...")
            "Toanchet Pay" -> Triple("Toanchet Pay\n\nACLEDA's mobile payment\nsolution for merchants\nand individuals", "Pay with Toanchet", "Toanchet pay opening...")
            "Public Services" -> Triple("Public Services\n\n• Tax payment\n• Customs\n• Traffic fines\n• Government fees", "Pay Service", "Service list loading...")
            "CSX Trade" -> Triple("CSX Trade\n\nCambodia Securities Exchange\n\n• View quotes\n• Buy/Sell orders\n• Portfolio", "Trade Now", "CSX trading opening...")
            "Cambodian Market" -> Triple("Cambodian Market\n\n• Local merchant deals\n• Promotions\n• Cashback offers", "Explore Deals", "Marketplace loading...")
            else -> Triple("Prototype Content\n\nThis screen demonstrates the\nfeature flow for the prototype.", "Continue", "$title action triggered")
        }

        binding.detailContentText.text = content
        binding.actionButtonLabel.text = buttonLabel

        binding.actionButton.setOnClickListener {
            Toast.makeText(requireContext(), toast, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_TITLE = "title"

        fun newInstance(title: String): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                }
            }
        }
    }
}
