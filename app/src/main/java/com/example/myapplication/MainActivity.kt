package com.example.reliabilitycalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.myapplication.R
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var wocInput: TextInputEditText
    private lateinit var tvocInput: TextInputEditText
    private lateinit var zperaInput: TextInputEditText
    private lateinit var zperpInput: TextInputEditText
    private lateinit var resultsText: TextView
    private lateinit var calculateButton: Button
    private lateinit var clearButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        // Initialize input fields
        wocInput = findViewById(R.id.wocInput)
        tvocInput = findViewById(R.id.tvocInput)
        zperaInput = findViewById(R.id.zperaInput)
        zperpInput = findViewById(R.id.zperpInput)

        // Initialize buttons and results
        resultsText = findViewById(R.id.resultsText)
        calculateButton = findViewById(R.id.calculateButton)
        clearButton = findViewById(R.id.clearButton)
    }

    private fun setupClickListeners() {
        calculateButton.setOnClickListener {
            calculateAndDisplayResults()
        }

        clearButton.setOnClickListener {
            clearAllInputs()
        }
    }

    private fun calculateAndDisplayResults() {
        try {
            val inputs = getInputValues()
            val results = ReliabilityCalculator.calculateReliability(inputs)
            displayResults(results)

        } catch (e: Exception) {
            resultsText.text = "Помилка: Перевірте правильність введених даних\n${e.message}"
        }
    }

    private fun getInputValues(): ReliabilityInputs {
        return ReliabilityInputs(
            wocValue = wocInput.text.toString().toDoubleOrNull() ?: 0.0,
            tvocValue = tvocInput.text.toString().toDoubleOrNull() ?: 0.0,
            zperaValue = zperaInput.text.toString().toDoubleOrNull() ?: 0.0,
            zperpValue = zperpInput.text.toString().toDoubleOrNull() ?: 0.0
        )
    }

    private fun displayResults(results: ReliabilityResults) {
        val output = buildString {
            append("Завдання 1\n\n")
            append("Коефіцієнт аварійного простою одноколової системи:\n")
            append("${results.kaoc} × 10⁻⁴\n\n")
            append("Коефіцієнт планового простою одноколової системи:\n")
            append("${results.kpoc} × 10⁻⁴\n\n")
            append("Частота відмов одночасно двох кіл двоколової системи:\n")
            append("${results.wdk} × 10⁻⁴ рік⁻¹\n\n")
            append("Частота відмов двоколової системи з урахуванням секційного вимикача:\n")
            append("${results.wdc} рік⁻¹\n\n")

            append("Завдання 2\n\n")
            append("Математичне сподівання аварійного недовідпущення електроенергії:\n")
            append("${results.mWneda} кВт·год\n\n")
            append("Математичне сподівання планового недовідпущення електроенергії:\n")
            append("${results.mWnedp} кВт·год\n\n")
            append("Математичне сподівання збитків від переривання електропостачання:\n")
            append("${results.mZper} грн")
        }

        resultsText.text = output
    }

    private fun clearAllInputs() {
        val inputs = listOf(
            wocInput, tvocInput, zperaInput, zperpInput
        )

        inputs.forEach { it.text?.clear() }
        resultsText.text = "Результати будуть показані тут..."
    }
}