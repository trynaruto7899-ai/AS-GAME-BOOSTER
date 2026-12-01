package com.`as`.gamebooster

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.*

class MainActivity : Activity() {

    private val purple = Color.rgb(170, 75, 255)
    private val backgroundColor = Color.rgb(10, 8, 18)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor
        showSplash()
    }

    private fun showSplash() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(backgroundColor)
        }

        val logo = ASLogoView(this)
        layout.addView(logo, LinearLayout.LayoutParams(230, 230))

        val title = TextView(this).apply {
            text = "AS GAME BOOSTER"
            textSize = 25f
            setTextColor(white)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
            alpha = 0f
        }

        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "LEVEL UP YOUR GAMING"
            textSize = 12f
            setTextColor(purple)
            gravity = Gravity.CENTER
            letterSpacing = 0.2f
            alpha = 0f
        }

        layout.addView(subtitle)
        setContentView(layout)

        logo.scaleX = 0.3f
        logo.scaleY = 0.3f
        logo.alpha = 0f

        logo.animate()
            .scaleX(1f)
            .scaleY(1f)
            .alpha(1f)
            .setDuration(1000)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .withEndAction {
                title.animate().alpha(1f).setDuration(600).start()
                subtitle.animate().alpha(1f).setDuration(800).start()
            }
            .start()

        logo.animate()
            .rotationY(360f)
            .setDuration(1400)
            .start()

        logo.postDelayed({
            showDashboard()
        }, 2800)
    }

    private fun showDashboard() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(backgroundColor)
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 25, 20, 30)
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val logo = ASLogoView(this)
        layout.addView(logo, LinearLayout.LayoutParams(130, 130))

        addText(layout, "AS GAME BOOSTER", 25, white, true)
        addText(layout, "NEON GAMING CONTROL PANEL", 12, purple, true)

        addText(layout, "DEVICE INFORMATION", 18, purple, true)

        val info = getDeviceInfo()
        addText(layout, info, 15, white, false)

        addButton(layout, "REFRESH DEVICE INFO") {
            showDashboard()
        }

        addText(layout, "GAMING FEATURES", 18, purple, true)

        addButton(layout, "🎮  GAME LAUNCHER") {
            Toast.makeText(
                this,
                "Game Launcher feature coming soon!",
                Toast.LENGTH_SHORT
            ).show()
        }

        addButton(layout, "⚡  GAMING MODE") {
            Toast.makeText(
                this,
                "Gaming Mode settings coming soon!",
                Toast.LENGTH_SHORT
            ).show()
        }

        addButton(layout, "📊  FPS MONITOR") {
            Toast.makeText(
                this,
                "Universal per-game FPS monitoring is not available on every Android device.",
                Toast.LENGTH_LONG
            ).show()
        }

        addButton(layout, "🔋  BATTERY INFORMATION") {
            val manager = getSystemService(Context.BATTERY_SERVICE) as BatteryManager
            val level = manager.getIntProperty(
                BatteryManager.BATTERY_PROPERTY_CAPACITY
            )
            Toast.makeText(
                this,
                "Battery Level: $level%",
                Toast.LENGTH_LONG
            ).show()
        }

        addText(layout, "AS GAMING EXPERIENCE", 13, purple, true)

        scroll.addView(layout)
        setContentView(scroll)
    }

    private fun getDeviceInfo(): String {
        val manager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val totalRam = memory.totalMem / (1024 * 1024)
        val availableRam = memory.availMem / (1024 * 1024)

        val batteryManager =
            getSystemService(Context.BATTERY_SERVICE) as BatteryManager

        val battery = batteryManager.getIntProperty(
            BatteryManager.BATTERY_PROPERTY_CAPACITY
        )

        return """
            📱 Device: ${Build.MODEL}
            
            🤖 Android: ${Build.VERSION.RELEASE}
            
            🧠 Total RAM: ${totalRam} MB
            
            💾 Available RAM: ${availableRam} MB
            
            🔋 Battery: ${battery}%
        """.trimIndent()
    }

    private fun addText(
        layout: LinearLayout,
        value: String,
        size: Int,
        color: Int,
        bold: Boolean
    ) {
        val text = TextView(this).apply {
            this.text = value
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(8, 12, 8, 12)

            if (bold) {
                setTypeface(null, android.graphics.Typeface.BOLD)
            }
        }

        layout.addView(
            text,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
    }

    private fun addButton(
        layout: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 14f
            setTextColor(white)
            background = GradientDrawable().apply {
                setColor(Color.rgb(35, 17, 55))
                cornerRadius = 22f
                setStroke(2, purple)
            }
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            62
        )
        params.setMargins(0, 9, 0, 9)
        layout.addView(button, params)
    }

    class ASLogoView(context: Context) : View(context) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            val cx = width / 2f
            val cy = height / 2f
            val size = minOf(width, height) * 0.85f

            val rect = RectF(
                cx - size / 2,
                cy - size / 2,
                cx + size / 2,
                cy + size / 2
            )

            paint.shader = LinearGradient(
                rect.left,
                rect.top,
                rect.right,
                rect.bottom,
                intArrayOf(
                    Color.rgb(45, 15, 75),
                    Color.rgb(125, 35, 210),
                    Color.rgb(30, 10, 55)
                ),
                null,
                Shader.TileMode.CLAMP
            )

            canvas.drawRoundRect(rect, 35f, 35f, paint)
            paint.shader = null

            paint.style = Paint.Style.STROKE
            paint.strokeWidth = 5f
            paint.color = Color.rgb(205, 145, 255)
            canvas.drawRoundRect(rect, 35f, 35f, paint)

            paint.style = Paint.Style.FILL
            paint.textAlign = Paint.Align.CENTER
            paint.typeface = Typeface.create(
                "sans-serif-black",
                Typeface.BOLD
            )
            paint.textSize = size * 0.43f

            paint.color = Color.rgb(45, 10, 75)
            canvas.drawText("AS", cx + 4f, cy + size * 0.16f + 5f, paint)

            paint.color = Color.WHITE
            paint.setShadowLayer(12f, 0f, 0f, Color.MAGENTA)
            canvas.drawText("AS", cx, cy + size * 0.16f, paint)
            paint.clearShadowLayer()
        }
    }
}
