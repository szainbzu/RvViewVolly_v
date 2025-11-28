package com.example.rvviewvolley;

/**
 * Simple model class representing a Post returned by the JSON API.
 */
public class Post {
    private int userId;
    private int id;
    private String title;
    private String body;

    // Constructor
    public Post(int userId, int id, String title, String body) {
        this.userId = userId;
        this.id = id;
        this.title = title;
        this.body = body;
    }

    // Getters and setters

    /** Returns the user id of the post. */
    public int getUserId() {
        return userId;
    }

    /** Sets the user id. */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /** Returns the post id. */
    public int getId() {
        return id;
    }

    /** Sets the post id. */
    public void setId(int id) {
        this.id = id;
    }

    /** Returns the title of the post. */
    public String getTitle() {
        return title;
    }

    /** Sets the title of the post. */
    public void setTitle(String title) {
        this.title = title;
    }

    /** Returns the body of the post. */
    public String getBody() {
        return body;
    }

    /** Sets the body of the post. */
    public void setBody(String body) {
        this.body = body;
    }
}