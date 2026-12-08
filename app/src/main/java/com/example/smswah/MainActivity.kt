package com.example.smswah

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.telephony.SubscriptionManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val phoneInput = findViewById<EditText>(R.id.phoneInput)
        val messageInput = findViewById<EditText>(R.id.messageInput)
        val simSpinner = findViewById<Spinner>(R.id.simSpinner)
        val sendButton = findViewById<Button>(R.id.sendButton)

        simSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("SIM 1", "SIM 2"))

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.SEND_SMS, Manifest.permission.READ_PHONE_STATE), 1)
        }

        sendButton.setOnClickListener {
            val phone = phoneInput.text.toString().trim()
            val msg = messageInput.text.toString().trim()
            if (phone.isEmpty() || msg.isEmpty()) {
                Toast.makeText(this, "نمبر اور میسج لکھو", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            try {
                val subId = if (simSpinner.selectedItemPosition == 1) 1 else 0
                val subs = SubscriptionManager.from(this).activeSubscriptionInfoList
                val smsManager = if (subs != null && subs.size > subId) {
                    SmsManager.getSmsManagerForSubscriptionId(subs[subId].subscriptionId)
                } else {
                    SmsManager.getDefault()
                }
                smsManager.sendTextMessage(phone, null, msg, null, null)
                Toast.makeText(this, "میسج بھیج دیا گیا", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this, "Error: " + e.message, Toast.LENGTH_LONG).show()
            }
        }
    }
}
