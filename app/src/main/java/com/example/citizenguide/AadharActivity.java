package com.example.citizenguide; // ✅ keep same as your project package

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AadharActivity extends AppCompatActivity {

    Button btnApplyAadhaar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aadhar); // ✅ make sure XML name is same

        // 🔗 connect button ID
        btnApplyAadhaar = findViewById(R.id.btnAadhar);

        // 🔘 button click
        btnApplyAadhaar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 🌐 open official UIDAI website
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://uidai.gov.in/"));
                startActivity(intent);
            }
        });
    }
}

