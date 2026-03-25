package com.example.myapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    val display = mutableListOf<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textView)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    fun onButtonClick(view: View) {
        val button = view as Button
        val value = button.text.toString()
        if (value == "AC") {
            display.clear()
            textView.text = "0"
            return
        }
        textView = findViewById(R.id.textView)
        if (value == "=") {
            if (display.isNotEmpty()) {
                try {
                    val expression = display.joinToString("")
                    textView.text = calculate(expression).toString()
                    display.clear()
                    return
                } catch (e: ArithmeticException) {
                    textView.text = "Error"
                    display.clear()
                    Toast.makeText(this, e.message, Toast.LENGTH_SHORT).show()
                    return
                }
            }
        }
        display.add(value)
        val result = display.joinToString("")
        textView.text = result


        Log.d("MyApp", display.toString())
    }
    fun calculate(display: String): Long {
        val tokens = display.split("+", "-", "x", "÷", "%")

        // If only one number
        if (tokens.isEmpty()) return 0

        var result = tokens[0].toInt()

        var i = 1
        var index = tokens[0].length

        while (i < tokens.size) {
            val operator = display[index]
            val nextNumber = tokens[i].toInt()

            when (operator) {
                '+' -> result += nextNumber
                '-' -> result -= nextNumber
                'x' -> result *= nextNumber
                '÷' -> {
                    if (nextNumber == 0) {
                        throw ArithmeticException("Cannot divide by zero")
                    }
                    result /= nextNumber
                }

                '%' -> {
                    if (nextNumber == 0) {
                        throw ArithmeticException("Cannot modulo by zero")
                    }
                    result %= nextNumber
                }
            }

            index += tokens[i].length + 1
            i++
        }

        return result.toLong()
    }

}
