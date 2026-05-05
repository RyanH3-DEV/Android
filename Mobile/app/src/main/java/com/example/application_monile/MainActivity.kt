package com.example.application_monile

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

// J'utilise ComponentActivity car c'est ce qui était configuré par défaut dans mon projet
class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "TP02"
    }

    private lateinit var textHomeMessage: TextView
    private lateinit var textCounter: TextView
    private lateinit var buttonStart: Button
    private lateinit var buttonReset: Button

    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // C'est cette ligne qui fait le pont entre Kotlin et mon fichier XML
        setContentView(R.layout.activity_main)

        // Je relie les éléments graphiques aux variables Kotlin
        textHomeMessage = findViewById(R.id.textHomeMessage)
        textCounter = findViewById(R.id.textCounter)
        buttonStart = findViewById(R.id.buttonStart)
        buttonReset = findViewById(R.id.buttonReset)

        updateCounterDisplay()

        buttonStart.setOnClickListener {
            onStartButtonClicked()
        }

        buttonReset.setOnClickListener {
            onResetButtonClicked()
        }

        Log.d(TAG, "MainActivity créée")
    }

    private fun onStartButtonClicked() {
        clickCount++
        textHomeMessage.text = getString(R.string.home_success_message)
        updateCounterDisplay()

        Toast.makeText(
            this,
            getString(R.string.toast_button_clicked),
            Toast.LENGTH_SHORT
        ).show()

        Log.d(TAG, "Bouton Commencer cliqué - Compteur : $clickCount")
    }

    private fun onResetButtonClicked() {
        clickCount = 0
        textHomeMessage.text = getString(R.string.home_initial_message)
        updateCounterDisplay()

        Toast.makeText(
            this,
            getString(R.string.toast_button_reset),
            Toast.LENGTH_SHORT
        ).show()

        Log.d(TAG, "Bouton Réinitialiser cliqué - Compteur remis à zéro")
    }

    private fun updateCounterDisplay() {
        // J'utilise le formatage de la chaîne strings.xml pour injecter le nombre de clics
        textCounter.text = getString(R.string.text_counter, clickCount)
    }
}