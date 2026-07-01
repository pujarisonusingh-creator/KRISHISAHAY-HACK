package com.krishisahay.model;

public class Recommendation {
    private int id;
    private String farmerName;
    private String soilType;
    private String season;
    private String budget;
    private String crop;
    private String yieldPrediction;
    private String createdAt;

    public Recommendation() {}

    public Recommendation(String farmerName, String soilType, String season, String budget, String crop, String yieldPrediction) {
        this.farmerName = farmerName;
        this.soilType = soilType;
        this.season = season;
        this.budget = budget;
        this.crop = crop;
        this.yieldPrediction = yieldPrediction;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getCrop() {
        return crop;
    }

    public void setCrop(String crop) {
        this.crop = crop;
    }

    public String getYieldPrediction() {
        return yieldPrediction;
    }

    public void setYieldPrediction(String yieldPrediction) {
        this.yieldPrediction = yieldPrediction;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
