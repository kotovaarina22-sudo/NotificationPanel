package com.example.notificationpanel

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.view.View
import android.content.res.ColorStateList

class MainActivity : AppCompatActivity() {

    private var isIndicatorVisible = true
    private var isCenterButtonActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим элементы
        val redButton: Button = findViewById(R.id.redButton)
        val blueButton: Button = findViewById(R.id.blueButton)
        val yellowButton: Button = findViewById(R.id.yellowButton)
        val greenButton: Button = findViewById(R.id.greenButton)

        val statusIndicator: View = findViewById(R.id.statusIndicator)
        val statusText: TextView = findViewById(R.id.statusText)
        val messageText: TextView = findViewById(R.id.messageText)

        // Обработка красной кнопки
        redButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_red_dark))
            messageText.text = "Активирован красный режим"
            messageText.setTextColor(getColor(android.R.color.holo_red_dark))
            Toast.makeText(this, "Красный активирован", Toast.LENGTH_SHORT).show()
        }

        // Обработка синей кнопки
        blueButton.setOnClickListener {
            statusIndicator.setBackgroundColor(getColor(android.R.color.holo_blue_dark))
            messageText.text = "Активирован синий режим"
            messageText.setTextColor(getColor(android.R.color.holo_blue_dark))
            Toast.makeText(this, "Синий активирован", Toast.LENGTH_SHORT).show()
        }

        // Обработка желтой кнопки
        yellowButton.setOnClickListener {
            if (isCenterButtonActive) {
                yellowButton.text = "Неактивно"
                yellowButton.backgroundTintList = ColorStateList.valueOf(getColor(android.R.color.darker_gray))
                messageText.text = "Центральная кнопка деактивирована"
            } else {
                yellowButton.text = "Центр"
                yellowButton.backgroundTintList = ColorStateList.valueOf(getColor(android.R.color.holo_orange_dark))
                messageText.text = "Центральная кнопка активирована"
            }
            isCenterButtonActive = !isCenterButtonActive
        }

        // Обработка зеленой кнопки
        greenButton.setOnClickListener {
            if (isIndicatorVisible) {
                statusIndicator.visibility = View.INVISIBLE
                statusText.text = "Статус: Скрыт"
                messageText.text = "Индикатор скрыт"
            } else {
                statusIndicator.visibility = View.VISIBLE
                statusText.text = "Статус: Виден"
                messageText.text = "Индикатор показан"
            }
            isIndicatorVisible = !isIndicatorVisible
        }
    }
}