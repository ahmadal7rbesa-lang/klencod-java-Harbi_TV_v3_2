package com.harbitv.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/** Full grid for one category (replaces the Toast that "show all" used in v3.1). */
public class CategoryActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY = "extra_category";
    public static final String EXTRA_TITLE = "extra_title";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String category = getIntent().getStringExtra(EXTRA_CATEGORY);
        String title = getIntent().getStringExtra(EXTRA_TITLE);

        TextView tvTitle = findViewById(R.id.tv_category_title);
        tvTitle.setText(title != null ? title : getString(R.string.app_name));

        MediaAdapter adapter = new MediaAdapter(item -> {
            Intent intent = new Intent(this, MediaDetailActivity.class);
            intent.putExtra(MediaDetailActivity.EXTRA_MEDIA_ID, item.id);
            startActivity(intent);
        });

        RecyclerView rv = findViewById(R.id.rv_category);
        rv.setLayoutManager(new GridLayoutManager(this, 5));
        rv.setAdapter(adapter);

        List<MediaItem> items = MediaCatalog.byCategoryNewestFirst(
                SampleMediaRepository.loadAll(), category);
        adapter.submitList(items);
    }
}
