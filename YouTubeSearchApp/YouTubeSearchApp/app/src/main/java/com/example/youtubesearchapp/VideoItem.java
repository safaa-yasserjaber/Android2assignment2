package com.example.youtubesearchapp;

public class VideoItem {

    String title;
    String description;
    String publishTime;
    String channelTitle;
    String thumbnailUrl;
    String videoId;

    public VideoItem(String title, String description, String publishTime,
                     String channelTitle, String thumbnailUrl, String videoId) {

        this.title = title;
        this.description = description;
        this.publishTime = publishTime;
        this.channelTitle = channelTitle;
        this.thumbnailUrl = thumbnailUrl;
        this.videoId = videoId;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPublishTime() { return publishTime; }
    public String getChannelTitle() { return channelTitle; }
    public String getThumbnailUrl() { return thumbnailUrl; }
    public String getVideoId() { return videoId; }
}