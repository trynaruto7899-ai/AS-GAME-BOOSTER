
package com.`as`.gamebooster

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var deviceInfo: TextView

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        val root = FrameLayout(this)

        // Purple Flame Background
        val background = ImageView(this)
        background.setImageResource(R.drawable.background_flame)
        background.scaleType = ImageView.ScaleType.CENTER_CROP

        root.addView(
            background,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        // Dark overlay
        val overlay = View(this)
        overlay.setBackgroundColor(Color.argb(145, 0, 0, 0))

        root.addView(
            overlay,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        val scroll = ScrollView(this)
        scroll.isFillViewport = true

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER_HORIZONTAL
        layout.setPadding(dp(20), dp(28), dp(20), dp(30))

        scroll.addView(layout)

        root.addView(
            scroll,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )

        // App Title
        val title = TextView(this)
        title.text = "AS GAME BOOSTER"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER
        title.setShadowLayer(dp(12).toFloat(), 0f, 0f, Color.MAGENTA)

        layout.addView(
            title,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(65)
            )
        )

        val subtitle = TextView(this)
        subtitle.text = "NEON GAMING EXPERIENCE"
        subtitle.textSize = 12f
        subtitle.setTextColor(Color.rgb(210, 140, 255))
        subtitle.gravity = Gravity.CENTER

        layout.addView(subtitle)

        addSpace(layout, 25)

        // Device Information Card
        val infoCard = LinearLayout(this)
        infoCard.orientation = LinearLayout.VERTICAL
        infoCard.setPadding(dp(16), dp(16), dp(16), dp(16))
        infoCard.background = roundedBackground(
            Color.argb(190, 15, 5, 25),
            Color.MAGENTA
        )

        val infoTitle = TextView(this)
        infoTitle.text = "DEVICE INFORMATION"
        infoTitle.textSize = 18f
        infoTitle.typeface = Typeface.DEFAULT_BOLD
        infoTitle.setTextColor(Color.WHITE)

        infoCard.addView(infoTitle)

        deviceInfo = TextView(this)
        deviceInfo.textSize = 15f
        deviceInfo.setTextColor(Color.WHITE)
        deviceInfo.setPadding(0, dp(15), 0, 0)

        infoCard.addView(deviceInfo)

        layout.addView(
            infoCard,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        addSpace(layout, 25)

        // Gaming Buttons
        addButton(layout, "REFRESH DEVICE INFO") {
            updateDeviceInfo()
            showMessage("Device information refreshed")
        }

        addButton(layout, "GAME LAUNCHER") {
            showMessage("Game Launcher selected")
        }

        addButton(layout, "GAMING MODE") {
            showMessage("Gaming Mode selected")
        }

        addButton(layout, "FPS MONITOR") {
            showMessage("FPS monitoring depends on device support")
        }

        addButton(layout, "BATTERY INFORMATION") {
            showBatteryInfo()
        }

        addSpace(layout, 20)

        val footer = TextView(this)
        footer.text = "POWERED BY AS GAMING"
        footer.textSize = 12f
        footer.setTextColor(Color.LTGRAY)
        footer.gravity = Gravity.CENTER

        layout.addView(footer)

        setContentView(root)

        updateDeviceInfo()
    }

    private fun roundedBackground(
        color: Int,
        borderColor: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(18).toFloat()
            setStroke(dp(2), borderColor)
        }
    }

    private fun addSpace(
        layout: LinearLayout,
        height: Int
    ) {
        val space = View(this)
        layout.addView(
            space,
            LinearLayout.LayoutParams(
                1,
                dp(height)
            )
        )
    }

    private fun addButton(
        layout: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this)
        button.text = text
        button.textSize = 14f
        button.typeface = Typeface.DEFAULT_BOLD
        button.setTextColor(Color.WHITE)
        button.isAllCaps = false
        button.background = roundedBackground(
            Color.argb(220, 35, 5, 55),
            Color.rgb(190, 40, 255)
        )

        button.setOnClickListener {
            action()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            dp(58)
        )
        params.setMargins(0, dp(7), 0, dp(7))

        layout.addView(button, params)
    }

    private fun updateDeviceInfo() {
        val manager = getSystemService(
            Context.ACTIVITY_SERVICE
        ) as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val totalRam = memory.totalMem / (1024 * 1024)
        val availableRam = memory.availMem / (1024 * 1024)

        val batteryIntent = registerReceiver(
            null,
            IntentFilterCompat.batteryFilter()
        )

        val batteryLevel = batteryIntent?.getIntExtra(
            BatteryManager.EXTRA_LEVEL,
            -1
        ) ?: -1

        val batteryText = if (batteryLevel >= 0) {
            "$batteryLevel%"
        } else {
            "Unavailable"
        }

        deviceInfo.text =
            "Device: ${Build.MODEL}\n\n" +
            "Android: ${Build.VERSION.RELEASE}\n\n" +
            "Total RAM: ${totalRam} MB\n\n" +
            "Available RAM: ${availableRam} MB\n\n" +
            "Battery: $batteryText"
    }

    private fun showBatteryInfo() {
        val intent = registerReceiver(
            null,
            IntentFilterCompat.batteryFilter()
        )

        val level = intent?.getIntExtra(
            BatteryManager.EXTRA_LEVEL,
            -1
        ) ?: -1

        showMessage("Battery level: ${if (level >= 0) "$level%" else "Unavailable"}")
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}

private object IntentFilterCompat {
    fun batteryFilter(): android.content.IntentFilter {
        return android.content.IntentFilter(
            Intent.ACTION_BATTERY_CHANGED
        )
    }
}
