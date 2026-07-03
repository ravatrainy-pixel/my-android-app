package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ATMActivity extends AppCompatActivity {

    Button btnATMHelp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atmactivity);

        btnATMHelp = findViewById(R.id.btnATM);

        btnATMHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Opens Google Maps to find nearby ATM
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.google.com/maps/search/ATM+near+me"));
                startActivity(intent);
            }
        });
    }
}