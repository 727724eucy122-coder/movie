package com.netflix.clone.model;

import java.util.List;

public class MediaItem {
    private String id;
    private String title;
    private String category;
    private String image;
    private String videoUrl;
    private String match;
    private String rating;
    private List<String> tags;
    private String synopsis;
    private boolean isTop10;
    private int top10Rank;

    public MediaItem() {}

    public MediaItem(String id, String title, String category, String image, String videoUrl, 
                     String match, String rating, List<String> tags, String synopsis, 
                     boolean isTop10, int top10Rank) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.image = image;
        this.videoUrl = videoUrl;
        this.match = match;
        this.rating = rating;
        this.tags = tags;
        this.synopsis = synopsis;
        this.isTop10 = isTop10;
        this.top10Rank = top10Rank;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getMatch() { return match; }
    public void setMatch(String match) { this.match = match; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public boolean isTop10() { return isTop10; }
    public void setTop10(boolean top10) { isTop10 = top10; }

    public int getTop10Rank() { return top10Rank; }
    public void setTop10Rank(int top10Rank) { this.top10Rank = top10Rank; }
}
