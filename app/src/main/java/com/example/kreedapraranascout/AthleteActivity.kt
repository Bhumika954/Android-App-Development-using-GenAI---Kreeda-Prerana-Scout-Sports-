package com.example.kreedapraranascout

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AthleteActivity : AppCompatActivity() {

    lateinit var etName: EditText
    lateinit var etAge: EditText
    lateinit var etSport: EditText
    lateinit var etSchool: EditText

    lateinit var btnSave: Button
    lateinit var btnBack: ImageView

    lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_athlete)

        firestore = FirebaseFirestore.getInstance()

        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        etSport = findViewById(R.id.etSport)
        etSchool = findViewById(R.id.etSchool)

        btnSave = findViewById(R.id.btnSave)
        btnBack = findViewById(R.id.btnBack)

        btnBack.setOnClickListener {

            finish()
        }

        btnSave.setOnClickListener {

            saveAthlete()
        }
    }

    private fun saveAthlete() {

        val name = etName.text.toString().trim()
        val age = etAge.text.toString().trim()
        val sport = etSport.text.toString().trim()
        val school = etSchool.text.toString().trim()

        if (
            name.isEmpty() ||
            age.isEmpty() ||
            sport.isEmpty() ||
            school.isEmpty()
        ) {

            Toast.makeText(
                this,
                "Fill all fields",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val player = Player(
            name,
            age,
            sport,
            school
        )

        firestore
            .collection("athletes")
            .add(player)

            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Athlete Saved Successfully",
                    Toast.LENGTH_LONG
                ).show()

                etName.text.clear()
                etAge.text.clear()
                etSport.text.clear()
                etSchool.text.clear()
            }

            .addOnFailureListener {

                Toast.makeText(
                    this,
                    "Failed to Save Athlete",
                    Toast.LENGTH_SHORT
                ).show()
            }
    }
}