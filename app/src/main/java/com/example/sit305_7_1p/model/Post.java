package com.example.sit305_7_1p.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Post implements Serializable {
    private int id;
    private String type;
    private String name;
    private String phone;
    private String description;
    private String timeStamp;
    private String location;
    private String category;
    private String imageURL;

    public Post(String type,
                String name,
                String phone,
                String description,
                String timeStamp,
                String location,
                String category,
                String imageURL) {
        this.type = type;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.timeStamp = timeStamp;
        this.location = location;
        this.category = category;
        this.imageURL = imageURL;
    }
    public Post(int id,
                String type,
                String name,
                String phone,
                String description,
                String timeStamp,
                String location,
                String category,
                String imageURL) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.phone = phone;
        this.description = description;
        this.timeStamp = timeStamp;
        this.location = location;
        this.category = category;
        this.imageURL = imageURL;
    }

    public Post() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }
}


