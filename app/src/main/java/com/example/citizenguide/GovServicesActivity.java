package com.example.citizenguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class GovServicesActivity extends AppCompatActivity {

    Button aadhar, pan, passport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gov_services);

        aadhar = findViewById(R.id.aadhar);
        pan = findViewById(R.id.pan);
        passport = findViewById(R.id.Passport);

        aadhar.setOnClickListener(v ->
                startActivity(new Intent(this, AadharActivity.class)));

        pan.setOnClickListener(v ->
                startActivity(new Intent(this, PanActivity.class)));

        passport.setOnClickListener(v ->
                startActivity(new Intent(this, PassportActivity.class)));
    }
}