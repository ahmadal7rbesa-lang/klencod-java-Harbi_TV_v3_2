package com.harbitv.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MediaItem {
    public final String id;
    public final String title;
    public final String category;
    public final String releaseLabel;
    public final long sortTimestamp;
    @Nullable public final String description;
    /** Stream URL from your API. Null while the catalog is still sample data. */
    @Nullable public final String streamUrl;

    public MediaItem(@NonNull String id, @NonNull String title, @NonNull String category,
                     @NonNull String releaseLabel, long sortTimestamp) {
        this(id, title, category, releaseLabel, sortTimestamp, null, null);
    }

    public MediaItem(@NonNull String id, @NonNull String title, @NonNull String category,
                     @NonNull String releaseLabel, long sortTimestamp,
                     @Nullable String description, @Nullable String streamUrl) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.releaseLabel = releaseLabel;
        this.sortTimestamp = sortTimestamp;
        this.description = description;
        this.streamUrl = streamUrl;
    }
}
