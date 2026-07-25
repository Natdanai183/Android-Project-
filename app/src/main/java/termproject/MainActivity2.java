package termproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // --- Setup Movie List with Titles and Details ---
        RecyclerView rvMoviesGrid = findViewById(R.id.rvMovies1);
        List<Movie> movieList = new ArrayList<>();
        
        String sampleDesc = "นี่คือรายละเอียดของภาพยนตร์เรื่องนี้อย่างย่อ ซึ่งประกอบไปด้วยเนื้อหาที่น่าสนใจ นักแสดงนำที่ยอดเยี่ยม และทีมงานสร้างคุณภาพที่จะทำให้คุณประทับใจตลอดการรับชม";

        movieList.add(new Movie("Spider-Man: Brand New Day", R.drawable.movie_spiderman, "เรื่องย่อ\n\nหลังจากเหตุการณ์ที่ทำให้ทุกคนบนโลกลืมตัวตนของ Peter Parker ชีวิตของเขาก็เปลี่ยนไปโดยสิ้นเชิง ไม่มีใครจำเขาได้อีก แม้แต่คนที่เขารัก เขาจึงต้องเริ่มต้นชีวิตใหม่ในนิวยอร์กในฐานะ Spider-Man เพียงลำพัง\n\nแต่ความสงบอยู่ได้ไม่นาน เมื่ออาชญากรรมรูปแบบใหม่เริ่มเกิดขึ้นทั่วเมือง พร้อมกับการปรากฏตัวของศัตรูปริศนาที่มีเป้าหมายทำลาย Spider-Man โดยเฉพาะ Peter ต้องเรียนรู้ว่าการเป็นฮีโร่ไม่ได้หมายถึงการมีคนจดจำเสมอไป แต่คือการปกป้องผู้คน แม้ไม่มีใครรู้ว่าเขาเป็นใคร", 5.0f));
        movieList.add(new Movie("The Odyssey", R.drawable.movie_odyssey, "เรื่องย่อ\n\nหลังสงครามกรุงทรอยสิ้นสุดลง วีรบุรุษผู้ยิ่งใหญ่ \"โอดิสเซียส\" ออกเดินทางกลับบ้านสู่เกาะอิธากา แต่การเดินทางกลับไม่ใช่เรื่องง่าย เมื่อเหล่าทวยเทพและคำสาปโบราณขัดขวางทุกย่างก้าว\n\nระหว่างทาง เขาต้องเผชิญหน้ากับไซคลอปส์ ยักษ์กินคน ไไซเรนที่ล่อลวงนักเดินเรือ แม่มดเซอร์ซี และสัตว์ประหลาดแห่งท้องทะเล การเดินทางอันยาวนานทำให้เขาต้องเสียสละทั้งมิตรสหายและความหวัง ก่อนจะได้กลับไปพบครอบครัวที่รอคอยเขามานาน", 5.0f));
        movieList.add(new Movie("Jurassic World: Rebirth", R.drawable.movie_jurassic, "หลายปีหลังจากเหตุการณ์ Jurassic World มนุษย์พยายามอยู่ร่วมกับไดโนเสาร์ที่หลงเหลืออยู่ แต่เมื่อมีการค้นพบเกาะลับซึ่งเต็มไปด้วยสิ่งมีชีวิตสายพันธุ์ใหม่ ทีมสำรวจจึงออกเดินทางเพื่อค้นหาความจริง ก่อนจะพบว่าการทดลองทางพันธุกรรมครั้งใหม่ได้สร้างสิ่งมีชีวิตที่อันตรายกว่าไดโนเสาร์ทุกสายพันธุ์ และการเอาชีวิตรอดคือทางเลือกเดียวของพวกเขา", 4.5f));
        movieList.add(new Movie("Avengers: Doomsday", R.drawable.movie_avengers, "เมื่อ Doctor Doom ก้าวขึ้นมาเป็นภัยคุกคามที่ยิ่งใหญ่ที่สุดของจักรวาล Marvel เหล่า Avengers จึงต้องกลับมารวมตัวกันอีกครั้ง ฮีโร่จากหลายจักรวาลต้องร่วมมือกันต่อสู้กับสงครามที่อาจทำให้ทุกจักรวาลล่มสลาย ความขัดแย้งครั้งนี้จะทดสอบทั้งมิตรภาพ ความเสียสละ และอนาคตของเหล่าซูเปอร์ฮีโร่", 5.0f));
        movieList.add(new Movie("Toy Story 5", R.drawable.movie_toystory, "เมื่อโลกเปลี่ยนไป ของเล่นแบบดั้งเดิมเริ่มถูกแทนที่ด้วยเทคโนโลยีสมัยใหม่ วูดดี้ บัซ ไลท์เยียร์ และผองเพื่อนต้องค้นหาความหมายใหม่ของการเป็น \"ของเล่น\" การผจญภัยครั้งนี้จะพาพวกเขาไปพบเพื่อนใหม่ เผชิญอุปสรรคครั้งใหญ่ และพิสูจน์ว่ามิตรภาพไม่มีวันหมดอายุ", 5.0f));
        movieList.add(new Movie("Shrek 5", R.drawable.movie_shrek, "เชร็คใช้ชีวิตอย่างสงบกับฟิโอน่าและลูก ๆ จนกระทั่งอาณาจักร Far Far Away ต้องเผชิญภัยคุกคามครั้งใหม่ เชร็ค ดองกี้ พุซ อิน บู๊ทส์ และผองเพื่อนจึงต้องออกเดินทางอีกครั้ง พร้อมการผจญภัยสุดฮา การต่อสู้ และบทเรียนเกี่ยวกับครอบครัวและมิตรภาพ", 5.0f));
        movieList.add(new Movie("Moana (Live Action)", R.drawable.movie_moana, "โมอานาได้รับภารกิจครั้งใหม่จากท้องทะเล หลังจากเกาะต่าง ๆ เริ่มถูกพลังลึกลับคุกคาม เธอจึงต้องออกเดินทางอีกครั้งพร้อมเมาอิ ระหว่างการผจญภัย โมอานาจะได้ค้นพบดินแดนที่ไม่เคยมีใครไปถึง เผชิญสัตว์ทะเลยักษ์ และเรียนรู้ว่าความกล้าหาญที่แท้จริงไม่ได้อยู่ที่พลัง แต่คือการเสียสละเพื่อผู้อื่น", 4.4f));
        movieList.add(new Movie("Resident Evil", R.drawable.movie_residentevil, "การทดลองลับของบริษัท Umbrella เกิดความผิดพลาด ทำให้ไวรัสร้ายแพร่กระจายไปทั่วเมือง ผู้คนกลายเป็นซอมบี้และสัตว์ประหลาด กลุ่มผู้รอดชีวิตต้องฝ่าฝูงซอมบี้ ค้นหาความจริงเบื้องหลังไวรัส และต่อสู้กับอาวุธชีวภาพที่อันตราย ก่อนที่มนุษยชาติจะสูญสิ้น", 4.2f));
        movieList.add(new Movie("Evil Dead Burn", R.drawable.movie_evildead, "เมื่อกลุ่มเพื่อนเดินทางไปยังบ้านร้างกลางป่า พวกเขาค้นพบหนังสือโบราณที่ถูกผนึกไว้ และเผลอปลดปล่อยปีศาจจากโลกแห่งความมืดออกมา ทีละคนเริ่มถูกสิงและกลายเป็นปีศาจกระหายเลือด ผู้รอดชีวิตต้องหาทางหยุดคำสาปและเอาชีวิตรอดจากคืนที่เต็มไปด้วยความสยอง ก่อนที่ทุกอย่างจะสายเกินไป", 4.3f));
        movieList.add(new Movie("The Backrooms", R.drawable.movie_backrooms, "เมื่อชายหนุ่มคนหนึ่งหลุดเข้าไปในสถานที่ลึกลับที่เรียกว่า The Backrooms จากเหตุการณ์ที่ไม่สามารถอธิบายได้ เขาพบว่าตัวเองติดอยู่ในเขาวงกตของห้องสำนักงานสีเหลืองที่ดูไม่มีที่สิ้นสุด ระหว่างพยายามหาทางออก เขาเริ่มค้นพบว่าภายในไม่ได้มีเพียงห้องว่างเปล่า แต่ยังมีสิ่งมีชีวิตลึกลับที่คอยไล่ล่าผู้ที่หลงเข้ามา", 4.4f));
        movieList.add(new Movie("Obsession", R.drawable.movie_obsession, "ชายหนุ่มผู้ใช้ชีวิตเรียบง่ายได้พบกับหญิงสาวคนหนึ่งโดยบังเอิญ แต่ยิ่งเขาพยายามเข้าใกล้ เธอกลับยิ่งมีปริศนามากขึ้น จากความหลงใหล กลายเป็นความหมกมุ่น เขาเริ่มสืบค้นอดีตของเธอ และค้นพบความจริงที่เชื่อมโยงกับคดีฆาตกรรม", 4.0f));
        movieList.add(new Movie("Minions & Monsters", R.drawable.movie_minions, "เหล่ามินเนียนจอมป่วนได้รับภารกิจครั้งใหม่ เมื่อโลกถูกคุกคามโดยสัตว์ประหลาดจากการทดลองผิดพลาด แม้จะสร้างแต่ความวุ่นวาย แต่พวกเขาต้องร่วมมือกันช่วยเหลือผู้คน พร้อมสร้างเสียงหัวเราะและความฮาแบบไม่หยุดตลอดการผจญภัย", 4.2f));

        rvMoviesGrid.setLayoutManager(new GridLayoutManager(this, 3));
        rvMoviesGrid.setAdapter(new MovieAdapter(movieList));

        // --- Setup User Info ---
        TextView tvUserEmail = findViewById(R.id.tvUserEmail);
        TextView tvUserCountry = findViewById(R.id.tvUserCountry);
        TextView tvUserGender = findViewById(R.id.tvUserGender);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String email = prefs.getString("email", "N/A");
        String country = prefs.getString("country", "N/A");
        String gender = prefs.getString("gender", "N/A");

        tvUserEmail.setText("Email: " + email);
        tvUserCountry.setText("Country: " + country);
        tvUserGender.setText("Gender: " + gender);

        // --- Buttons ---
        findViewById(R.id.cardTopic3).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, MainActivity3.class));
        });

        findViewById(R.id.cardTopic4).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, MainActivity4.class));
        });

        findViewById(R.id.buttonLogout).setOnClickListener(v -> {
            Toast.makeText(MainActivity2.this, "Logout Successful", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity2.this, MainActivity1.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
