package com.dvdphobia.aceleda

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.FragmentMenuBinding
import com.google.android.material.card.MaterialCardView

class MenuFragment : Fragment() {

    private var _binding: FragmentMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Wire up menu card clicks by traversing the LinearLayout inside ScrollView
        val scrollView = binding.root.getChildAt(1) as? android.view.ViewGroup
        val linearLayout = scrollView?.getChildAt(0) as? android.view.ViewGroup
        linearLayout?.let { container ->
            for (i in 0 until container.childCount) {
                val card = container.getChildAt(i)
                if (card is MaterialCardView) {
                    val textView = card.getChildAt(0) as? android.widget.TextView
                    val label = textView?.text?.toString() ?: ""
                    card.setOnClickListener {
                        Toast.makeText(requireContext(), "$label tapped", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
