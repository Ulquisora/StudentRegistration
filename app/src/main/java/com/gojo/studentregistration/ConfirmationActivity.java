package com.gojo.studentregistration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    TextView txtConfirmation, txtRegisteredName;
    Button btnShare, btnHome;

    String name, address, email, contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        txtConfirmation = findViewById(R.id.txtConfirmation);
        txtRegisteredName = findViewById(R.id.txtRegisteredName);
        btnShare = findViewById(R.id.btnShare);
        btnHome = findViewById(R.id.btnHome);

        Intent intent = getIntent();

        name = intent.getStringExtra("name");
        address = intent.getStringExtra("address");
        email = intent.getStringExtra("email");
        contact = intent.getStringExtra("contact");

        if (name == null) name = "";
        if (address == null) address = "";
        if (email == null) email = "";
        if (contact == null) contact = "";

        txtConfirmation.setText("Registration Complete!");
        txtRegisteredName.setText("Registered Student: " + name);

        btnShare.setOnClickListener(v -> {

            String summary =
                    "Student Registration Summary\n\n" +
                            "Full Name: " + name + "\n" +
                            "Address: " + address + "\n" +
                            "Email: " + email + "\n" +
                            "Contact Number: " + contact;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, summary);

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Registration Summary"
            ));
        });

        btnHome.setOnClickListener(v -> {

            Intent homeIntent = new Intent(
                    ConfirmationActivity.this,
                    MainActivity.class
            );

            homeIntent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(homeIntent);
            finish();
        });
    }
}