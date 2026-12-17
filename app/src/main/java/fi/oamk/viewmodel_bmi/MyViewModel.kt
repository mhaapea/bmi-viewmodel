package fi.oamk.viewmodel_bmi

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import java.text.DecimalFormat

class MyViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    val height: Float get() = heightInput.toFloatOrNull() ?: 0.0f
    val weight: Int get()  = weightInput.toIntOrNull() ?: 0
    val bmi: Float get() = if (weight > 0 && height > 0) weight / (height * height) else 0f
    val formatter = DecimalFormat("0.00")
    val bmiFormatted: String get()  = formatter.format(bmi)
}

