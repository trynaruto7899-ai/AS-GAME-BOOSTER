package com.`as`.gamebooster

import android.app.Activity
import android.app.ActivityManager
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.BatteryManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.animation.PropertyValuesHolder

class MainActivity : Activity() {

    private val purple = Color.rgb(170, 70, 255)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showIntro()
    }

    private fun showIntro() {
        val root = FrameLayout(this)

        val flameBackground = ImageView(this).apply {
            setImageResource(R.drawable.background_flame)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        root.addView(flameBackground, FrameLayout.LayoutParams(-1, -1))

        val overlay = View(this).apply {
            setBackgroundColor(0x99000000.toInt())
        }

        root.addView(overlay, FrameLayout.LayoutParams(-1, -1))

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        val logo = ImageView(this).apply {
            setImageResource(R.drawable.as_game_booster)
            scaleType = ImageView.ScaleType.FIT_CENTER
            alpha = 0f
        }

        content.addView(logo, LinearLayout.LayoutParams(190, 190))

        val title = TextView(this).apply {
            text = "AS GAME BOOSTER"
            textSize = 27f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            letterSpacing = 0.08f
            alpha = 0f
        }

        val titleParams = LinearLayout.LayoutParams(-2, -2)
        titleParams.topMargin = 22
        content.addView(title, titleParams)

        val subtitle = TextView(this).apply {
            text = "NEON GAMING EXPERIENCE"
            textSize = 12f
            setTextColor(purple)
            gravity = Gravity.CENTER
            letterSpacing = 0.15f
            alpha = 0f
        }

        val subParams = LinearLayout.LayoutParams(-2, -2)
        subParams.topMargin = 12
        content.addView(subtitle, subParams)

        val progress = ProgressBar(this).apply {
            isIndeterminate = true
            indeterminateDrawable.setTint(purple)
        }

        val progressParams = LinearLayout.LayoutParams(55, 55)
        progressParams.topMargin = 35
        content.addView(progress, progressParams)

        root.addView(content, FrameLayout.LayoutParams(-1, -1))

        setContentView(root)

        val logoAnimation = AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(logo, View.ALPHA, 0f, 1f),
                ObjectAnimator.ofPropertyValuesHolder(
                    logo,
                    PropertyValuesHolder.ofFloat(
                        View.SCALE_X, 0.65f, 1f
                    ),
                    PropertyValuesHolder.ofFloat(
                        View.SCALE_Y, 0.65f, 1f
                    )
                )
            )
            duration = 1000
            interpolator = DecelerateInterpolator()
        }

        logoAnimation.start()

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                title.animate().alpha(1f).setDuration(500).start()
                subtitle.animate().alpha(1f).setDuration(700).start()
            }
        }, 700)

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                showDashboard()
            }
        }, 3000)
    }

    private fun showDashboard() {
        val root = FrameLayout(this)

        val flameBackground = ImageView(this).apply {
            setImageResource(R.drawable.background_flame)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        root.addView(flameBackground, FrameLayout.LayoutParams(-1, -1))

        val overlay = View(this).apply {
            setBackgroundColor(0xBB080510.toInt())
        }

        root.addView(overlay, FrameLayout.LayoutParams(-1, -1))

        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 35, 20, 25)
        }

        val heading = TextView(this).apply {
            text = "AS GAME BOOSTER"
            textSize = 27f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        layout.addView(heading)

        val subheading = TextView(this).apply {
            text = "NEON GAMING EXPERIENCE"
            textSize = 12f
            setTextColor(purple)
            gravity = Gravity.CENTER
        }

        layout.addView(subheading)

        val info = TextView(this).apply {
            textSize = 16f
            setTextColor(white)
            setPadding(18, 18, 18, 18)
            setBackground(
                roundedBackground(0xCC171020.toInt(), purple)
            )
        }

        val infoParams = LinearLayout.LayoutParams(-1, -2)
        infoParams.topMargin = 30
        layout.addView(info, infoParams)

        fun refreshInfo() {
            val manager = getSystemService(ACTIVITY_SERVICE)
                    as ActivityManager

            val memory = ActivityManager.MemoryInfo()
            manager.getMemoryInfo(memory)

            val totalRam = memory.totalMem / (1024 * 1024)
            val freeRam = memory.availMem / (1024 * 1024)

            val battery = registerReceiver(
                null,
                IntentFilter(Intent.ACTION_BATTERY_CHANGED)
            )

            val level = battery?.getIntExtra(
                BatteryManager.EXTRA_LEVEL, -1
            ) ?: -1

            info.text = """
                DEVICE INFORMATION

                Model: ${android.os.Build.MODEL}
                Android: ${android.os.Build.VERSION.RELEASE}
                Total RAM: ${totalRam} MB
                Available RAM: ${freeRam} MB
                Battery: ${if (level >= 0) "$level%" else "Unknown"}
            """.trimIndent()
        }

        refreshInfo()

        fun addButton(label: String, action: () -> Unit) {
            val button = Button(this).apply {
                text = label
                textSize = 15f
                setTextColor(white)
                isAllCaps = false

                setBackground(
                    roundedBackground(0xFF32104F.toInt(), purple)
                )

                setOnClickListener {
                    action()
                }
            }

            val params = LinearLayout.LayoutParams(-1, 58)
            params.topMargin = 14
            layout.addView(button, params)
        }

        addButton("REFRESH DEVICE INFO") {
            refreshInfo()
        }

        addButton("GAME LAUNCHER") {
            val intent = packageManager.getLaunchIntentForPackage(
                "com.dts.freefireth"
            )

            if (intent != null) {
                startActivity(intent)
            } else {
                toast("Free Fire is not installed")
            }
        }

        addButton("GAMING MODE") {
            toast("Gaming Mode is a demo feature")
        }

        addButton("FPS MONITOR") {
            toast("FPS Monitor is not active yet")
        }

        addButton("BATTERY INFORMATION") {
            val batteryIntent = registerReceiver(
                null,
                IntentFilter(Intent.ACTION_BATTERY_CHANGED)
            )

            val level = batteryIntent?.getIntExtra(
                BatteryManager.EXTRA_LEVEL, -1
            ) ?: -1

            toast(
                "Battery: ${if (level >= 0) "$level%" else "Unknown"}"
            )
        }

        val footer = TextView(this).apply {
            text = "POWER YOUR GAMING EXPERIENCE"
            textSize = 11f
            setTextColor(purple)
            gravity = Gravity.CENTER
            setPadding(5, 30, 5, 15)
        }

        layout.addView(footer)

        scroll.addView(layout)

        root.addView(
            scroll,
            FrameLayout.LayoutParams(-1, -1)
        )

        setContentView(root)
    }

    private fun roundedBackground(
        color: Int,
        strokeColor: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = 22f
            setStroke(2, strokeColor)
        }
    }

    private fun toast(message: String) {
        android.widget.Toast.makeText(
            this,
            message,
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }
}
