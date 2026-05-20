package com.example.kreedapraranascout

import android.graphics.Color
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.firebase.firestore.FirebaseFirestore

class TalentGraphActivity : AppCompatActivity() {

    private lateinit var spinnerAthlete: Spinner
    private lateinit var lineChart: LineChart

    private lateinit var tvAthleteName: TextView
    private lateinit var tvSprint: TextView
    private lateinit var tvJump: TextView
    private lateinit var tvStamina: TextView
    private lateinit var tvBadge: TextView
    private lateinit var tvInsight: TextView

    private val firestore =
        FirebaseFirestore.getInstance()

    private val athleteList =
        mutableListOf<String>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_talent_graph
        )

        spinnerAthlete =
            findViewById(R.id.spinnerAthlete)

        lineChart =
            findViewById(R.id.lineChart)

        tvAthleteName =
            findViewById(R.id.tvAthleteName)

        tvSprint =
            findViewById(R.id.tvSprint)

        tvJump =
            findViewById(R.id.tvJump)

        tvStamina =
            findViewById(R.id.tvStamina)

        tvBadge =
            findViewById(R.id.tvBadge)

        tvInsight =
            findViewById(R.id.tvInsight)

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

                    if (name != null) {

                        athleteList.add(name)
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

                spinnerAthlete.onItemSelectedListener =
                    object :
                        android.widget.AdapterView.OnItemSelectedListener {

                        override fun onItemSelected(
                            parent: android.widget.AdapterView<*>?,
                            view: android.view.View?,
                            position: Int,
                            id: Long
                        ) {

                            loadAthleteData(
                                athleteList[position]
                            )
                        }

                        override fun onNothingSelected(
                            parent: android.widget.AdapterView<*>?
                        ) {
                        }
                    }
            }
    }

    private fun loadAthleteData(
        athleteName: String
    ) {

        firestore
            .collection("athletes")
            .whereEqualTo(
                "name",
                athleteName
            )
            .get()
            .addOnSuccessListener { result ->

                for (document in result) {

                    val sprint =
                        document.getDouble(
                            "sprintTime"
                        ) ?: 0.0

                    val jump =
                        document.getDouble(
                            "jumpDistance"
                        ) ?: 0.0

                    val stamina =
                        document.getLong(
                            "staminaScore"
                        ) ?: 0

                    tvAthleteName.text =
                        "👤 $athleteName"

                    tvSprint.text =
                        "⚡ Sprint: $sprint sec"

                    tvJump.text =
                        "🦘 Jump: $jump m"

                    tvStamina.text =
                        "❤️ Stamina: $stamina"

                    // Milestone Badge
                    val badge =
                        when {

                            sprint < 12 ->
                                "🏅 District Ready"

                            jump > 5 ->
                                "🦘 Jump Master"

                            stamina > 80 ->
                                "🔥 State Potential"

                            else ->
                                "⭐ Rising Athlete"
                        }

                    tvBadge.text =
                        "Badge: $badge"

                    // AI Insight
                    tvInsight.text =
                        when {

                            sprint < 12 ->
                                "🔥 Excellent sprint performance. Potential district-level athlete."

                            stamina > 80 ->
                                "💪 Strong endurance and stamina."

                            jump > 5 ->
                                "🏅 Outstanding jump ability."

                            else ->
                                "📈 Athlete improving steadily."
                        }

                    loadGraph(
                        sprint
                    )
                }
            }
    }

    private fun loadGraph(
        sprint: Double
    ) {

        val entries =
            ArrayList<Entry>()

        entries.add(
            Entry(
                1f,
                (sprint + 3).toFloat()
            )
        )

        entries.add(
            Entry(
                2f,
                (sprint + 1.5).toFloat()
            )
        )

        entries.add(
            Entry(
                3f,
                sprint.toFloat()
            )
        )

        val dataSet =
            LineDataSet(
                entries,
                "Performance Growth"
            )

        dataSet.color =
            Color.CYAN

        dataSet.valueTextColor =
            Color.WHITE

        dataSet.lineWidth =
            4f

        dataSet.circleRadius =
            6f

        lineChart.setBackgroundColor(
            Color.parseColor("#0A1128")
        )

        lineChart.axisLeft.textColor =
            Color.WHITE

        lineChart.axisRight.textColor =
            Color.WHITE

        lineChart.xAxis.textColor =
            Color.WHITE

        lineChart.legend.textColor =
            Color.WHITE

        lineChart.description.text =
            "Talent Growth Curve"

        lineChart.description.textColor =
            Color.WHITE

        lineChart.data =
            LineData(dataSet)

        lineChart.invalidate()
    }
}