package com.harbitv.app;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.zxing.WriterException;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final long PAIRING_CODE_TTL_MS = 5 * 60 * 1000L;

    private LinearLayout pairingPanel;
    private ImageView qrCodeImageView;
    private TextView pairingDetailsTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MediaAdapter moviesAdapter = new MediaAdapter(this::openDetail);
        MediaAdapter seriesAdapter = new MediaAdapter(this::openDetail);
        MediaAdapter animeAdapter = new MediaAdapter(this::openDetail);

        setupRow(R.id.rv_latest_movies, moviesAdapter);
        setupRow(R.id.rv_latest_series, seriesAdapter);
        setupRow(R.id.rv_latest_anime, animeAdapter);

        pairingPanel = findViewById(R.id.panel_phone_pairing);
        qrCodeImageView = findViewById(R.id.iv_qr_code);
        pairingDetailsTextView = findViewById(R.id.tv_pairing_details);

        List<MediaItem> catalog = SampleMediaRepository.loadAll();
        moviesAdapter.submitList(MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_MOVIE));
        seriesAdapter.submitList(MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_SERIES));
        animeAdapter.submitList(MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_ANIME));

        Button btnAllMovies = findViewById(R.id.btn_all_movies);
        Button btnAllSeries = findViewById(R.id.btn_all_series);
        Button btnAllAnime = findViewById(R.id.btn_all_anime);
        Button btnPairPhone = findViewById(R.id.btn_pair_phone);

        btnAllMovies.setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_MOVIE, getString(R.string.latest_movies)));
        btnAllSeries.setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_SERIES, getString(R.string.latest_series)));
        btnAllAnime.setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_ANIME, getString(R.string.latest_anime)));
        btnPairPhone.setOnClickListener(v -> togglePhonePairing());
    }

    private void setupRow(int recyclerViewId, MediaAdapter adapter) {
        RecyclerView rv = findViewById(recyclerViewId);
        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rv.setAdapter(adapter);
        rv.setHasFixedSize(true);
    }

    private void openCategory(String category, String title) {
        Intent intent = new Intent(this, CategoryActivity.class);
        intent.putExtra(CategoryActivity.EXTRA_CATEGORY, category);
        intent.putExtra(CategoryActivity.EXTRA_TITLE, title);
        startActivity(intent);
    }

    private void openDetail(MediaItem item) {
        Intent intent = new Intent(this, MediaDetailActivity.class);
        intent.putExtra(MediaDetailActivity.EXTRA_MEDIA_ID, item.id);
        startActivity(intent);
    }

    private void togglePhonePairing() {
        if (pairingPanel.getVisibility() == View.VISIBLE) {
            pairingPanel.setVisibility(View.GONE);
            return;
        }
        // Fresh, short-lived code every time the panel opens (v3.1 hardcoded one).
        // NOTE: completing the pairing still needs a backend (or a local-network
        // service) that accepts this code from the phone app and links the devices.
        String pairCode = String.format(Locale.US, "%06d", new SecureRandom().nextInt(1_000_000));
        long expiresAt = System.currentTimeMillis() + PAIRING_CODE_TTL_MS;
        String payload = "harbitv://pair?code=" + pairCode + "&expires=" + expiresAt;
        try {
            int sizePx = Math.round(440 * getResources().getDisplayMetrics().density / 2f);
            Bitmap qrBitmap = QrCodeGenerator.generateQrBitmap(payload, sizePx);
            qrCodeImageView.setImageBitmap(qrBitmap);
            pairingDetailsTextView.setText(getString(R.string.pairing_code_format, pairCode));
            pairingPanel.setVisibility(View.VISIBLE);
        } catch (WriterException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}