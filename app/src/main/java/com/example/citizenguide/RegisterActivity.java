package com.example.citizenguide;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText name, district, state, mobile, email,age ,password,city;
    Button registerBtn;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        name = findViewById(R.id.etName);
        district = findViewById(R.id.etDistrict);
        state = findViewById(R.id.etState);
        mobile = findViewById(R.id.etMobile);
        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        age = findViewById(R.id.etAge);
        registerBtn = findViewById(R.id.btnRegister);


        registerBtn.setOnClickListener(v -> {

            boolean inserted = db.insertUser(
                    name.getText().toString(),
                    city.getText().toString(),
                    district.getText().toString(),
                    state.getText().toString(),
                    mobile.getText().toString(),
                    email.getText().toString(),
                    password.getText().toString()
            );

            if (inserted) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
            }
            if (inserted) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();

                // Go back to Login screen
                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}