package com.example.smsforwarder

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        requestSmsPermissions()

        val prefs = getSharedPreferences("config", Context.MODE_PRIVATE)
        val urlInput = findViewById<EditText>(R.id.serverUrlInput)
        val tokenInput = findViewById<EditText>(R.id.deviceTokenInput)
        val saveButton = findViewById<Button>(R.id.saveButton)

        // Pre-fill if already saved before
        urlInput.setText(prefs.getString("server_url", ""))
        tokenInput.setText(prefs.getString("device_token", ""))

        saveButton.setOnClickListener {
            val url = urlInput.text.toString().trim().trimEnd('/')
            val token = tokenInput.text.toString().trim()

            if (url.isEmpty() || token.isEmpty()) {
                Toast.makeText(this, "Server URL aur Device Token dono bharo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putString("server_url", url)
                .putString("device_token", token)
                .apply()

            Toast.makeText(this, "Saved! Ab SMS forward honge.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun requestSmsPermissions() {
        val needed = mutableListOf<String>()
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECEIVE_SMS)
            != PackageManager.PERMISSION_GRANTED
        ) needed.add(Manifest.permission.RECEIVE_SMS)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS)
            != PackageManager.PERMISSION_GRANTED
        ) needed.add(Manifest.permission.READ_SMS)

        if (needed.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, needed.toTypedArray(), 101)
        }
    }
}
