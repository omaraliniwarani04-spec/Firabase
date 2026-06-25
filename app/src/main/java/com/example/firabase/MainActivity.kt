package com.example.firabase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.DatabaseReference
import com.example.firabase.Student
class MainActivity : AppCompatActivity() {


    lateinit var database: DatabaseReference

    lateinit var uid: EditText
    lateinit var name: EditText
    lateinit var email: EditText
    lateinit var submit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        uid = findViewById(R.id.etUID)
        name = findViewById(R.id.etName)
        email = findViewById(R.id.etEmail)
        submit = findViewById(R.id.btnSubmit)

        // Firebase Reference
        database = FirebaseDatabase.getInstance().getReference("Students")

        submit.setOnClickListener {

            val sUID = uid.text.toString()
            val sName = name.text.toString()
            val sEmail = email.text.toString()

            val student = Student(sUID, sName, sEmail)

            database.child(sUID).setValue(student)
                .addOnSuccessListener {

                    Toast.makeText(
                        this,
                        "Student Added Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    uid.text.clear()
                    name.text.clear()
                    email.text.clear()
                }

                .addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Failed to Add Student",
                        Toast.LENGTH_SHORT
                    ).show()
                }

        }

    }

}