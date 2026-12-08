package com.example.seniorenbeheerder.sms

import android.content.Context
import android.os.Build
import android.telephony.SmsManager
import android.widget.Toast

class SmsSender(private val context: Context) {
    fun sendSms(phoneNumber: String, message: String): Boolean {
        if (phoneNumber.isBlank()) {
            Toast.makeText(context, "Stel eerst een telefoonnummer in", Toast.LENGTH_SHORT).show()
            return false
        }
        return try {
            val smsManager = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                context.getSystemService(SmsManager::class.java)
            } else {
                @Suppress("DEPRECATION")
                SmsManager.getDefault()
            }
            if (smsManager == null) {
                Toast.makeText(context, "Sms is niet beschikbaar op dit toestel", Toast.LENGTH_SHORT).show()
                return false
            }
            val parts = smsManager.divideMessage(message)
            if (parts.size == 1) {
                smsManager.sendTextMessage(phoneNumber, null, message, null, null)
            } else {
                smsManager.sendMultipartTextMessage(phoneNumber, null, parts, null, null)
            }
            true
        } catch (_: RuntimeException) {
            Toast.makeText(context, "Sms kon niet worden verzonden", Toast.LENGTH_SHORT).show()
            false
        }
    }
}
