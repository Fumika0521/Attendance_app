package com.example.attendance_app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CalendarView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class EditSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_selection);
        CalendarView calendarView = findViewById(R.id.calendarView);

        calendarView.setOnDateChangeListener(((view, year, month, dayOfMonth) -> {
            String selectedDate = year +"/"+(month+1)+"/"+dayOfMonth;

            Intent intent = new Intent(EditSelectionActivity.this,DetailedEditActivity.class);
            intent.putExtra("DATE",selectedDate);
            startActivity(intent);
        }));

        };
    }
