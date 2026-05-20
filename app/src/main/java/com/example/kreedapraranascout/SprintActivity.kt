package com.example.kreedapraranascout

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class SprintActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStart: Button
    private lateinit var btnPause: Button
    private lateinit var btnReset: Button
    private lateinit var btnSaveSprint: Button
    private lateinit var spinnerAthlete: Spinner

    private val db =
        FirebaseFirestore.getInstance()

    private val athleteList =
        mutableListOf<String>()

    private var milliseconds = 0L
    private var running = false

    private val handler =
        Handler(Looper.getMainLooper())

    private val runnable =
        object : Runnable {

            override fun run() {

                if (running) {

                    milliseconds += 10

                    val seconds =
                        milliseconds / 1000

                    val milli =
                        (milliseconds % 1000) / 10

                    tvTimer.text =
                        String.format(
                            "%02d:%02d",
                            seconds,
                            milli
                        )

                    handler.postDelayed(
                        this,
                        10
                    )
                }
            }
        }

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_sprint
        )

        tvTimer =
            findViewById(R.id.tvTimer)

        btnStart =
            findViewById(R.id.btnStart)

        btnPause =
            findViewById(R.id.btnPause)

        btnReset =
            findViewById(R.id.btnReset)

        btnSaveSprint =
            findViewById(R.id.btnSaveSprint)

        spinnerAthlete =
            findViewById(R.id.spinnerAthlete)

        loadAthletes()

        btnStart.setOnClickListener {

            if (!running) {

                running = true
                handler.post(runnable)
            }
        }

        btnPause.setOnClickListener {

            running = false
        }

        btnReset.setOnClickListener {

            running = false
            milliseconds = 0

            tvTimer.text = "00:00"
        }

        btnSaveSprint.setOnClickListener {

            saveSprintTime()
        }
    }

    private fun loadAthletes() {

        db.collection("athletes")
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

    private fun saveSprintTime() {

        val selectedAthlete =
            spinnerAthlete.selectedItem
                .toString()

        val sprintTime =
            milliseconds / 1000.0

        db.collection("athletes")
            .whereEqualTo(
                "name",
                selectedAthlete
            )
            .get()
            .addOnSuccessListener { result ->

                for (document in result) {

                    db.collection("athletes")
                        .document(document.id)
                        .update(
                            "sprintTime",
                            sprintTime
                        )
                }

                Toast.makeText(
                    this,
                    "Sprint Time Saved for $selectedAthlete",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}