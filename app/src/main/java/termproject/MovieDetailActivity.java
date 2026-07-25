package termproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import termproject.R;

public class MovieDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_detail);

        ImageView ivPoster = findViewById(R.id.ivDetailPoster);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        TextView tvRatingText = findViewById(R.id.tvRatingText);
        Button btnBack = findViewById(R.id.btnBack);

        // รับข้อมูลจาก Intent
        String title = getIntent().getStringExtra("movie_title");
        int imageResId = getIntent().getIntExtra("movie_image", R.mipmap.ic_launcher);
        String description = getIntent().getStringExtra("movie_description");
        float rating = getIntent().getFloatExtra("movie_rating", 0f);

        tvTitle.setText(title);
        ivPoster.setImageResource(imageResId);
        tvDescription.setText(description);
        ratingBar.setRating(rating);
        tvRatingText.setText("คะแนน: " + rating + "/5");

        btnBack.setOnClickListener(v -> finish());
    }
}
