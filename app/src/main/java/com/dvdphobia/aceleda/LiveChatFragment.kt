package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentLiveChatBinding

class LiveChatFragment : Fragment() {

    private var _binding: FragmentLiveChatBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLiveChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find Send text inside input bar (last child of root LinearLayout)
        val inputBar = binding.root.getChildAt(binding.root.childCount - 1) as? android.view.ViewGroup
        val sendText = inputBar?.getChildAt(1) as? android.widget.TextView
        sendText?.setOnClickListener {
            Toast.makeText(requireContext(), "Send tapped", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
