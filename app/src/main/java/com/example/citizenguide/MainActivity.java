package com.example.citizenguide;

import android.Manifest;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    CardView cardExam, cardGovernment, cardBanking, cardSchemes;
    Button btnNotify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // CardView IDs
        cardExam = findViewById(R.id.cardExam);
        cardGovernment = findViewById(R.id.cardGovernment);
        cardBanking = findViewById(R.id.cardBanking);
        cardSchemes = findViewById(R.id.cardSchemes);

        // 🔔 Notification Button (ADD this button in XML)
        btnNotify = findViewById(R.id.btnNotify);

        // Create Notification Channel
        NotificationHelper.createChannel(this);

        // Permission (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        101);
            }
        }

        // 🔔 Button Click → Show Notification
        btnNotify.setOnClickListener(v -> showSchemeNotification());

        // 📘 EXAM
        cardExam.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity2.class);
            i.putExtra("category", "Examinations");
            startActivity(i);
        });

        // 🏛 GOV
        cardGovernment.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GovServicesActivity.class);
            startActivity(intent);
        });

        // 💳 BANKING
        cardBanking.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BankingActivity.class);
            startActivity(intent);
        });

        // 🌸 SCHEMES
        cardSchemes.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SchemesActivity.class);
            startActivity(intent);
        });
    }

    // 🔔 Notification Function
    private void showSchemeNotification() {

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, NotificationHelper.CHANNEL_ID)
                        .setSmallIcon(R.mipmap.ic_launcher)
                        .setContentTitle("New Scheme Available")
                        .setContentText("PM Scholarship Scheme 2026 is now live!")
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true);

        NotificationManager manager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        manager.notify(1, builder.build());
    }
}