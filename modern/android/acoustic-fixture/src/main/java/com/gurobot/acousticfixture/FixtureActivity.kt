package com.gurobot.acousticfixture

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.gurobot.AudioSound
import java.io.File
import java.security.MessageDigest

/**
 * Isolated diagnostic app. It invokes the original JNI encoder with fixed,
 * non-secret test credentials. It never accepts or stores a real Wi-Fi
 * password and does not play or transmit the generated recording.
 */
class FixtureActivity : Activity() {
    private lateinit var output: TextView
    private lateinit var generateButton: Button

    companion object {
        private const val TEST_SSID = "GUROBOT_FIXTURE"
        private const val TEST_PASSWORD = "fixture-pass-1234"
        private const val OUTPUT_NAME = "gurobot-native-fixture.wav"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        output = TextView(this).apply {
            textSize = 15f
            setPadding(24, 16, 24, 16)
            text = "Эталонный WAV из оригинальной libsound.so\n\n" +
                "Используются только встроенные тестовые значения:\n" +
                "SSID: $TEST_SSID\nПароль: $TEST_PASSWORD\n\n" +
                "Настоящие данные Wi-Fi вводить нельзя.\n" +
                "Файл автоматически воспроизводиться не будет."
        }
        generateButton = Button(this).apply {
            text = "Создать эталонный WAV"
            setOnClickListener { generateFixture() }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(16, 16, 16, 16)
            addView(generateButton, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ))
            addView(output, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ))
        }
        setContentView(ScrollView(this).apply { addView(layout) })
    }

    private fun generateFixture() {
        generateButton.isEnabled = false
        output.text = "Генерация… Используются только тестовые данные."
        Thread {
            val result = try {
                val directory = getExternalFilesDir(null)
                    ?: throw IllegalStateException("Внешнее app-private хранилище недоступно")
                if (!directory.exists() && !directory.mkdirs()) {
                    throw IllegalStateException("Не удалось создать каталог приложения")
                }
                val wav = File(directory, OUTPUT_NAME)
                if (wav.exists() && !wav.delete()) {
                    throw IllegalStateException("Не удалось удалить предыдущий тестовый WAV")
                }

                // Exact original JNI contract: SSID, password, output file path.
                AudioSound().initSound(TEST_SSID, TEST_PASSWORD, wav.absolutePath)

                if (!wav.isFile || wav.length() < 44L) {
                    throw IllegalStateException(
                        "Оригинальная библиотека не создала WAV-файл. Проверьте ABI и logcat."
                    )
                }
                val header = wav.inputStream().use { input ->
                    ByteArray(12).also { buffer ->
                        var offset = 0
                        while (offset < buffer.size) {
                            val count = input.read(buffer, offset, buffer.size - offset)
                            if (count < 0) break
                            offset += count
                        }
                    }
                }
                val signature = String(header, Charsets.US_ASCII)
                if (!signature.startsWith("RIFF") ||
                    String(header, 8, 4, Charsets.US_ASCII) != "WAVE"
                ) {
                    throw IllegalStateException("Файл создан, но заголовок не RIFF/WAVE: $signature")
                }

                val digest = MessageDigest.getInstance("SHA-256")
                wav.inputStream().use { input ->
                    val buffer = ByteArray(8192)
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        digest.update(buffer, 0, count)
                    }
                }
                val sha256 = digest.digest().joinToString("") { "%02x".format(it) }
                "ГОТОВО\n\nФайл: ${wav.absolutePath}\nРазмер: ${wav.length()} байт\n" +
                    "SHA-256: $sha256\n\n" +
                    "Сохраните файл с устройства для анализа. Он содержит только тестовые данные."
            } catch (error: Throwable) {
                "ОШИБКА\n\n${error.javaClass.simpleName}: ${error.message ?: "без описания"}"
            }

            runOnUiThread {
                output.text = result
                generateButton.isEnabled = true
            }
        }.start()
    }
}
