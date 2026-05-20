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

class AIInsightsActivity : AppCompatActivity() {

    private lateinit var listInsights: ListView

    private val firestore =
        FirebaseFirestore.getInstance()

    private val insightsList =
        mutableListOf<String>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_ai_insights
        )

        listInsights =
            findViewById(
                R.id.listInsights
            )

        loadInsights()
    }

    private fun loadInsights() {

        firestore
            .collection("athletes")
            .get()

            .addOnSuccessListener { result ->

                insightsList.clear()

                for (document in result) {

                    val name =
                        document.getString("name")
                            ?: "Unknown"

                    val sprint =
                        document.getDouble(
                            "sprintTime"
                        ) ?: 0.0

                    val jump =
                        document.getDouble(
                            "jumpDistance"
                        ) ?: 0.0

                    val stamina =
                        document.getDouble(
                            "staminaScore"
                        ) ?: 0.0

                    var insight =
                        "👤 $name\n\n"

                    // AI LOGIC

                    if (
                        sprint > 0 &&
                        sprint < 12
                    ) {

                        insight +=
                            "🏅 Sprint Champion\n" +
                                    "⚡ Strong sprint performance\n"
                    }

                    if (jump > 5) {

                        insight +=
                            "🏃 Jump Master\n" +
                                    "🔥 Excellent jump ability\n"
                    }

                    if (stamina > 80) {

                        insight +=
                            "🌟 Potential District-Level Performer\n"
                    }

                    if (stamina < 50) {

                        insight +=
                            "💡 Needs stamina training\n"
                    }

                    if (
                        sprint == 0.0 &&
                        jump == 0.0
                    ) {

                        insight +=
                            "⚠ No trial data available"
                    }

                    insightsList.add(
                        insight
                    )
                }

                val adapter =
                    object : ArrayAdapter<String>(
                        this,
                        android.R.layout.simple_list_item_1,
                        insightsList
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

                            textView.setTextColor(
                                Color.WHITE
                            )

                            textView.textSize =
                                16f

                            return view
                        }
                    }

                listInsights.adapter =
                    adapter
            }
    }
}