package com.example.kreedapraranascout

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.opencsv.CSVReader
import java.io.InputStreamReader

class CSVImportActivity : AppCompatActivity() {

    private lateinit var uploadBox: LinearLayout
    private lateinit var tvStatus: TextView

    private val firestore =
        FirebaseFirestore.getInstance()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_csv_import
        )

        uploadBox =
            findViewById(
                R.id.uploadBox
            )

        tvStatus =
            findViewById(
                R.id.tvStatus
            )

        uploadBox.setOnClickListener {

            pickCSV()
        }
    }

    private fun pickCSV() {

        val intent =
            Intent(
                Intent.ACTION_OPEN_DOCUMENT
            )

        intent.addCategory(
            Intent.CATEGORY_OPENABLE
        )

        intent.type =
            "text/*"

        filePicker.launch(
            intent
        )
    }

    private val filePicker =
        registerForActivityResult(

            ActivityResultContracts.StartActivityForResult()

        ) { result ->

            if (
                result.resultCode ==
                Activity.RESULT_OK
            ) {

                val uri =
                    result.data?.data

                if (uri != null) {

                    importCSV(uri)
                }
            }
        }

    private fun importCSV(
        uri: Uri
    ) {

        try {

            val inputStream =
                contentResolver
                    .openInputStream(uri)

            val reader =
                CSVReader(
                    InputStreamReader(
                        inputStream
                    )
                )

            val rows =
                reader.readAll()

            var count = 0

            for (
            i in 1 until rows.size
            ) {

                val row =
                    rows[i]

                val athlete =
                    hashMapOf(

                        "name" to row[0],

                        "age" to row[1],

                        "sport" to row[2],

                        "school" to row[3],

                        "sprintTime" to
                                row[4].toDouble(),

                        "jumpDistance" to
                                row[5].toDouble(),

                        "staminaScore" to
                                row[6].toInt()
                    )

                firestore
                    .collection(
                        "athletes"
                    )
                    .add(athlete)

                count++
            }

            tvStatus.text =
                "$count athletes imported"

            Toast.makeText(
                this,
                "CSV Imported Successfully!",
                Toast.LENGTH_LONG
            ).show()

        } catch (e: Exception) {

            Toast.makeText(
                this,
                "Error: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}