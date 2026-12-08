package com.example.smswah

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.telephony.SmsManager
import android.telephony.SubscriptionManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    lateinit var numberBox: EditText
    lateinit var messageBox: EditText
    lateinit var sim1Btn: Button
    lateinit var sim2Btn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        numberBox = findViewById(R.id.numberBox)
        messageBox = findViewById(R.id.messageBox)
        sim1Btn = findViewById(R.id.sim1Btn)
        sim2Btn = findViewById(R.id.sim2Btn)

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.SEND_SMS, Manifest.permission.READ_PHONE_STATE), 101)
        }

        sim1Btn.setOnClickListener { sendSms(0) }
        sim2Btn.setOnClickListener { sendSms(1) }
    }

    fun sendSms(simSlot: Int) {
        val number = numberBox.text.toString()
        val msg = messageBox.text.toString()

        if (number.isEmpty() || msg.isEmpty()) {
            Toast.makeText(this, "نمبر اور میسج لکھو", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val subManager = SubscriptionManager.from(this)
            val subs = subManager.activeSubscriptionInfoList
            val subId = subs[simSlot].subscriptionId
            val smsManager = SmsManager.getSmsManagerForSubscriptionId(subId)
            smsManager.sendTextMessage(number, null, msg, null, null)
            Toast.makeText(this, "میسج بھیج دیا گیا", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, "غلطی: " + e.message, Toast.LENGTH_LONG).show()
        }
    }
}
