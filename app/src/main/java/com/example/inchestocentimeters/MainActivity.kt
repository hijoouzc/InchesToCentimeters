package com.example.inchestocentimeters

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var radioGroup: RadioGroup

    private lateinit var radioButton: RadioButton
    private val inchValueToMm = 25.4

    private val inchValueToCm = 2.54

    private val inchValueToM = 0.254
    private lateinit var enterInches: EditText
    private lateinit var convertButton: FloatingActionButton
    private lateinit var textViewResult: TextView
    private lateinit var textViewUnit: TextView

    private lateinit var view: View

    private var colors = arrayOf(
        Color.RED, Color.BLUE, Color.YELLOW, Color.CYAN, Color.GRAY, Color.WHITE, Color.MAGENTA
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        enterInches = findViewById(R.id.editTextInches)
        convertButton = findViewById(R.id.button_convert)
        textViewResult = findViewById(R.id.textViewResult)
        view = findViewById(R.id.view)
        radioGroup = findViewById(R.id.radioGroup)
        textViewUnit = findViewById(R.id.textViewUnit)

        radioGroup.setOnCheckedChangeListener { radioGroup, id ->
            radioButton = findViewById(id)

            convertButton.setOnClickListener {
                if (!enterInches.text.toString().isEmpty()) {

                    when (radioButton.id) {

                        R.id.mm_button -> {
                            val result = enterInches.text.toString().toDouble() * inchValueToMm
                            textViewResult.text = result.toString()
                            textViewUnit.text = getString(R.string.radio_button_mm)

                        }

                        R.id.cm_button -> {
                            val result = enterInches.text.toString().toDouble() * inchValueToCm
                            textViewResult.text = result.toString()
                            textViewUnit.text = getString(R.string.radio_button_cm)

                        }

                        R.id.m_button -> {
                            val result = enterInches.text.toString().toDouble() * inchValueToM
                            textViewResult.text = result.toString()
                            textViewUnit.text = getString(R.string.radio_button_m)

                        }
                    }

                } else {
                    textViewResult.text = getString(R.string.text_view_text_message)
                }

                view.setBackgroundColor(colors[Random.nextInt(colors.size)])

            }
        }

    }
}