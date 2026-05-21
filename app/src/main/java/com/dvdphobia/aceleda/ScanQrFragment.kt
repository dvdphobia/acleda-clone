package com.dvdphobia.aceleda

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentScanQrBinding

class ScanQrFragment : Fragment() {

    private var _binding: FragmentScanQrBinding? = null
    private val binding get() = _binding!!
    private val handler = Handler(Looper.getMainLooper())
    private var isScanning = false
    private var scannedAmount: Double? = null
    private var scannedRecipient: String? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScanQrBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.scanButton.setOnClickListener {
            if (!isScanning) {
                startScanDemo()
            }
        }

        binding.copyResultButton.setOnClickListener {
            val result = binding.scanResultText.text.toString()
            if (result.isNotBlank() && result != "Scanning..." && result != "Tap Scan to simulate QR detection") {
                Toast.makeText(requireContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show()
            }
        }

        binding.payButton.setOnClickListener {
            payScanned()
        }
    }

    private fun startScanDemo() {
        isScanning = true
        scannedAmount = null
        scannedRecipient = null
        disablePayButton()
        binding.scanResultText.text = "Scanning..."
        binding.scanResultText.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white))
        binding.scanLine.translationY = 0f
        binding.scanLine.visibility = View.VISIBLE
        binding.scanLine.animate()
            .translationYBy(220f)
            .setDuration(1200)
            .withEndAction {
                binding.scanLine.animate()
                    .translationYBy(-220f)
                    .setDuration(1200)
                    .start()
            }
            .start()

        handler.postDelayed({
            binding.scanLine.visibility = View.INVISIBLE
            scannedRecipient = "SOK DARA"
            scannedAmount = 500_000.00
            binding.scanResultText.text = "ACLEDA-TRANSFER-9993847\nPay: SOK DARA\nAmount: KHR 500,000"
            binding.scanResultText.setTextColor(ContextCompat.getColor(requireContext(), R.color.accent_yellow))
            isScanning = false
            enablePayButton()
            Toast.makeText(requireContext(), "QR code scanned", Toast.LENGTH_SHORT).show()
        }, 2000)
    }

    private fun enablePayButton() {
        binding.payButton.alpha = 1.0f
        binding.payButton.isClickable = true
        binding.payButton.isFocusable = true
    }

    private fun disablePayButton() {
        binding.payButton.alpha = 0.4f
        binding.payButton.isClickable = false
        binding.payButton.isFocusable = false
    }

    private fun payScanned() {
        val amount = scannedAmount
        val recipient = scannedRecipient
        if (amount == null || recipient == null) {
            Toast.makeText(requireContext(), "No QR scanned yet", Toast.LENGTH_SHORT).show()
            return
        }
        if (!AppState.canDeduct(amount)) {
            Toast.makeText(requireContext(), "Insufficient balance", Toast.LENGTH_SHORT).show()
            return
        }
        val success = AppState.deduct(amount, recipient, TransactionType.SCAN_PAY)
        if (success) {
            Toast.makeText(requireContext(), "Paid KHR ${String.format("%,.2f", amount)} to $recipient", Toast.LENGTH_LONG).show()
            binding.scanResultText.text = "Tap Scan to simulate QR detection"
            binding.scanResultText.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white))
            disablePayButton()
            scannedAmount = null
            scannedRecipient = null
        } else {
            Toast.makeText(requireContext(), "Payment failed", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacksAndMessages(null)
        _binding = null
    }
}
