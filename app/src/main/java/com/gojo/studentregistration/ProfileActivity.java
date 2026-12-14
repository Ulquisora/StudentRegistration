package com.gojo.studentregistration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView txtName, txtAddress, txtEmail, txtContact;
    Button btnConfirm;

    String name, address, email, contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtName = findViewById(R.id.txtName);
        txtAddress = findViewById(R.id.txtAddress);
        txtEmail = findViewById(R.id.txtEmail);
        txtContact = findViewById(R.id.txtContact);
        btnConfirm = findViewById(R.id.btnConfirm);

        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            name = bundle.getString("name", "");
            address = bundle.getString("address", "");
            email = bundle.getString("email", "");
            contact = bundle.getString("contact", "");
        }

        txtName.setText("Full Name: " + name);
        txtAddress.setText("Address: " + address);
        txtEmail.setText("Email: " + email);
        txtContact.setText("Contact Number: " + contact);

        btnConfirm.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    ConfirmationActivity.class
            );

            intent.putExtra("name", name);
            intent.putExtra("address", address);
            intent.putExtra("email", email);
            intent.putExtra("contact", contact);

            startActivity(intent);
        });
    }
}