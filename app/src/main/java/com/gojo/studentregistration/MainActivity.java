package com.gojo.studentregistration;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtAddress, edtEmail, edtContact;
    EditText edtPassword, edtConfirmPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtAddress = findViewById(R.id.edtAddress);
        edtEmail = findViewById(R.id.edtEmail);
        edtContact = findViewById(R.id.edtContact);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            if (name.isEmpty() || address.isEmpty() ||
                    email.isEmpty() || contact.isEmpty() ||
                    password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(this,
                        "Please fill in all fields!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Enter a valid email address");
                return;
            }

            if (!password.equals(confirmPassword)) {
                edtConfirmPassword.setError("Passwords do not match!");
                return;
            }

            Bundle bundle = new Bundle();
            bundle.putString("name", name);
            bundle.putString("address", address);
            bundle.putString("email", email);
            bundle.putString("contact", contact);

            Intent intent = new Intent(
                    MainActivity.this,
                    ProfileActivity.class
            );

            intent.putExtras(bundle);
            startActivity(intent);

        });
    }
}