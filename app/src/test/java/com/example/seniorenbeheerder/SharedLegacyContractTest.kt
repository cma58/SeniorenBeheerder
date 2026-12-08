package com.example.seniorenbeheerder

import com.example.seniorenbeheerder.data.SeniorState
import com.example.seniorenbeheerder.sms.applyLegacyReply
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class SharedLegacyContractTest {
    @Test
    fun consumesCanonicalLauncherReplies() {
        val cases = File(requireNotNull(System.getProperty("ecosystemReplyFixtures"))).readLines().drop(1)
        assertTrue("Shared fixtures must be present", cases.isNotEmpty())
        cases.forEach { row ->
            val columns = row.split('\t')
            val id = columns[0]
            val reply = applyLegacyReply(SeniorState(isSyncing = true), columns[1].replace("\\n", "\n"))
            assertEquals(id, columns[2].toIntOrNull() ?: 0, reply.batteryLevel)
            assertEquals(id, columns[3].toIntOrNull() ?: 0, reply.volumeLevel)
            assertEquals(id, columns[4].toBoolean(), reply.isSilentMode)
            assertEquals(id, columns[5].toDoubleOrNull(), reply.latitude)
            assertEquals(id, columns[6].toDoubleOrNull(), reply.longitude)
            assertEquals(id, false, reply.isSyncing)
        }
    }
}
