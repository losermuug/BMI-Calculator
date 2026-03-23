package com.example.bmicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val bmi = intent.getDoubleExtra("BMI", 0.0)
        val tvBmiValue: TextView = findViewById(R.id.tvBmiValue)
        val tvCategory: TextView = findViewById(R.id.tvCategory)
        val tvDescription: TextView = findViewById(R.id.tvDescription)
        val btnReCalculate: Button = findViewById(R.id.btnReCalculate)

        val bmiFormatted = String.format("%.1f", bmi)
        tvBmiValue.text = bmiFormatted

        when {
            bmi < 18.5 -> {
                tvCategory.text = "Underweight"
                tvCategory.setTextColor(getColor(R.color.bmi_underweight))
                tvDescription.text = "You are underweight. Consider eating more nutritious food."
            }
            bmi < 25.0 -> {
                tvCategory.text = "Normal"
                tvCategory.setTextColor(getColor(R.color.bmi_normal))
                tvDescription.text = "You Have a Normal Body Weight, Good Job."
            }
            bmi < 30.0 -> {
                tvCategory.text = "Overweight"
                tvCategory.setTextColor(getColor(R.color.bmi_overweight))
                tvDescription.text = "You are overweight. Consider more exercise and a balanced diet."
            }
            else -> {
                tvCategory.text = "Obese"
                tvCategory.setTextColor(getColor(R.color.bmi_obese))
                tvDescription.text = "You are in the obese range. Please consult a healthcare professional."
            }
        }

        btnReCalculate.setOnClickListener {
            finish()
        }
    }
}
