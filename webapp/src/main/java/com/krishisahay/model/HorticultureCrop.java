package com.krishisahay.model;

public class HorticultureCrop extends Crop {

    public HorticultureCrop(String name) {
        super("Horticulture", name);
    }

    @Override
    public String recommendCrop(String soilType, String season, String budget) {
        if (soilType.equalsIgnoreCase("Loamy") && season.equalsIgnoreCase("Summer")) {
            return "Tomato";
        }
        if (soilType.equalsIgnoreCase("Red") && season.equalsIgnoreCase("Rabi")) {
            return "Potato";
        }
        return "Apple";
    }
}
