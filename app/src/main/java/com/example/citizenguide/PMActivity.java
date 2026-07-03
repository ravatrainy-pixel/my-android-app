package com.example.citizenguide;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PMActivity extends AppCompatActivity {

    Button btnApplyPM;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pmactivity);

        btnApplyPM = findViewById(R.id.btnPMYojana);

        btnApplyPM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(PMActivity.this,
                        "Opening Government Schemes...",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://pmindia.gov.in"));
                startActivity(intent);
                // Optional: open website or new activity
                // Intent intent = new Intent(PMActivity.this, SchemeListActivity.class);
                // startActivity(intent);
            }
        });
    }
}