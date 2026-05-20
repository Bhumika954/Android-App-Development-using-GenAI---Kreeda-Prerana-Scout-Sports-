package com.example.kreedapraranascout

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class LeaderboardActivity : AppCompatActivity() {

    private lateinit var listLeaderboard: ListView

    private val firestore =
        FirebaseFirestore.getInstance()

    private val leaderboardList =
        mutableListOf<String>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_leaderboard
        )

        listLeaderboard =
            findViewById(
                R.id.listLeaderboard
            )

        loadLeaderboard()
    }

    private fun loadLeaderboard() {

        firestore
            .collection("athletes")
            .get()

            .addOnSuccessListener { result ->

                leaderboardList.clear()

                val athletes =
                    mutableListOf<Map<String, Any>>()

                for (document in result) {

                    athletes.add(
                        document.data
                    )
                }

                // SORT BY FASTEST SPRINT TIME

                athletes.sortBy {

                    (it["sprintTime"]
                            as? Number)
                        ?.toDouble()
                        ?: Double.MAX_VALUE
                }

                for (
                (index, athlete)
                in athletes.withIndex()
                ) {

                    val name =
                        athlete["name"]

                    val sprint =
                        athlete["sprintTime"]

                    val jump =
                        athlete["jumpDistance"]

                    val stamina =
                        athlete["staminaScore"]

                    leaderboardList.add(

                        "🏅 Rank #${index + 1}\n" +
                                "👤 $name\n" +
                                "⚡ Sprint: $sprint sec\n" +
                                "🏃 Jump: $jump m\n" +
                                "❤️ Stamina: $stamina"
                    )
                }

                val adapter =
                    object : ArrayAdapter<String>(
                        this,
                        R.layout.item_athlete,
                        leaderboardList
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
                                    R.id.tvAthlete
                                )

                            textView.text =
                                leaderboardList[position]

                            return view
                        }
                    }

                listLeaderboard.adapter =
                    adapter
            }
    }
}