package com.example.kreedapraranascout

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignupActivity : AppCompatActivity() {

    lateinit var etEmail: EditText
    lateinit var etPassword: EditText
    lateinit var spinnerRole: Spinner
    lateinit var btnSignup: Button

    lateinit var auth: FirebaseAuth
    lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_signup)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        spinnerRole = findViewById(R.id.spinnerRole)
        btnSignup = findViewById(R.id.btnSignup)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        val roles = arrayOf(
            "Teacher",
            "Coach",
            "Admin"
        )

        spinnerRole.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        )

        btnSignup.setOnClickListener {

            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val role = spinnerRole.selectedItem.toString()

            if(email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.createUserWithEmailAndPassword(email, password)
                    .addOnSuccessListener {

                        val userMap = hashMapOf(
                            "email" to email,
                            "role" to role
                        )

                        firestore.collection("users")
                            .document(auth.currentUser!!.uid)
                            .set(userMap)

                        Toast.makeText(
                            this,
                            "Signup Successful",
                            Toast.LENGTH_SHORT
                        ).show()

                        startActivity(
                            Intent(this, LoginActivity::class.java)
                        )

                        finish()
                    }

                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            it.localizedMessage,
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
        }
    }
}