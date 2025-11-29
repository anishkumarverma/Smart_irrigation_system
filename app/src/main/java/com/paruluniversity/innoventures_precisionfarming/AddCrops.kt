package com.paruluniversity.innoventures_precisionfarming

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class AddCrops : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        supportActionBar?.hide()
        setContentView(R.layout.activity_add_crops)

        val submitButton: Button = findViewById(R.id.submitButton)

        // Set an OnClickListener to handle button clicks
        submitButton.setOnClickListener {
            // Create an Intent to start AnotherActivity
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)  // Start the new activity

        // Find the Spinner by its ID
        val cropsSpinner: Spinner = findViewById(R.id.cropsSpinner)

        // Create a list of crop options
        val cropsList = listOf("Wheat", "Rice", "Corn", "Soybean", "Potato")

        // Create an ArrayAdapter using the crops list and a default spinner layout
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cropsList)

        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Apply the adapter to the spinner
        cropsSpinner.adapter = adapter

        // Handle spinner item selection
        cropsSpinner.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: android.widget.AdapterView<*>?,
                view: android.view.View?,
                position: Int,
                id: Long
            ) {
                // Get the selected crop
                val selectedCrop = cropsList[position]
                // Show a toast or perform any action
                Toast.makeText(this@AddCrops, "Selected: $selectedCrop", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {
                // Do nothing
            }
        })
    }
}}
