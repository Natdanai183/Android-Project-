package termproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageView ivProfileLarge;
    private TextView tvProfileTitle;
    private SharedPreferences prefs;

    private final ActivityResultLauncher<String> mGetContent = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    ivProfileLarge.setImageURI(uri);
                    // บันทึก URI ของรูปภาพลง SharedPreferences
                    prefs.edit().putString("profile_uri", uri.toString()).apply();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ivProfileLarge = findViewById(R.id.ivProfileLarge);
        tvProfileTitle = findViewById(R.id.tvProfileTitle);
        TextView tvEmail = findViewById(R.id.tvProfileEmail);
        TextView tvCountry = findViewById(R.id.tvProfileCountry);
        TextView tvGender = findViewById(R.id.tvProfileGender);
        Button btnBack = findViewById(R.id.btnProfileBack);
        Button btnLogout = findViewById(R.id.btnProfileLogout);

        prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        
        // แสดงชื่อเล่นที่ตั้งไว้
        String nickname = prefs.getString("nickname", "User Profile");
        tvProfileTitle.setText(nickname);
        
        tvEmail.setText(prefs.getString("email", "N/A"));
        tvCountry.setText(prefs.getString("country", "N/A"));
        tvGender.setText(prefs.getString("gender", "N/A"));

        // โหลดรูปโปรไฟล์ที่บันทึกไว้ (ถ้ามี)
        String savedUri = prefs.getString("profile_uri", null);
        if (savedUri != null) {
            ivProfileLarge.setImageURI(Uri.parse(savedUri));
        } else {
            ivProfileLarge.setImageResource(R.drawable.movie_spiderman_brandnewday);
        }

        // กดที่การ์ดรูปภาพเพื่อเปลี่ยนรูป
        findViewById(R.id.cardProfileChange).setOnClickListener(v -> {
            mGetContent.launch("image/*");
        });

        btnBack.setOnClickListener(v -> finish());

        btnLogout.setOnClickListener(v -> {
            stopService(new Intent(this, BackgroundMusicService.class));
            Intent intent = new Intent(this, MainActivity1.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
