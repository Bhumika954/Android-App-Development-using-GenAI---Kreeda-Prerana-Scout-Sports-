package com.example.kreedapraranascout

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class TrialLoggerActivity : AppCompatActivity() {

    private lateinit var spinnerAthlete: Spinner
    private lateinit var spinnerTest: Spinner
    private lateinit var etScore: EditText
    private lateinit var btnSaveTrial: Button

    private val firestore =
        FirebaseFirestore.getInstance()

    private val athleteList =
        mutableListOf<String>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_trial_logger
        )

        spinnerAthlete =
            findViewById(R.id.spinnerAthlete)

        spinnerTest =
            findViewById(R.id.spinnerTest)

        etScore =
            findViewById(R.id.etScore)

        btnSaveTrial =
            findViewById(R.id.btnSaveTrial)

        loadAthletes()
        setupTestSpinner()

        btnSaveTrial.setOnClickListener {

            saveTrial()
        }
    }

    private fun loadAthletes() {

        firestore
            .collection("athletes")
            .get()

            .addOnSuccessListener { result ->

                athleteList.clear()

                for (document in result) {

                    val athleteName =
                        document.getString("name")

                    if (athleteName != null) {

                        athleteList.add(
                            athleteName
                        )
                    }
                }

                val adapter =
                    ArrayAdapter(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        athleteList
                    )

                spinnerAthlete.adapter =
                    adapter
            }
    }

    private fun setupTestSpinner() {

        val tests = arrayOf(

            "Sprint",
            "Long Jump",
            "100m Run",
            "Kabaddi Endurance",
            "Stamina"
        )

        val adapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                tests
            )

        spinnerTest.adapter =
            adapter
    }

    private fun saveTrial() {

        val athleteName =
            spinnerAthlete.selectedItem
                .toString()

        val selectedTest =
            spinnerTest.selectedItem
                .toString()

        val scoreText =
            etScore.text.toString()

        if (scoreText.isEmpty()) {

            Toast.makeText(
                this,
                "Enter score",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val score =
            scoreText.toDouble()

        var firestoreField = ""

        when (selectedTest) {

            "Sprint" ->
                firestoreField =
                    "sprintTime"

            "Long Jump" ->
                firestoreField =
                    "jumpDistance"

            "100m Run" ->
                firestoreField =
                    "run100m"

            "Kabaddi Endurance" ->
                firestoreField =
                    "endurance"

            "Stamina" ->
                firestoreField =
                    "staminaScore"
        }

        firestore
            .collection("athletes")
            .whereEqualTo(
                "name",
                athleteName
            )
            .get()

            .addOnSuccessListener { result ->

                for (document in result) {

                    firestore
                        .collection("athletes")
                        .document(document.id)
                        .update(
                            firestoreField,
                            score
                        )
                }

                Toast.makeText(
                    this,
                    "$selectedTest Saved for $athleteName",
                    Toast.LENGTH_SHORT
                ).show()

                etScore.text.clear()
            }
    }
}