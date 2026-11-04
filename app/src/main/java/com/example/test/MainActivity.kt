package com.example.test

import android.icu.text.DecimalFormat
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var taux = 1.12
    private lateinit var butHaut: ImageButton
    private lateinit var butBas: ImageButton
    private lateinit var textHaut : EditText
    private lateinit var textBas : EditText
    private var euro: Double? = 0.0
    private var dollar: Double? = 0.0
    private val df = DecimalFormat("#.##")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        butBas = findViewById(R.id.buttonBas)
        butHaut = findViewById(R.id.buttonHaut)
        textHaut = findViewById(R.id.editTextHaut)
        textBas = findViewById(R.id.editTextBas)


        butBas.setOnClickListener {
            Log.d("deb","Button bas pressed")
            euro = textHaut.text.toString().replace(",",".").toDoubleOrNull()
            Log.d("deb",euro.toString())

            if (euro == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            textBas.setText(df.format(euro!!*taux))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }
        butHaut.setOnClickListener {
            Log.d("deb","Button haut pressed")
            dollar = textBas.text.toString().replace(",",".").toDoubleOrNull()
            Log.d("deb",dollar.toString())
            if (dollar == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            textHaut.setText(df.format(dollar!!/taux))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }
    }
}