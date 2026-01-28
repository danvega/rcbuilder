package dev.danvega.rcbuilder.bean;

import java.util.List;

/*
    // Object is mutable and could be in an inconsistent state
    SocialMediaPost post = new SocialMediaPost();
    post.setContent("Check out my new tutorial!");
    post.setPlatform("LinkedIn");
    post.setAuthor("Dan Vega");
    post.setHashtags(List.of("Java", "SpringBoot"));
    post.setScheduled(true);

 */
public class SocialMediaPost {

    private String content;
    private String platform;
    private String author;
    private List<String> hashtags;
    private String imageUrl;
    private boolean scheduled;

    public SocialMediaPost() {}

    public void setContent(String content) { this.content = content; }
    public void setPlatform(String platform) { this.platform = platform; }
    public void setAuthor(String author) { this.author = author; }
    public void setHashtags(List<String> hashtags) { this.hashtags = hashtags; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setScheduled(boolean scheduled) { this.scheduled = scheduled; }

    public String getContent() {
        return content;
    }

    public String getPlatform() {
        return platform;
    }

    public String getAuthor() {
        return author;
    }

    public List<String> getHashtags() {
        return hashtags;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isScheduled() {
        return scheduled;
    }
}
