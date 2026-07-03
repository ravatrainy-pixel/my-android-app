package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.citizenguide.R;

public class RailwayActivity extends AppCompatActivity {

    Button btnApplyRailway;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_railway);

        btnApplyRailway = findViewById(R.id.btnRailwayApply);

        btnApplyRailway.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.rrbcdg.gov.in"));
                startActivity(intent);
            }
        });
    }
}