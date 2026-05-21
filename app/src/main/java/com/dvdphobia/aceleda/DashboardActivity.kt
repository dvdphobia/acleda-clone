package com.dvdphobia.aceleda

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.dvdphobia.aceleda.databinding.ActivityDashboardBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val timeHandler = Handler(Looper.getMainLooper())
    private val timeFormat = SimpleDateFormat("dd/MM/yy HH:mm", Locale.getDefault())

    private val timeUpdater = object : Runnable {
        override fun run() {
            updateTime()
            timeHandler.postDelayed(this, 60_000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        updateTime()
        timeHandler.post(timeUpdater)

        if (savedInstanceState == null) {
            openTab(Tab.HOME)
        }

        setupBottomNavigation()
    }

    override fun onDestroy() {
        super.onDestroy()
        timeHandler.removeCallbacks(timeUpdater)
    }

    private fun updateTime() {
        binding.timeText.text = timeFormat.format(Date())
    }

    private fun setupBottomNavigation() {
        binding.navHome.setOnClickListener { openTab(Tab.HOME) }
        binding.navFavorite.setOnClickListener { openTab(Tab.FAVORITE) }
        binding.navLiveChat.setOnClickListener { openTab(Tab.LIVE_CHAT) }
        binding.navMenu.setOnClickListener { openTab(Tab.MENU) }
    }

    fun openTab(tab: Tab) {
        supportFragmentManager.popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE)

        val fragment = when (tab) {
            Tab.HOME -> HomeFragment()
            Tab.FAVORITE -> FavoriteFragment()
            Tab.LIVE_CHAT -> LiveChatFragment()
            Tab.MENU -> MenuFragment()
        }

        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()

        updateNavState(tab)
    }

    fun openCards() {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, CardsFragment())
            .addToBackStack(null)
            .commit()
    }

    fun openScanQr() {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, ScanQrFragment())
            .addToBackStack(null)
            .commit()
    }

    fun openTransfer() {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, TransferFragment())
            .addToBackStack(null)
            .commit()
    }

    fun openDetail(title: String) {
        val fragment = DetailFragment.newInstance(title)
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun updateNavState(activeTab: Tab) {
        setNavActive(binding.navHome, binding.navHomeBg, binding.navHomeIcon, binding.navHomeLabel, activeTab == Tab.HOME)
        setNavActive(binding.navFavorite, binding.navFavoriteBg, binding.navFavoriteIcon, binding.navFavoriteLabel, activeTab == Tab.FAVORITE)
        setNavActive(binding.navLiveChat, binding.navLiveChatBg, binding.navLiveChatIcon, binding.navLiveChatLabel, activeTab == Tab.LIVE_CHAT)
        setNavActive(binding.navMenu, binding.navMenuBg, binding.navMenuIcon, binding.navMenuLabel, activeTab == Tab.MENU)
    }

    private fun setNavActive(
        container: View,
        bg: View,
        icon: ImageView,
        label: TextView,
        isActive: Boolean
    ) {
        if (isActive) {
            bg.visibility = View.VISIBLE
            icon.setColorFilter(ContextCompat.getColor(this, R.color.accent_yellow))
            label.setTextColor(ContextCompat.getColor(this, R.color.accent_yellow))
        } else {
            bg.visibility = View.INVISIBLE
            icon.setColorFilter(ContextCompat.getColor(this, android.R.color.white))
            label.setTextColor(ContextCompat.getColor(this, android.R.color.white))
        }
    }

    enum class Tab {
        HOME, FAVORITE, LIVE_CHAT, MENU
    }
}
