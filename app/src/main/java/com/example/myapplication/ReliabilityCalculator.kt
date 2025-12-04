package com.example.reliabilitycalculator
import kotlin.math.pow
object ReliabilityCalculator {

    fun calculateReliability(inputs: ReliabilityInputs): ReliabilityResults {
        // Коефіцієнт аварійного простою одноколової системи
        val kaoc = ((inputs.wocValue * inputs.tvocValue) / 8760) * 10000

        // Коефіцієнт планового простою одноколової системи
        val kpmax = 43.0 / 8760
        val kpoc = (1.2 * kpmax) * 10000

        // Частота відмов одночасно двох кіл двоколової системи
        val wdk = 2 * inputs.wocValue * (kaoc + kpoc)

        // Частота відмов двоколової системи з урахуванням секційного вимикача
        val wdc = wdk / 10000 + 0.02

        // Constants for task 2
        val w = 0.01 // частота відмов
        val tv = 45 * 0.001
        val pm = 5.12 * 1000
        val tm = 6451.0

        // Математичне сподівання аварійного недовідпущення електроенергії
        val mWneda = w * tv * pm * tm

        // Математичне сподівання планового недовідпущення електроенергії
        val kp = 40 * 0.001
        val mWnedp = kp * pm * tm

        // Математичне сподівання збитків від переривання електропостачання
        val mZper = inputs.zperaValue * mWneda + inputs.zperpValue * mWnedp

        return ReliabilityResults(
            kaoc = kaoc.format(2),
            kpoc = kpoc.format(2),
            wdk = wdk.format(2),
            wdc = wdc.format(4),
            mWneda = mWneda.format(2),
            mWnedp = mWnedp.format(2),
            mZper = mZper.format(2)
        )
    }

    private fun Double.format(digits: Int): String = "%.${digits}f".format(this)
}
data class ReliabilityInputs(
    val wocValue: Double,
    val tvocValue: Double,
    val zperaValue: Double,
    val zperpValue: Double
)

data class ReliabilityResults(
    val kaoc: String,
    val kpoc: String,
    val wdk: String,
    val wdc: String,
    val mWneda: String,
    val mWnedp: String,
    val mZper: String
)