package com.work.timer

import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout
import com.work.timer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var button: Button
    private lateinit var textView: TextView
    private lateinit var editText: EditText
    private lateinit var textInputLayout: TextInputLayout
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_main)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.run {
            textView2.text = "Timer"
            button2.setOnClickListener {
                it.backgroundTintList = getColorStateList(R.color.design_default_color_error)
                textView2.setTextColor(Color.WHITE)
            }

        }

        button = findViewById(R.id.button)
        textView = findViewById(R.id.textView)
        textInputLayout = findViewById(R.id.textInputLayout)
        editText = findViewById(R.id.editText)


        button.setOnClickListener {
            val inputText = editText.text.toString().toLongOrNull()
            if (inputText == null || inputText == 0L){
                textView.text = "Input number more 0"
                return@setOnClickListener
            }
            startCountDownTimer(time = inputText)


        }
    }
    private fun startCountDownTimer(time: Long){
        object : CountDownTimer(time * 1000, 1){
            override fun onTick(time: Long) {
                button.isEnabled = false
                editText.isEnabled = false
                val secondsLeft = time / 1000
                textView.text = "$secondsLeft seconds left"
            }
            override fun onFinish() {
                button.isEnabled = true
                editText.isEnabled = true
                textView.text = "Time is out"
            }
        }.start()
    }
}

