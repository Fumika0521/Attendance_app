package com.example.attendance_app;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    private TextView textClock;
    private  TextView textStatusMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textClock = findViewById(R.id.text_clock);
        Button btnStart = findViewById(R.id.btn_start);
        Button btnEnd = findViewById(R.id.btn_end);
        Button btnnull = findViewById(R.id.btnnull);
        Button btnEdit = findViewById(R.id.btn_edit);
        textStatusMessage = findViewById(R.id.text_status_message);

        // 時計を1秒ごとに更新
        final Handler handler = new Handler();
        handler.post(new Runnable() {
            @Override
            public void run() {
                String now = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date());
                textClock.setText(now);
                handler.postDelayed(this, 1000);
            }
        });

        // 出勤ボタン
        btnStart.setOnClickListener(v -> {
            String time = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date());
//            Toast.makeText(this, "出勤しました (" + time + ")", Toast.LENGTH_SHORT).show();
            textStatusMessage.setText("出勤しました");
            btnStart.setEnabled(false);
            btnStart.setAlpha(0.5f);
        });

        // 退勤ボタン
        btnEnd.setOnClickListener(v -> {
            String time = new SimpleDateFormat("HH:mm", Locale.JAPAN).format(new Date());
//            Toast.makeText(this, "退勤しました (" + time + ")", Toast.LENGTH_SHORT).show();
            textStatusMessage.setText("出勤しました");
            btnEnd.setEnabled(false);
            btnEnd.setAlpha(0.5f);
        });

        // 履歴ボタン（とりあえずメッセージだけ）
        btnnull.setOnClickListener(v -> {
            Toast.makeText(this, "（開発中）", Toast.LENGTH_SHORT).show();
        });

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,EditSelectionActivity.class);
            startActivity(intent);
        });
    }
}