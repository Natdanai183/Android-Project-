package termproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import termproject.R;

public class MainActivity1 extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;
    private Button buttonLogin;
    private TextView textViewRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        textViewRegister = findViewById(R.id.textViewRegister);

        buttonLogin.setOnClickListener(v -> {
            String emailInput = editTextEmail.getText().toString();
            String passwordInput = editTextPassword.getText().toString();

            SharedPreferences preferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String savedEmail = preferences.getString("email", "");
            String savedPassword = preferences.getString("password", "");

            if (emailInput.equals(savedEmail) && passwordInput.equals(savedPassword) && !savedEmail.isEmpty()) {
                Toast.makeText(MainActivity1.this, "Login Successful", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity1.this, MainActivity2.class);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity1.this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
            }
        });

        textViewRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity1.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
