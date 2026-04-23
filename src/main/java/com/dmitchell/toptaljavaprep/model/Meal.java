package com.dmitchell.toptaljavaprep.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Meal {
    private int id;

    @JsonProperty("user_id")
    private String userId;

    private String name;
    private double calories;
    private double protein;

    @JsonProperty("date_consumed")
    private String dateConsumed;

    private String type;

    public Meal() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }

    public String getDateConsumed() { return dateConsumed; }
    public void setDateConsumed(String dateConsumed) { this.dateConsumed = dateConsumed; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}