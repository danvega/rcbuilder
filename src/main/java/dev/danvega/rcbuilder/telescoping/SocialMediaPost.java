package dev.danvega.rcbuilder.telescoping;

import java.util.ArrayList;
import java.util.List;


/*
    // What do these parameters mean? Hard to read.
    SocialMediaPost post = new SocialMediaPost(
        "Check out my new tutorial!",
        "LinkedIn",
        "Dan Vega",
        List.of("Java", "SpringBoot"),
        null,  // no image, but I have to pass null
        true
    );
 */
public class SocialMediaPost {
    private String content;
    private String platform;
    private String author;
    private List<String> hashtags;
    private String imageUrl;
    private boolean scheduled;

    public SocialMediaPost(String content) {
        this(content, "Twitter");
    }

    public SocialMediaPost(String content, String platform) {
        this(content, platform, "Anonymous");
    }

    public SocialMediaPost(String content, String platform, String author) {
        this(content, platform, author, new ArrayList<>());
    }

    public SocialMediaPost(String content, String platform, String author, List<String> hashtags) {
        this(content, platform, author, hashtags, null);
    }

    public SocialMediaPost(String content, String platform, String author, List<String> hashtags, String imageUrl) {
        this(content, platform, author, hashtags, imageUrl, false);
    }

    public SocialMediaPost(String content, String platform, String author, List<String> hashtags, String imageUrl, boolean scheduled) {
        this.content = content;
        this.platform = platform;
        this.author = author;
        this.hashtags = hashtags;
        this.imageUrl = imageUrl;
        this.scheduled = scheduled;
    }
}
