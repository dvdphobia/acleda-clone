package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentTransferBinding

class TransferFragment : Fragment() {

    private var _binding: FragmentTransferBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransferBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.transferButton.setOnClickListener {
            performTransfer()
        }
    }

    private fun performTransfer() {
        val account = binding.accountInput.text?.toString()?.trim() ?: ""
        val amountText = binding.amountInput.text?.toString()?.trim() ?: ""
        val note = binding.noteInput.text?.toString()?.trim() ?: ""

        if (account.isBlank()) {
            binding.accountInput.error = "Enter recipient account"
            return
        }

        val amount = amountText.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            binding.amountInput.error = "Enter a valid amount"
            return
        }

        if (!AppState.canDeduct(amount)) {
            Toast.makeText(requireContext(), "Insufficient balance", Toast.LENGTH_SHORT).show()
            return
        }

        val success = AppState.deduct(amount, account, TransactionType.TRANSFER)
        if (success) {
            Toast.makeText(requireContext(), "Transferred KHR ${String.format("%,.2f", amount)} to $account", Toast.LENGTH_LONG).show()
            parentFragmentManager.popBackStack()
        } else {
            Toast.makeText(requireContext(), "Transfer failed", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
