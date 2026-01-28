package dev.danvega.rcbuilder.builder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*

    The Builder pattern separates the construction of a complex object from its representation, allowing
    you to create different configurations step by step while keeping the final object immutable.

    // usage
    SocialMediaPost post = new SocialMediaPost.Builder("Check out my new Spring Boot tutorial!")
            .platform("LinkedIn")
            .author("Dan Vega")
            .hashtags("Java", "SpringBoot", "Tutorial")
            .imageUrl("https://example.com/thumbnail.png")
            .scheduled(true)
            .build();
 */
public class SocialMediaPost {
    private final String content;
    private final String platform;
    private final String author;
    private final List<String> hashtags;
    private final String imageUrl;
    private final boolean scheduled;

    private SocialMediaPost(Builder builder) {
        this.content = builder.content;
        this.platform = builder.platform;
        this.author = builder.author;
        this.hashtags = builder.hashtags;
        this.imageUrl = builder.imageUrl;
        this.scheduled = builder.scheduled;
    }

    public static class Builder {
        // Required
        private final String content;

        // Optional with defaults
        private String platform = "Twitter";
        private String author = "Anonymous";
        private List<String> hashtags = new ArrayList<>();
        private String imageUrl = null;
        private boolean scheduled = false;

        public Builder(String content) {
            this.content = content;
        }

        public Builder platform(String platform) {
            this.platform = platform;
            return this;
        }

        public Builder author(String author) {
            this.author = author;
            return this;
        }

        public Builder hashtags(String... tags) {
            this.hashtags = Arrays.asList(tags);
            return this;
        }

        public Builder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public Builder scheduled(boolean scheduled) {
            this.scheduled = scheduled;
            return this;
        }

        public SocialMediaPost build() {
            return new SocialMediaPost(this);
        }
    }

    @Override
    public String toString() {
        return "SocialMediaPost{" +
                "content='" + content + '\'' +
                ", platform='" + platform + '\'' +
                ", author='" + author + '\'' +
                ", hashtags=" + hashtags +
                ", imageUrl='" + imageUrl + '\'' +
                ", scheduled=" + scheduled +
                '}';
    }
}
