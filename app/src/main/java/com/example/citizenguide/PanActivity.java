package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class PanActivity extends AppCompatActivity {

    Button btnPanApply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pan);

        btnPanApply = findViewById(R.id.btnPan);

        btnPanApply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Open PAN official site
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.onlineservices.nsdl.com/paam/endUserRegisterContact.html"));
                startActivity(intent);
            }
        });
    }
}