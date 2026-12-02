
package com.`as`.gamebooster

import android.app.Activity
import android.app.ActivityManager
import android.app.AlertDialog
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.BatteryManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.*
import android.animation.ObjectAnimator
import android.animation.AnimatorSet
import android.animation.PropertyValuesHolder

class MainActivity : Activity() {

    private val purple = Color.rgb(170, 70, 255)
    private val white = Color.WHITE

    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showIntro()
    }

    private fun showIntro() {
        val root = FrameLayout(this)

        val bg = ImageView(this).apply {
            setImageResource(R.drawable.background_flame)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }
        root.addView(bg, FrameLayout.LayoutParams(-1, -1))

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
            alpha = 0f
        }

        val tp = LinearLayout.LayoutParams(-2, -2)
        tp.topMargin = 22
        content.addView(title, tp)

        val subtitle = TextView(this).apply {
            text = "NEON GAMING EXPERIENCE"
            textSize = 12f
            setTextColor(purple)
            gravity = Gravity.CENTER
            alpha = 0f
        }

        val sp = LinearLayout.LayoutParams(-2, -2)
        sp.topMargin = 12
        content.addView(subtitle, sp)

        val progress = ProgressBar(this).apply {
            isIndeterminate = true
            indeterminateDrawable.setTint(purple)
        }

        val pp = LinearLayout.LayoutParams(55, 55)
        pp.topMargin = 35
        content.addView(progress, pp)

        root.addView(content, FrameLayout.LayoutParams(-1, -1))
        setContentView(root)

        AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(logo, View.ALPHA, 0f, 1f),
                ObjectAnimator.ofPropertyValuesHolder(
                    logo,
                    PropertyValuesHolder.ofFloat(View.SCALE_X, 0.65f, 1f),
                    PropertyValuesHolder.ofFloat(View.SCALE_Y, 0.65f, 1f)
                )
            )
            duration = 1000
            interpolator = DecelerateInterpolator()
            start()
        }

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                title.animate().alpha(1f).setDuration(500).start()
                subtitle.animate().alpha(1f).setDuration(700).start()
            }
        }, 700)

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) showDashboard()
        }, 3000)
    }

    private fun showDashboard() {
        val root = FrameLayout(this)

        val bg = ImageView(this).apply {
            setImageResource(R.drawable.background_flame)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }
        root.addView(bg, FrameLayout.LayoutParams(-1, -1))

        val overlay = View(this).apply {
            setBackgroundColor(0xCC080510.toInt())
        }
        root.addView(overlay, FrameLayout.LayoutParams(-1, -1))

        val scrollView = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            setPadding(0, 15, 0, 15)
        }

        val main = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(20, 15, 20, 15)
        }

        val heading = TextView(this).apply {
            text = "AS GAME BOOSTER"
            textSize = 26f
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        main.addView(heading)

        val subtitle = TextView(this).apply {
            text = "NEON GAMING EXPERIENCE"
            textSize = 12f
            setTextColor(purple)
            gravity = Gravity.CENTER
        }

        val subParams = LinearLayout.LayoutParams(-1, -2)
        subParams.topMargin = 5
        subParams.bottomMargin = 15
        main.addView(subtitle, subParams)

        info = TextView(this).apply {
            textSize = 14f
            setTextColor(white)
            setPadding(14, 12, 14, 12)
            setBackground(
                roundedBackground(0xDD171020.toInt(), purple)
            )
        }

        val infoParams = LinearLayout.LayoutParams(-1, -2)
        infoParams.bottomMargin = 15
        main.addView(info, infoParams)

        refreshInfo()

        val buttonPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        addButton(buttonPanel, "REFRESH DEVICE INFO") {
            refreshInfo()
            toast("Device information updated")
        }

        addButton(buttonPanel, "GAME LAUNCHER") {
            launchFreeFire()
        }

        addButton(buttonPanel, "GAMING MODE") {
            openGamingSettings()
        }

        addButton(buttonPanel, "FPS MONITOR") {
            showFpsInfo()
        }

        addButton(buttonPanel, "BATTERY INFORMATION") {
            showBatteryInfo()
        }

        main.addView(
            buttonPanel,
            LinearLayout.LayoutParams(-1, -2)
        )

        val footer = TextView(this).apply {
            text = "POWER YOUR GAMING EXPERIENCE"
            textSize = 10f
            setTextColor(purple)
            gravity = Gravity.CENTER
            setPadding(5, 18, 5, 5)
        }

        main.addView(footer)

        scrollView.addView(
    main,
    LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
)

        root.addView(
            scrollView,
            FrameLayout.LayoutParams(-1, -1)
        )

        setContentView(root)
    }

    // CUSTOM TEXTVIEW BUTTON
    private fun addButton(
        parent: LinearLayout,
        label: String,
        action: () -> Unit
    ) {

        val button = TextView(this).apply {

            text = label

            textSize = 15f
            setTextColor(Color.WHITE)

            typeface = Typeface.create(
                "sans-serif-medium",
                Typeface.BOLD
            )

            gravity = Gravity.CENTER

            // Allow complete text wrapping
            setSingleLine(false)
            maxLines = Int.MAX_VALUE
            ellipsize = null

            // Prevent text clipping
            includeFontPadding = true
            setPadding(12, 16, 12, 16)

            // Custom purple button background
            background = roundedBackground(
                0xFF32104F.toInt(),
                purple
            )

            isClickable = true
            isFocusable = true

            elevation = 8f

            setOnClickListener {
                action()
            }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.topMargin = 8
        params.bottomMargin = 8

        parent.addView(button, params)
    }

    private fun refreshInfo() {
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
            Total RAM: $totalRam MB
            Available RAM: $freeRam MB
            Battery: ${if (level >= 0) "$level%" else "Unknown"}
        """.trimIndent()
    }

    private fun launchFreeFire() {
        val packages = listOf(
            "com.dts.freefireth",
            "com.dts.freefiremax"
        )

        for (packageName in packages) {
            val intent = packageManager.getLaunchIntentForPackage(
                packageName
            )

            if (intent != null) {
                startActivity(intent)
                return
            }
        }

        toast("Free Fire is not installed")
    }

    private fun openGamingSettings() {
        try {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        } catch (e: Exception) {
            toast("Settings could not be opened")
        }
    }

    private fun showFpsInfo() {
        AlertDialog.Builder(this)
            .setTitle("FPS MONITOR")
            .setMessage(
                "Live FPS monitoring is not available yet. " +
                "Android restricts normal apps from reading " +
                "another game's actual FPS."
            )
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showBatteryInfo() {
        val battery = registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val level = battery?.getIntExtra(
            BatteryManager.EXTRA_LEVEL, -1
        ) ?: -1

        val temperature = battery?.getIntExtra(
            BatteryManager.EXTRA_TEMPERATURE, -1
        ) ?: -1

        val voltage = battery?.getIntExtra(
            BatteryManager.EXTRA_VOLTAGE, -1
        ) ?: -1

        val message = """
            Battery: ${if (level >= 0) "$level%" else "Unknown"}
            Temperature: ${if (temperature >= 0) "${temperature / 10f} °C" else "Unknown"}
            Voltage: ${if (voltage > 0) "$voltage mV" else "Unknown"}
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("BATTERY INFORMATION")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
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
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
