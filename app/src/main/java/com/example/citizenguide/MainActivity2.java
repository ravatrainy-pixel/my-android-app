package com.example.citizenguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    Button ssc, railway, upsc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        ssc = findViewById(R.id.ssc);
        railway = findViewById(R.id.railway);
        upsc = findViewById(R.id.upsc);

        // SSC / HSC click
        ssc.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, SSCActivity.class));
        });

        // Railway click
        railway.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, RailwayActivity.class));
        });

        // UPSC / GPSC click
        upsc.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, UPSCActivity.class));
        });
    }
}

