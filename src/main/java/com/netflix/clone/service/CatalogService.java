package com.netflix.clone.service;

import com.netflix.clone.model.MediaItem;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CatalogService {

    public static final String S3_VIDEO_URL = "https://bucket-414061810706-us-east-1-an.s3.us-east-1.amazonaws.com/homelander.mp4";

    private final MediaItem singleVideo;

    public CatalogService() {
        // Single exclusive video showcase for imBetter flix
        this.singleVideo = new MediaItem(
            "homelander-exclusive",
            "Homelander: Unfiltered",
            "exclusive",
            "https://images.unsplash.com/photo-1563089145-599997674d42?auto=format&fit=crop&w=800&q=80",
            S3_VIDEO_URL,
            "99% Match",
            "18+",
            Collections.singletonList("Superhero • Action • Dark"),
            "Experience the ultimate power. Stream the exclusive Homelander showcase directly from AWS Cloud infrastructure on imBetter flix.",
            true, 1
        );
    }

    public MediaItem getSingleVideo() {
        return singleVideo;
    }

    public List<MediaItem> getAllCatalog() {
        return Collections.singletonList(singleVideo);
    }
}
