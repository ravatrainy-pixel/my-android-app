package com.example.citizenguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BankingActivity extends AppCompatActivity {

    Button kyc, account, atm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banking);

        kyc = findViewById(R.id.kyc);
        account = findViewById(R.id.account);
        atm = findViewById(R.id.atm);

        kyc.setOnClickListener(v ->
                startActivity(new Intent(BankingActivity.this, KYCActivity.class)));

        account.setOnClickListener(v ->
                startActivity(new Intent(BankingActivity.this, AccountActivity.class)));

        atm.setOnClickListener(v ->
                startActivity(new Intent(BankingActivity.this, ATMActivity.class)));
    }
}