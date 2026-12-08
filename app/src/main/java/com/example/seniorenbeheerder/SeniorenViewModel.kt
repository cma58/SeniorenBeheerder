package com.example.seniorenbeheerder

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.seniorenbeheerder.data.SeniorState
import com.example.seniorenbeheerder.sms.SmsSender
import com.example.seniorenbeheerder.sms.applyLegacyReply

class SeniorenViewModel(context: Context) : ViewModel() {
    private val prefs = context.getSharedPreferences("senioren_beheerder", Context.MODE_PRIVATE)

    var state by mutableStateOf(SeniorState(
        phoneNumber = prefs.getString("phone_number", "") ?: "",
        isPrivacyAccepted = prefs.getBoolean("privacy_accepted", false)
    ))
        private set

    private val smsSender = SmsSender(context)

    fun acceptPrivacy() {
        state = state.copy(isPrivacyAccepted = true)
        prefs.edit().putBoolean("privacy_accepted", true).apply()
    }

    fun updatePhoneNumber(number: String) {
        state = state.copy(phoneNumber = number)
        prefs.edit().putString("phone_number", number).apply()
    }

    fun sendCommand(command: String) {
        state = state.copy(isSyncing = smsSender.sendSms(state.phoneNumber, command))
    }

    fun handleIncomingSms(body: String) {
        state = applyLegacyReply(state, body)
    }
}
