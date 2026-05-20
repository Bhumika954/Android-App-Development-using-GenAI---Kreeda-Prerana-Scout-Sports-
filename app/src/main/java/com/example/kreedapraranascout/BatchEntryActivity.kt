package com.example.kreedapraranascout

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class BatchEntryActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var spinnerSport: Spinner
    private lateinit var etSchool: EditText

    private lateinit var btnAddAthlete: Button
    private lateinit var btnSaveAll: Button

    private lateinit var listAthletes: ListView

    private val firestore =
        FirebaseFirestore.getInstance()

    private val athleteList =
        mutableListOf<String>()

    private val athleteData =
        mutableListOf<HashMap<String, Any>>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_batch_entry
        )

        etName =
            findViewById(R.id.etName)

        etAge =
            findViewById(R.id.etAge)

        spinnerSport =
            findViewById(R.id.spinnerSport)

        etSchool =
            findViewById(R.id.etSchool)

        btnAddAthlete =
            findViewById(R.id.btnAddAthlete)

        btnSaveAll =
            findViewById(R.id.btnSaveAll)

        listAthletes =
            findViewById(R.id.listAthletes)

        setupSpinner()

        btnAddAthlete.setOnClickListener {

            addAthlete()
        }

        btnSaveAll.setOnClickListener {

            saveAllAthletes()
        }
    }

    private fun setupSpinner() {

        val sports = arrayOf(

            "Athletics",
            "Football",
            "Kabaddi",
            "Cricket",
            "Basketball",
            "Volleyball",
            "Kho-Kho"
        )

        val adapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                sports
            )

        spinnerSport.adapter =
            adapter
    }

    private fun addAthlete() {

        val name =
            etName.text.toString().trim()

        val age =
            etAge.text.toString().trim()

        val school =
            etSchool.text.toString().trim()

        val sport =
            spinnerSport.selectedItem
                .toString()

        if (
            name.isEmpty() ||
            age.isEmpty() ||
            school.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Fill all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        athleteList.add(

            "👤 $name | Age: $age | $sport"
        )

        val athlete =
            hashMapOf<String, Any>(

                "name" to name,
                "age" to age,
                "sport" to sport,
                "school" to school,

                // default values
                "sprintTime" to 0.0,
                "jumpDistance" to 0.0,
                "staminaScore" to 0
            )

        athleteData.add(
            athlete
        )

        val adapter =
            object : ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                athleteList
            ) {

                override fun getView(
                    position: Int,
                    convertView: View?,
                    parent: ViewGroup
                ): View {

                    val view =
                        super.getView(
                            position,
                            convertView,
                            parent
                        )

                    val text =
                        view.findViewById<TextView>(
                            android.R.id.text1
                        )

                    text.setTextColor(
                        Color.WHITE
                    )

                    return view
                }
            }

        listAthletes.adapter =
            adapter

        // clear fields
        etName.text.clear()
        etAge.text.clear()
        etSchool.text.clear()

        Toast.makeText(
            this,
            "Added to batch",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun saveAllAthletes() {

        for (athlete in athleteData) {

            firestore
                .collection("athletes")
                .add(athlete)
        }

        Toast.makeText(
            this,
            "All Athletes Saved!",
            Toast.LENGTH_LONG
        ).show()

        finish()
    }
}