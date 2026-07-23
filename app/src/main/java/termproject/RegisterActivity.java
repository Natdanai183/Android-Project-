package termproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import termproject.R;

public class RegisterActivity extends AppCompatActivity {

    private EditText editTextRegEmail, editTextRegPassword;
    private Button buttonRegisterConfirm;
    private TextView textViewBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editTextRegEmail = findViewById(R.id.editTextRegEmail);
        editTextRegPassword = findViewById(R.id.editTextRegPassword);
        buttonRegisterConfirm = findViewById(R.id.buttonRegisterConfirm);
        textViewBackToLogin = findViewById(R.id.textViewBackToLogin);

        buttonRegisterConfirm.setOnClickListener(v -> {
            String email = editTextRegEmail.getText().toString();
            String password = editTextRegPassword.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบ", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences preferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("email", email);
                editor.putString("password", password);
                editor.apply();

                Toast.makeText(this, "สมัครสมาชิกสำเร็จ", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        textViewBackToLogin.setOnClickListener(v -> finish());
    }
}
