package com.aptec.tool

import android.app.Activity
import android.os.Bundle
import android.os.Build
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {
    private val bg = Color.rgb(7, 13, 25)
    private val panel = Color.rgb(17, 29, 49)
    private val blue = Color.rgb(40, 145, 255)
    private val white = Color.rgb(238, 244, 255)
    private val muted = Color.rgb(157, 177, 205)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 34, 22, 28)
        }
        scroll.addView(page)

        page.addView(text("APTEC TOOL", 30f, blue, true))
        page.addView(text("APTECFIRMWARE.COM", 12f, muted, true))
        page.addView(text("Samsung service workspace", 14f, white, false).apply {
            setPadding(0, 10, 0, 24)
        })

        card(page, "DEVICE INFORMATION", "Manufacturer: ${Build.MANUFACTURER}\nModel: ${Build.MODEL}\nAndroid: ${Build.VERSION.RELEASE}\nSDK: ${Build.VERSION.SDK_INT}")
        card(page, "KG / KNOX STATUS", "Status: Not verified\nConnect an authorized diagnostic service to retrieve official device-management status.")
        card(page, "FIRMWARE INFORMATION", "Build: ${Build.DISPLAY}\nSecurity patch: ${Build.VERSION.SECURITY_PATCH}\nBinary / firmware checks can be added using a trusted data source.")
        card(page, "AUTHORIZED SERVICES", "This app is an independent APTEC interface. Connect only services and APIs you own or are authorized to use.")

        setContentView(scroll)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    private fun card(parent: LinearLayout, heading: String, body: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 16, 18, 18)
            setBackgroundColor(panel)
        }
        box.addView(text(heading, 14f, blue, true))
        box.addView(text(body, 14f, white, false).apply { setPadding(0, 10, 0, 0) })
        val params = LinearLayout.LayoutParams(-1, -2).apply {
            bottomMargin = 14
        }
        parent.addView(box, params)
    }
}
