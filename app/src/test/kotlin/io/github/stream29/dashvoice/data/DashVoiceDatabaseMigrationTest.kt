package io.github.stream29.dashvoice.data

import androidx.sqlite.db.SupportSQLiteDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.lang.reflect.Proxy

class DashVoiceDatabaseMigrationTest {
    @Test
    fun migration7To8UpdatesOnlyExactKnownDefaultPrompts() {
        val executed = mutableListOf<Pair<String, List<Any?>>>()
        val fakeDb = Proxy.newProxyInstance(
            SupportSQLiteDatabase::class.java.classLoader,
            arrayOf(SupportSQLiteDatabase::class.java),
        ) { _, method, args ->
            if (method.name == "execSQL" && args != null && args.size == 2) {
                val sql = args[0] as String
                val bindArgs = (args[1] as Array<*>).toList()
                executed.add(sql to bindArgs)
                return@newProxyInstance Unit
            }
            throw UnsupportedOperationException("Unexpected call: ${method.name}")
        } as SupportSQLiteDatabase

        DashVoiceDatabase.MIGRATION_7_8.migrate(fakeDb)

        assertEquals(1, executed.size)
        val (sql, bindArgs) = executed.single()
        assertTrue(sql.contains("UPDATE configuration SET text_polish_prompt = ?"))
        assertTrue(sql.contains("WHERE text_polish_prompt IN (?, ?)"))
        assertEquals(
            listOf(
                DashVoiceSettings.DEFAULT_TEXT_POLISH_PROMPT,
                DashVoiceSettings.V7_DEFAULT_TEXT_POLISH_PROMPT,
                DashVoiceSettings.V6_DEFAULT_TEXT_POLISH_PROMPT,
            ),
            bindArgs,
        )
    }
}
