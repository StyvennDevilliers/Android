package com.example.test

import android.icu.text.DecimalFormat
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.test.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private var taux = 1.12
    private lateinit var dataForBindingViewModel: DataForBindingViewModel
    private lateinit var binding : ActivityMainBinding
    private var haut: Double? = 0.0
    private var bas: Double? = 0.0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        dataForBindingViewModel = ViewModelProvider(this).get(DataForBindingViewModel::class.java)
        binding.infoIhm = dataForBindingViewModel
        binding.lifecycleOwner = this@MainActivity

        binding.buttonBas.setOnClickListener {
            Log.d("deb","Button bas pressed")
            haut = binding.editTextHaut.toString().replace(",",".").toDoubleOrNull()
            Log.d("deb",haut.toString())

            if (haut == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            dataForBindingViewModel.updateDataForBinding(DataForBinding(resultatHaut = haut, resultatBas = haut!! *taux))
            //binding.textViewBas.setText(df.format(euro!!*taux))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }

        binding.buttonHaut.setOnClickListener {
            Log.d("deb","Button haut pressed")
            bas = binding.editTextBas.toString().replace(",",".").toDoubleOrNull()
            Log.d("deb",bas.toString())
            if (bas == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            dataForBindingViewModel.updateDataForBinding(DataForBinding(resultatHaut = bas!!/taux,resultatBas = bas))
            //binding.textViewHaut.setText(df.format(dollar!!/taux))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }
    }
}