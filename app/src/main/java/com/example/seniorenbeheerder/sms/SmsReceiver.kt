package com.example.seniorenbeheerder.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.PhoneNumberUtils
import android.telephony.TelephonyManager
import java.util.Locale

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val expected = context.getSharedPreferences("senioren_beheerder", Context.MODE_PRIVATE)
            .getString("phone_number", null) ?: return
        val telephony = context.getSystemService(TelephonyManager::class.java)
        val country = runCatching { telephony?.simCountryIso }.getOrNull()?.takeIf(String::isNotBlank)
            ?: runCatching { telephony?.networkCountryIso }.getOrNull()?.takeIf(String::isNotBlank)
            ?: Locale.getDefault().country

        val expectedNumber = canonicalNumber(expected, country) ?: return
        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
        if (messages.isEmpty() || messages.any {
                canonicalNumber(it.originatingAddress.orEmpty(), country) != expectedNumber
            }) return

        val body = messages.joinToString("") { it.messageBody.orEmpty() }
        if (body.isBlank()) return
        context.sendBroadcast(Intent(replyAction(context)).apply {
            setPackage(context.packageName)
            putExtra(BODY, body)
        })
    }

    private fun canonicalNumber(number: String, country: String): String? {
        val compact = number.trim().filterNot { it in " ()-.\u00a0\u202f" }
        if (!compact.matches(Regex("""\+?[0-9]+"""))) return null
        val international = if (compact.startsWith("00")) "+" + compact.drop(2) else compact
        if (international.startsWith("+")) {
            return international.takeIf { it.matches(Regex("""\+[1-9][0-9]{6,14}""")) }
        }
        if (country.isBlank()) return null
        return runCatching { PhoneNumberUtils.formatNumberToE164(international, country.uppercase(Locale.ROOT)) }
            .getOrNull()
    }

    companion object {
        const val BODY = "body"
        fun replyAction(context: Context): String = "${context.packageName}.SMS_UPDATED"
    }
}
