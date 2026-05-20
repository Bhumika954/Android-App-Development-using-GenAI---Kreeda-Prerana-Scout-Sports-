package com.example.kreedapraranascout

import com.google.firebase.firestore.FirebaseFirestore

class PlayerRepository {

    private val db = FirebaseFirestore.getInstance()

    private val collection =
        db.collection("players")

    fun addPlayer(player: Player) {

        collection.add(player)
    }

    fun getPlayers(
        onResult: (List<Player>) -> Unit
    ) {

        collection.get()
            .addOnSuccessListener { result ->

                val list =
                    result.toObjects(Player::class.java)

                onResult(list)
            }
    }
}