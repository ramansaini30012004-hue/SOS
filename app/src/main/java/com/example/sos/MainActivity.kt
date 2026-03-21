package com.example.sos

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.helper.widget.Carousel
import androidx.constraintlayout.motion.widget.KeyPosition
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    lateinit var email: EditText
    lateinit var button: Button
    lateinit var button2: Button
    lateinit var spinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        email = findViewById(R.id.mail)

        button2 = findViewById(R.id.button2)
        spinner = findViewById(R.id.spinner)

        val savedEmail = "sainiraman567@gmail.com"

        // Email check
        button.setOnClickListener {
            val enteredEmail = email.text.toString().trim()

            if (enteredEmail.isEmpty()) {
                Toast.makeText(this, "Email cannot be empty", Toast.LENGTH_SHORT).show()
            } else if (enteredEmail == savedEmail) {
                Toast.makeText(this, "Email Matched", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Email Not Matched", Toast.LENGTH_SHORT).show()
            }
        }

        // Exit dialog
        button2.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Exit")
                .setMessage("Are you sure you want to exit?")
                .setPositiveButton("Yes") { dialog, _ ->
                    finish()
                }
                .setNegativeButton("No") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }

        // Spinner
        val list = arrayListOf("Punjab", "Haryana", "Rajasthan", "Delhi", "Himachal Pradesh")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, list)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItem = parent?.getItemAtPosition(position)
                Toast.makeText(this@MainActivity, selectedItem.toString(), Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }
}
