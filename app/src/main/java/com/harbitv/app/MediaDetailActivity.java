package com.harbitv.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/** Detail screen opened when a card is tapped / selected with the remote. */
public class MediaDetailActivity extends AppCompatActivity {

    public static final String EXTRA_MEDIA_ID = "extra_media_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media_detail);

        String mediaId = getIntent().getStringExtra(EXTRA_MEDIA_ID);
        MediaItem item = MediaCatalog.findById(SampleMediaRepository.loadAll(), mediaId);
        if (item == null) {
            finish();
            return;
        }

        TextView tvPoster = findViewById(R.id.tv_detail_poster);
        TextView tvTitle = findViewById(R.id.tv_detail_title);
        TextView tvMeta = findViewById(R.id.tv_detail_meta);
        TextView tvDescription = findViewById(R.id.tv_detail_description);
        Button btnPlay = findViewById(R.id.btn_play);

        tvPoster.setText(item.title.isEmpty() ? "?" : item.title.substring(0, 1));
        tvTitle.setText(item.title);
        tvMeta.setText(categoryLabel(item.category) + "  •  " + item.releaseLabel);
        tvDescription.setText(item.description != null
                ? item.description
                : getString(R.string.sample_description));

        btnPlay.setOnClickListener(v -> {
            if (item.streamUrl == null || item.streamUrl.isEmpty()) {
                Toast.makeText(this, R.string.no_stream_yet, Toast.LENGTH_LONG).show();
            } else {
                // TODO: open your player (e.g. Media3/ExoPlayer) with item.streamUrl.
                Toast.makeText(this, item.streamUrl, Toast.LENGTH_LONG).show();
            }
        });
        btnPlay.requestFocus();
    }

    private String categoryLabel(String category) {
        if (MediaCatalog.CATEGORY_SERIES.equals(category)) {
            return getString(R.string.category_series);
        }
        if (MediaCatalog.CATEGORY_ANIME.equals(category)) {
            return getString(R.string.category_anime);
        }
        return getString(R.string.category_movie);
    }
}
