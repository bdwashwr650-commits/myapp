package com.devabdo.myapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(48, 120, 48, 48)

        val title = TextView(this)
        title.text = "أهلاً من تطبيقي"
        title.textSize = 24f
        root.addView(title)

        val button = Button(this)
        button.text = "دوسني"
        button.setOnClickListener {
            title.text = "اتداس"
        }
        root.addView(button)

        setContentView(root)
    }
}
