package com.example.citizenguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AccountActivity extends AppCompatActivity {

    Button btnOpenAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        btnOpenAccount = findViewById(R.id.btnOpenAccount);

        btnOpenAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Open bank website (example SBI)
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://www.onlinesbi.sbi"));
                startActivity(intent);
            }
        });
    }
}