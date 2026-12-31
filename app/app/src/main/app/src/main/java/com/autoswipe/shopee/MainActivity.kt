package com.autoswipe.shopee

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 60, 40, 40)

        val title = TextView(this)
        title.text = "SHOPEE AUTO SWIPE"
        title.textSize = 25f

        val info = TextView(this)
        info.text = "Tự động chuyển video khi phát hiện video lặp lại."
        info.textSize = 16f

        val button = Button(this)
        button.text = "BẬT QUYỀN TRỢ NĂNG"

        button.setOnClickListener {
            startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            )
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(button)

        setContentView(layout)
    }
}
