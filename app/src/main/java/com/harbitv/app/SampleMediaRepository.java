package com.harbitv.app;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/**
 * Sample catalog so the UI can be developed before the backend exists.
 * Replace {@link #loadAll()} with your API call (and add the INTERNET
 * permission back to the manifest) when the server is ready.
 */
public final class SampleMediaRepository {

    private SampleMediaRepository() {}

    @NonNull
    public static List<MediaItem> loadAll() {
        List<MediaItem> list = new ArrayList<>();
        list.add(new MediaItem("m1", "فلم مطاردة الفجر", MediaCatalog.CATEGORY_MOVIE, "2026-12", 20261201L));
        list.add(new MediaItem("m2", "فلم ظل الصحراء", MediaCatalog.CATEGORY_MOVIE, "2026-08", 20260815L));
        list.add(new MediaItem("m3", "فلم الشيفرة الأخيرة", MediaCatalog.CATEGORY_MOVIE, "2025-11", 20251110L));
        list.add(new MediaItem("m4", "فلم مدينة الرماد", MediaCatalog.CATEGORY_MOVIE, "2024-05", 20240520L));

        list.add(new MediaItem("s1", "مسلسل حافة الليل - ح12", MediaCatalog.CATEGORY_SERIES, "2026-12", 20261212L));
        list.add(new MediaItem("s2", "مسلسل ملفات المجهول", MediaCatalog.CATEGORY_SERIES, "2026-07", 20260705L));
        list.add(new MediaItem("s3", "مسلسل طريق العودة", MediaCatalog.CATEGORY_SERIES, "2025-03", 20250318L));

        list.add(new MediaItem("a1", "أنمي نصل السماء - ح09", MediaCatalog.CATEGORY_ANIME, "2026-12", 20261214L));
        list.add(new MediaItem("a2", "أنمي حراس الشفق", MediaCatalog.CATEGORY_ANIME, "2026-09", 20260922L));
        list.add(new MediaItem("a3", "أنمي بوابة الزمن", MediaCatalog.CATEGORY_ANIME, "2025-01", 20250114L));
        return list;
    }
}
