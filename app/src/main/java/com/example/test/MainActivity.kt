package com.example.test

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.test.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val tauxEuroDollar = 1.10
    private val tauxEuroYen = 175.0
    private val tauxDollarYen = tauxEuroYen/tauxEuroDollar
    private var taux = 1.1
    private lateinit var dataForBindingViewModel: DataForBindingViewModel
    private lateinit var binding : ActivityMainBinding
    private var haut: Double? = 0.0
    private var bas: Double? = 0.0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        dataForBindingViewModel = ViewModelProvider(this).get(DataForBindingViewModel::class.java)
        binding.infoIhm = dataForBindingViewModel
        binding.lifecycleOwner = this@MainActivity

        binding.radioGroup.setOnCheckedChangeListener { _, checkedId ->
            updateCurrencyPair(checkedId)
        }
        binding.radioGroup.check(R.id.radioButton)

        binding.buttonBas.setOnClickListener {
            Log.d("deb","Button bas pressed")
            haut = binding.editTextHaut.text.toString().replace(",", ".").toDoubleOrNull()
            Log.d("deb",haut.toString())

            if (haut == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            dataForBindingViewModel.updateDataForBinding(DataForBinding(resultatHaut = haut, resultatBas = haut!! *taux))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }

        binding.buttonHaut.setOnClickListener {
            Log.d("deb","Button haut pressed")
            bas = binding.editTextBas.text.toString().replace(",", ".").toDoubleOrNull()
            Log.d("deb",bas.toString())
            if (bas == null) {
                Toast.makeText(this,"NOk",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            dataForBindingViewModel.updateDataForBinding(DataForBinding(resultatHaut = bas!!/taux,resultatBas = bas))
            Toast.makeText(this, "Ok", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateCurrencyPair(checkedId: Int) {
        val pair = when (checkedId) {
            R.id.radioButton -> Triple(R.string.Euro, R.string.Dollar, tauxEuroDollar)
            R.id.radioButton2 -> Triple(R.string.Euro, R.string.Yen, tauxEuroYen)
            R.id.radioButton3 -> Triple(R.string.Dollar, R.string.Yen, tauxDollarYen)
            else -> return
        }

        binding.textViewHaut.setText(pair.first)
        binding.textViewBas.setText(pair.second)
        taux = pair.third
    }
}