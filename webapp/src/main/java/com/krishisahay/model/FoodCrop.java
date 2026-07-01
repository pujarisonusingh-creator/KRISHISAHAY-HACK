package com.krishisahay.model;

public class FoodCrop extends Crop {

    public FoodCrop(String name) {
        super("Food", name);
    }

    @Override
    public String recommendCrop(String soilType, String season, String budget) {
        // Simple rule-based recommendation for food crops
        if (soilType.equalsIgnoreCase("Loamy") && season.equalsIgnoreCase("Rabi")) {
            return "Wheat";
        }
        if (soilType.equalsIgnoreCase("Sandy") && season.equalsIgnoreCase("Summer")) {
            return "Millet";
        }
        return "Maize";
    }
}
