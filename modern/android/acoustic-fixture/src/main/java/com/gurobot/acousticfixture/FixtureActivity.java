package com.gurobot.acousticfixture;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.gurobot.AudioSound;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

/**
 * Isolated diagnostic app. Uses fixed dummy credentials only and never
 * transmits or automatically plays the generated recording.
 */
public final class FixtureActivity extends Activity {
    private static final String TEST_SSID = "GUROBOT_FIXTURE";
    private static final String TEST_PASSWORD = "fixture-pass-1234";
    private static final String OUTPUT_NAME = "gurobot-native-fixture.wav";

    private TextView output;
    private Button generateButton;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        output = new TextView(this);
        output.setTextSize(15);
        output.setPadding(24, 16, 24, 16);
        output.setText(
            "Эталонный WAV из оригинальной libsound.so\n\n" +
            "Используются только встроенные тестовые значения:\n" +
            "SSID: " + TEST_SSID + "\nПароль: " + TEST_PASSWORD + "\n\n" +
            "Настоящие данные Wi-Fi вводить нельзя.\n" +
            "Файл автоматически воспроизводиться не будет."
        );

        generateButton = new Button(this);
        generateButton.setText("Создать эталонный WAV");
        generateButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                generateFixture();
            }
        });

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.TOP);
        layout.setPadding(16, 16, 16, 16);
        layout.addView(generateButton, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        layout.addView(output, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }

    private void generateFixture() {
        generateButton.setEnabled(false);
        output.setText("Генерация… Используются только тестовые данные.");

        new Thread(new Runnable() {
            @Override public void run() {
                String result;
                try {
                    File directory = getExternalFilesDir(null);
                    if (directory == null) {
                        throw new IllegalStateException("Внешнее app-private хранилище недоступно");
                    }
                    if (!directory.exists() && !directory.mkdirs()) {
                        throw new IllegalStateException("Не удалось создать каталог приложения");
                    }

                    File wav = new File(directory, OUTPUT_NAME);
                    if (wav.exists() && !wav.delete()) {
                        throw new IllegalStateException("Не удалось удалить предыдущий тестовый WAV");
                    }

                    // Exact original JNI contract: SSID, password, output file path.
                    new AudioSound().initSound(TEST_SSID, TEST_PASSWORD, wav.getAbsolutePath());

                    if (!wav.isFile() || wav.length() < 44L) {
                        throw new IllegalStateException(
                            "Оригинальная библиотека не создала WAV. Проверьте ABI и logcat."
                        );
                    }

                    byte[] header = new byte[12];
                    InputStream headerStream = new FileInputStream(wav);
                    try {
                        int offset = 0;
                        while (offset < header.length) {
                            int count = headerStream.read(header, offset, header.length - offset);
                            if (count < 0) break;
                            offset += count;
                        }
                    } finally {
                        headerStream.close();
                    }

                    String riff = new String(header, 0, 4, "US-ASCII");
                    String wave = new String(header, 8, 4, "US-ASCII");
                    if (!"RIFF".equals(riff) || !"WAVE".equals(wave)) {
                        throw new IllegalStateException("Создан файл с неверным заголовком RIFF/WAVE");
                    }

                    MessageDigest digest = MessageDigest.getInstance("SHA-256");
                    InputStream input = new FileInputStream(wav);
                    try {
                        byte[] buffer = new byte[8192];
                        int count;
                        while ((count = input.read(buffer)) != -1) {
                            digest.update(buffer, 0, count);
                        }
                    } finally {
                        input.close();
                    }

                    StringBuilder hash = new StringBuilder();
                    byte[] bytes = digest.digest();
                    for (int i = 0; i < bytes.length; i++) {
                        hash.append(String.format("%02x", bytes[i] & 0xff));
                    }

                    result = "ГОТОВО\n\nФайл: " + wav.getAbsolutePath() +
                        "\nРазмер: " + wav.length() + " байт\nSHA-256: " + hash +
                        "\n\nФайл содержит только тестовые данные.";
                } catch (final Throwable error) {
                    result = "ОШИБКА\n\n" + error.getClass().getSimpleName() +
                        ": " + (error.getMessage() == null ? "без описания" : error.getMessage());
                }

                final String uiResult = result;
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        output.setText(uiResult);
                        generateButton.setEnabled(true);
                    }
                });
            }
        }).start();
    }
}
