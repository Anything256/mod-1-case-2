package com.task.case_2

import android.os.Bundle
import android.text.util.Linkify
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val linkText = findViewById<TextView>(R.id.linkText)

        // Make links clickable using Linkify
        Linkify.addLinks(linkText, Linkify.WEB_URLS)
    }
}