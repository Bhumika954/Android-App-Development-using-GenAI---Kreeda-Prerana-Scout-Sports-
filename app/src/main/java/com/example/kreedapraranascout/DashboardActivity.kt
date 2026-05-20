package com.example.kreedapraranascout

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var cardAddAthlete: LinearLayout
    private lateinit var cardViewAthletes: LinearLayout
    private lateinit var cardSprint: LinearLayout
    private lateinit var cardTrialLogger: LinearLayout
    private lateinit var cardLeaderboard: LinearLayout
    private lateinit var cardAIInsights: LinearLayout
    private lateinit var cardBatchEntry: LinearLayout
    private lateinit var cardAnalytics: LinearLayout

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_dashboard
        )

        cardAddAthlete =
            findViewById(
                R.id.cardAddAthlete
            )

        cardViewAthletes =
            findViewById(
                R.id.cardViewAthletes
            )

        cardSprint =
            findViewById(
                R.id.cardSprint
            )

        cardTrialLogger =
            findViewById(
                R.id.cardTrialLogger
            )

        cardLeaderboard =
            findViewById(
                R.id.cardLeaderboard
            )

        cardAIInsights =
            findViewById(
                R.id.cardAIInsights
            )

        cardBatchEntry =
            findViewById(
                R.id.cardBatchEntry
            )

        cardAnalytics =
            findViewById(
                R.id.cardAnalytics
            )

        // Add Athlete
        cardAddAthlete.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AthleteActivity::class.java
                )
            )
        }

        // View Athletes
        cardViewAthletes.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ViewAthletesActivity::class.java
                )
            )
        }

        // Sprint Timer
        cardSprint.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SprintActivity::class.java
                )
            )
        }

        // Trial Logger
        cardTrialLogger.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    TrialLoggerActivity::class.java
                )
            )
        }

        // Leaderboard
        cardLeaderboard.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LeaderboardActivity::class.java
                )
            )
        }

        // AI Insights
        cardAIInsights.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AIInsightsActivity::class.java
                )
            )
        }

        // CSV Import
        cardBatchEntry.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CSVImportActivity::class.java
                )
            )
        }

        // Talent Analytics / Graph
        cardAnalytics.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    TalentGraphActivity::class.java
                )
            )
        }
    }
}