package com.haco.vize_sinavi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class oyun : AppCompatActivity() {
    private lateinit var textViewScore: TextView
    private lateinit var textViewScrambledWord: TextView
    private lateinit var editTextGuess: EditText
    private lateinit var buttonGuess: Button

    private var currentWord = ""
    private var score = 0
    private val teams = listOf(
        "GALATASARAY",
        "FENERBAHCE",
        "BESIKTAS",
        "TRABZONSPOR",
        "BASAKSEHIR",
        "ANTALYASPOR",
        "KONYASPOR",
        "ALANYASPOR",
        "KAYSERISPOR",
        "SIVASSPOR"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.oyun)

        textViewScore = findViewById(R.id.textViewScore)
        textViewScrambledWord = findViewById(R.id.textViewScrambledWord)
        editTextGuess = findViewById(R.id.editTextGuess)
        buttonGuess = findViewById(R.id.buttonGuess)


        selectNewWord()

        buttonGuess.setOnClickListener {
            checkGuess()
        }
    }

    private fun selectNewWord() {

        currentWord = teams.random()

        val scrambledWord = currentWord.toList().shuffled().joinToString("")
        textViewScrambledWord.text = scrambledWord
        editTextGuess.text.clear()
    }

    private fun checkGuess() {
        val guess = editTextGuess.text.toString().uppercase()

        if (guess.isEmpty()) {
            Toast.makeText(this, "Lütfen bir tahmin girin", Toast.LENGTH_SHORT).show()
            return
        }

        if (guess == currentWord) {
            score += 10
            textViewScore.text = "Puan: $score"
            Toast.makeText(this, "Doğru tahmin! +10 puan", Toast.LENGTH_SHORT).show()
            selectNewWord()
        } else {
            Toast.makeText(this, "Yanlış cevap!", Toast.LENGTH_SHORT).show()
        }
    }
}