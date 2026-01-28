package com.example.simongame;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UsernameActivity extends AppCompatActivity {

    private EditText etUsername;
    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_username);

        etUsername = findViewById(R.id.etUsername);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            if (TextUtils.isEmpty(username)) {
                Toast.makeText(UsernameActivity.this, "Please enter your username", Toast.LENGTH_SHORT).show();
                return;
            }
            // Send username to GameActivity
            Intent intent = new Intent(UsernameActivity.this, GameActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
            finish();
        });
    }
}

