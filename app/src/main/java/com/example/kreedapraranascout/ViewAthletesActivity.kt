package com.example.kreedapraranascout

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class ViewAthletesActivity : AppCompatActivity() {

    private lateinit var listViewAthletes: ListView

    private val firestore =
        FirebaseFirestore.getInstance()

    private val athleteList =
        mutableListOf<String>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_view_athletes
        )

        listViewAthletes =
            findViewById(
                R.id.listViewAthletes
            )

        loadAthletes()
    }

    private fun loadAthletes() {

        firestore
            .collection("athletes")
            .get()

            .addOnSuccessListener { result ->

                athleteList.clear()

                for (document in result) {

                    val name =
                        document.getString("name")

                    val age =
                        document.getString("age")

                    val sport =
                        document.getString("sport")

                    val school =
                        document.getString("school")

                    athleteList.add(

                        "👤 $name\n" +
                                "Age: $age\n" +
                                "Sport: $sport\n" +
                                "School: $school"
                    )
                }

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

                            val textView =
                                view.findViewById<TextView>(
                                    android.R.id.text1
                                )

                            // WHITE TEXT
                            textView.setTextColor(
                                Color.WHITE
                            )

                            // Bigger font
                            textView.textSize = 16f

                            return view
                        }
                    }

                listViewAthletes.adapter =
                    adapter
            }
    }
}