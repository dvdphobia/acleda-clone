package com.dvdphobia.aceleda

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dvdphobia.aceleda.databinding.ActivityPinBinding

class PinActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPinBinding
    private val pinBuilder = StringBuilder()
    private val correctPin = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPinBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupKeypad()
    }

    private fun setupKeypad() {
        val numberIds = listOf(
            binding.key1 to '1',
            binding.key2 to '2',
            binding.key3 to '3',
            binding.key4 to '4',
            binding.key5 to '5',
            binding.key6 to '6',
            binding.key7 to '7',
            binding.key8 to '8',
            binding.key9 to '9',
            binding.key0 to '0'
        )

        numberIds.forEach { (view, digit) ->
            view.setOnClickListener { addDigit(digit) }
        }

        binding.keyBackspace.setOnClickListener { removeDigit() }
        binding.keyClear.setOnClickListener { clearPin() }
    }

    private fun addDigit(digit: Char) {
        if (pinBuilder.length >= 6) return
        pinBuilder.append(digit)
        updateDots()
        if (pinBuilder.length == 6) {
            validatePin()
        }
    }

    private fun removeDigit() {
        if (pinBuilder.isNotEmpty()) {
            pinBuilder.setLength(pinBuilder.length - 1)
            updateDots()
        }
    }

    private fun clearPin() {
        pinBuilder.setLength(0)
        updateDots()
    }

    private fun updateDots() {
        val dots = listOf(binding.dot1, binding.dot2, binding.dot3, binding.dot4, binding.dot5, binding.dot6)
        dots.forEachIndexed { index, view ->
            view.setBackgroundResource(if (index < pinBuilder.length) R.drawable.pin_dot_filled else R.drawable.pin_dot_empty)
        }
    }

    private fun validatePin() {
        val entered = pinBuilder.toString()
        if (entered == correctPin) {
            Toast.makeText(this, "PIN correct", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT).show()
            clearPin()
        }
    }
}
