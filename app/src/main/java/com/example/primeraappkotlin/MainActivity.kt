package com.example.primeraappkotlin

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val messageText = findViewById<TextView>(R.id.messageText)
        val counterText = findViewById<TextView>(R.id.counterText)
        val mainButton = findViewById<Button>(R.id.mainButton)

        mainButton.setOnClickListener {
            counter++
            messageText.text = getString(R.string.running_message)
            counterText.text = getString(R.string.counter_message, counter)
            Toast.makeText(this, R.string.toast_message, Toast.LENGTH_SHORT).show()
        }
    }
}
