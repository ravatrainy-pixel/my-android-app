package com.example.citizenguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SchemesActivity extends AppCompatActivity {

    Button pm, scholarship, subsidy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schemesactivity);

        pm = findViewById(R.id.pm);
        scholarship = findViewById(R.id.scholarship);
        subsidy = findViewById(R.id.Subsidy);

        pm.setOnClickListener(v ->
                startActivity(new Intent(this, PMActivity.class)));

        scholarship.setOnClickListener(v ->
                startActivity(new Intent(this, ScholarshipActivity.class)));

        subsidy.setOnClickListener(v ->
                startActivity(new Intent(this, SubsidyActivity.class)));
    }
}