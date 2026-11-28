package mx.trekko.app.common

import java.text.NumberFormat
import java.util.Locale

object Formatters {
    private val currencyFormat: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-MX"))

    fun money(value: Double): String = currencyFormat.format(value)

    fun duration(minutes: Int): String {
        val hours = minutes / 60
        val remaining = minutes % 60
        return when {
            hours > 0 && remaining > 0 -> "$hours h $remaining min"
            hours > 0 -> "$hours h"
            else -> "$remaining min"
        }
    }
}
