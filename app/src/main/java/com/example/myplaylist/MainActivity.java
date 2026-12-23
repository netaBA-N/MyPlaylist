package com.example.myplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Song> songs = new ArrayList<>();
    ListView lvSongs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnOpen = findViewById(R.id.btnOpen);
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SongActivity.class);
                intent.putExtra("title", "Bohemian Rhapsody");
                intent.putExtra("artist", "Queen");
                startActivity(intent);
            }
        });

        Song test = new Song("Imagine", "John Lennon", "Pop", 183);
        Toast.makeText(this, test.getTitle() + " " + test.getDurationText(), Toast.LENGTH_LONG).show();
    }

    void loadSongs() {
        songs.add(new Song("Bohemian Rhapsody", "Queen", "Rock", 355));
        songs.add(new Song("Imagine", "John Lennon", "Pop", 183));
        songs.add(new Song("Billie Jean", "Michael Jackson", "Pop", 294));
        songs.add(new Song("Hotel California", "Eagles", "Rock", 390));
        songs.add(new Song("Shape of You", "Ed Sheeran", "Pop", 233));
        songs.add(new Song("Blinding Lights", "The Weeknd", "Pop", 200));
        songs.add(new Song("עטור מצחך", "אריק איינשטיין", "ישראלי", 240));
        songs.add(new Song("ירושלים של זהב", "נעמי שמר", "ישראלי", 210));
        songs.add(new Song("הללויה", "חלב ודבש", "ישראלי", 190));
        songs.add(new Song("אני ואתה", "אריק איינשטיין", "ישראלי", 180));
        songs.add(new Song("תתארו לכם", "שלמה ארצי", "ישראלי", 250));
        songs.add(new Song("מתנות קטנות", "רמי קלינשטיין", "ישראלי", 220));
    }
}