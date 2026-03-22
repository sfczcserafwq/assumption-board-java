package com.assumptionboard.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AssumptionCard {
    private String id;
    private String title;
    private String description;
    private int confidence;
    private String impact;
    private double x;
    private double y;
    private double width;
    private double height;
    private List<String> tags;

    public AssumptionCard(String title, String description, int confidence, String impact) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.confidence = confidence;
        this.impact = impact;
        this.x = 0;
        this.y = 0;
        this.width = 200;
        this.height = 120;
        this.tags = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getConfidence() { return confidence; }
    public void setConfidence(int confidence) { this.confidence = Math.max(0, Math.min(100, confidence)); }
    public String getImpact() { return impact; }
    public void setImpact(String impact) { this.impact = impact; }
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
}