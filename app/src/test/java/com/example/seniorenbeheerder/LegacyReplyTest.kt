package com.example.seniorenbeheerder

import com.example.seniorenbeheerder.data.SeniorState
import com.example.seniorenbeheerder.sms.applyLegacyReply
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class LegacyReplyTest {
    @Test
    fun launcherStatusUpdatesRingerAndSilentState() {
        val reply = applyLegacyReply(
            SeniorState(isSilentMode = true),
            "Sionro Remote:\nStatus:\n🔋 65%\n🔊 Vol: 6/15"
        )
        assertFalse(reply.isSilentMode)
        assertEquals(6, reply.volumeLevel)
        assertEquals(65, reply.batteryLevel)
    }

    @Test
    fun emptyAlarmReplyClearsPreviousResults() {
        val reply = applyLegacyReply(SeniorState(agendaToday = listOf("Eerder")), "Geen actieve wekkers")
        assertEquals(emptyList<String>(), reply.agendaToday)
    }
}
