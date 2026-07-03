package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ScholarshipActivity extends AppCompatActivity {

    Button btnApplyScholarship;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scholarship);

        btnApplyScholarship = findViewById(R.id.btnScholarship);

        btnApplyScholarship.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(ScholarshipActivity.this,
                        "Redirecting to Scholarship Portal...",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://scholarships.gov.in"));
                startActivity(intent);

                // Optional: Open another activity or link
                // Intent intent = new Intent(ScholarshipActivity.this, ApplyScholarshipActivity.class);
                // startActivity(intent);
            }
        });
    }
}