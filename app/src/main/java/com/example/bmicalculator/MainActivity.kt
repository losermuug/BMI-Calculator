package com.example.bmicalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private var isMaleSelected = false
    private var height = 150
    private var weight = 60
    private var age = 26

    private lateinit var cardMale: CardView
    private lateinit var cardFemale: CardView
    private lateinit var tvHeight: TextView
    private lateinit var tvWeight: TextView
    private lateinit var tvAge: TextView
    private lateinit var seekBarHeight: SeekBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cardMale = findViewById(R.id.cardMale)
        cardFemale = findViewById(R.id.cardFemale)
        tvHeight = findViewById(R.id.tvHeight)
        tvWeight = findViewById(R.id.tvWeight)
        tvAge = findViewById(R.id.tvAge)
        seekBarHeight = findViewById(R.id.seekBarHeight)

        val btnWeightMinus: Button = findViewById(R.id.btnWeightMinus)
        val btnWeightPlus: Button = findViewById(R.id.btnWeightPlus)
        val btnAgeMinus: Button = findViewById(R.id.btnAgeMinus)
        val btnAgePlus: Button = findViewById(R.id.btnAgePlus)
        val btnCalculate: Button = findViewById(R.id.btnCalculate)


        updateGenderUI()

        cardMale.setOnClickListener {
            isMaleSelected = true
            updateGenderUI()
        }

        cardFemale.setOnClickListener {
            isMaleSelected = false
            updateGenderUI()
        }

        seekBarHeight.progress = height - 100
        seekBarHeight.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                height = progress + 100
                tvHeight.text = height.toString()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnWeightMinus.setOnClickListener {
            if (weight > 1) { weight--; tvWeight.text = weight.toString() }
        }
        btnWeightPlus.setOnClickListener {
            if (weight < 300) { weight++; tvWeight.text = weight.toString() }
        }
        btnAgeMinus.setOnClickListener {
            if (age > 1) { age--; tvAge.text = age.toString() }
        }
        btnAgePlus.setOnClickListener {
            if (age < 120) { age++; tvAge.text = age.toString() }
        }

        btnCalculate.setOnClickListener {
            val bmi = weight / ((height / 100.0) * (height / 100.0))
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("BMI", bmi)
            startActivity(intent)
        }
    }

    private fun updateGenderUI() {
        val selectedColor = getColor(R.color.card_selected)
        val unselectedColor = getColor(R.color.card_unselected)

        cardMale.setCardBackgroundColor(if (isMaleSelected) selectedColor else unselectedColor)
        cardFemale.setCardBackgroundColor(if (isMaleSelected) unselectedColor else selectedColor)
    }
}
