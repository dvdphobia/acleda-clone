package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentCardsBinding

class CardsFragment : Fragment() {

    private var _binding: FragmentCardsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCardsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.addCardButton.setOnClickListener {
            Toast.makeText(requireContext(), "Add card coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.card1.setOnClickListener {
            Toast.makeText(requireContext(), "Debit card selected", Toast.LENGTH_SHORT).show()
        }

        binding.card2.setOnClickListener {
            Toast.makeText(requireContext(), "Credit card selected", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
