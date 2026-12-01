package com.`as`.gamebooster

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.os.BatteryManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var root: LinearLayout
    private lateinit var infoText: TextView

    private val purple = Color.rgb(168, 85, 247)
    private val darkBg = Color.rgb(10, 8, 16)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = darkBg
        window.navigationBarColor = darkBg

        root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(24, 28, 24, 24)
        root.setBackgroundColor(darkBg)

        val scroll = ScrollView(this)
        scroll.addView(root)
        setContentView(scroll)

        addText("AS GAME BOOSTER", 29, purple, true)
        addText("ULTIMATE GAMING DASHBOARD", 12, Color.LTGRAY)
        addText("Welcome Gamer!", 23, Color.WHITE, true)
        addText("YOUR GAMING DEVICE", 18, purple, true)

        infoText = addText("", 15, Color.WHITE)
        refreshInfo()

        addButton("REFRESH DEVICE INFO") {
            refreshInfo()
            Toast.makeText(
                this, "Information Updated",
                Toast.LENGTH_SHORT
            ).show()
        }

        addText("GAMING FEATURES", 20, purple, true)

        addButton("GAME LAUNCHER") {
            Toast.makeText(
                this, "Game Launcher selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        addButton("GAMING MODE") {
            Toast.makeText(
                this, "Gaming Mode selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        addButton("FPS MONITOR") {
            Toast.makeText(
                this,
                "FPS support depends on device capabilities",
                Toast.LENGTH_LONG
            ).show()
        }

        addButton("BATTERY INFORMATION") {
            val battery = getSystemService(
                BATTERY_SERVICE
            ) as BatteryManager

            val level = battery.getIntProperty(
                BatteryManager.BATTERY_PROPERTY_CAPACITY
            )

            Toast.makeText(
                this, "Battery: $level%",
                Toast.LENGTH_SHORT
            ).show()
        }

        addText("NEON BLACK • PURPLE EDITION", 12, purple)
        addText("AS GAME BOOSTER 2026", 12, Color.GRAY)
    }

    private fun addText(
        value: String,
        size: Int,
        color: Int,
        bold: Boolean = false
    ): TextView {

        val text = TextView(this)
        text.text = value
        text.textSize = size.toFloat()
        text.setTextColor(color)

        if (bold) {
            text.typeface = Typeface.DEFAULT_BOLD
        }

        text.setPadding(4, 12, 4, 12)
        root.addView(text)

        return text
    }

    private fun addButton(
        value: String,
        action: () -> Unit
    ) {

        val button = Button(this)
        button.text = value
        button.textSize = 14f
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(
            Color.rgb(91, 33, 182)
        )

        button.setOnClickListener {
            action()
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(0, 8, 0, 8)
        root.addView(button, params)
    }

    private fun refreshInfo() {

        val manager = getSystemService(
            Context.ACTIVITY_SERVICE
        ) as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val totalRam = memory.totalMem / (1024 * 1024)
        val availableRam = memory.availMem / (1024 * 1024)

        val battery = getSystemService(
            BATTERY_SERVICE
        ) as BatteryManager

        val batteryLevel = battery.getIntProperty(
            BatteryManager.BATTERY_PROPERTY_CAPACITY
        )

        infoText.text = """
            Device: ${android.os.Build.MODEL}
            Android: ${android.os.Build.VERSION.RELEASE}
            Total RAM: ${totalRam} MB
            Available RAM: ${availableRam} MB
            Battery: ${batteryLevel}%
        """.trimIndent()
    }
}
