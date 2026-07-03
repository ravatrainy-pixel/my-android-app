package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SubsidyActivity extends AppCompatActivity {

    Button btnApplySubsidy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subsidy);

        btnApplySubsidy = findViewById(R.id.btnSubsidy);

        btnApplySubsidy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.india.gov.in"));
                startActivity(intent);

                // Option 1: Show message
                Toast.makeText(SubsidyActivity.this, "Redirecting to Subsidy Portal...", Toast.LENGTH_SHORT).show();

                // Option 2: Open new activity (if you create one)
                // Intent intent = new Intent(SubsidyActivity.this, ApplySubsidyActivity.class);
                // startActivity(intent);
            }
        });
    }
}