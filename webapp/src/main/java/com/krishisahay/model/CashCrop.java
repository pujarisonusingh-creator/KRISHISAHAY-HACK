package com.krishisahay.model;

public class CashCrop extends Crop {

    public CashCrop(String name) {
        super("Cash", name);
    }

    @Override
    public String recommendCrop(String soilType, String season, String budget) {
        if (soilType.equalsIgnoreCase("Black") && season.equalsIgnoreCase("Kharif") && budget.equalsIgnoreCase("High")) {
            return "Cotton";
        }
        if (soilType.equalsIgnoreCase("Red") && season.equalsIgnoreCase("Kharif")) {
            return "Soybean";
        }
        return "Sugarcane";
    }
}
