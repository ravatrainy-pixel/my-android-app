package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class PassportActivity extends AppCompatActivity {

    Button btnPassportApply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_passport);

        btnPassportApply = findViewById(R.id.btnPassport);

        btnPassportApply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Open official passport website
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.passportindia.gov.in"));
                startActivity(intent);
            }
        });
    }
}