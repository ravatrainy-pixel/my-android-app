package com.example.citizenguide;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SSCActivity extends AppCompatActivity {

    Button btnApplySSC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sscactivity);

        btnApplySSC = findViewById(R.id.btnSSCApply);

        btnApplySSC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://ssc.nic.in"));
                startActivity(intent);
            }
        });
    }
}