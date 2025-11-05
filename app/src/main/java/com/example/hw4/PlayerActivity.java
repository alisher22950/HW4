package com.example.hw4;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.VideoView;
import android.net.Uri;
import android.widget.MediaController;

public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        TextView titleView = findViewById(R.id.video_title_player);
        VideoView videoView = findViewById(R.id.video_view);

        // Получаем данные
        String title = getIntent().getStringExtra("title");
        titleView.setText(title);

        // Воспроизведение локального видео из raw/
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" );
        videoView.setVideoURI(videoUri);

        MediaController mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        videoView.start();
    }
}

