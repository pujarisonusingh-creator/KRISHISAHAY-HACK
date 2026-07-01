package com.krishisahay.service;

import com.krishisahay.exception.InvalidSoilException;
import com.krishisahay.exception.MissingBudgetException;
import com.krishisahay.model.*;
import com.krishisahay.repository.RecommendationRepository;
import com.krishisahay.thread.FarmerRequestThread;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class RecommendationService {

    private final RecommendationRepository repository;

    public RecommendationService(RecommendationRepository repository) {
        this.repository = repository;
    }

    public Recommendation processFarmerRequest(FarmerRequest request)
            throws InvalidSoilException, MissingBudgetException {
        validateRequest(request);

        Crop crop = chooseCropCategory(request);
        String recommendedCrop = crop.recommendCrop(request.getSoilType(), request.getSeason(), request.getBudget());
        YieldLevel yieldLevel = computeYield(request, recommendedCrop);

        Recommendation recommendation = new Recommendation(
                request.getFarmerName(),
                request.getSoilType(),
                request.getSeason(),
                request.getBudget(),
                recommendedCrop,
                yieldLevel.name()
        );

        try {
            repository.save(recommendation);
        } catch (SQLException e) {
            throw new RuntimeException("Database save failed", e);
        }

        FarmerRequestThread thread = new FarmerRequestThread(request, recommendedCrop, yieldLevel);
        thread.start();
        return recommendation;
    }

    public List<Recommendation> getHistory() {
        try {
            return repository.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Unable to load history", e);
        }
    }

    public void deleteRecommendation(int id) {
        try {
            repository.deleteById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Delete failed", e);
        }
    }

    private void validateRequest(FarmerRequest request) throws InvalidSoilException, MissingBudgetException {
        if (request.getSoilType() == null || request.getSoilType().isBlank()) {
            throw new InvalidSoilException("Please select a valid soil type.");
        }
        if (request.getBudget() == null || request.getBudget().isBlank()) {
            throw new MissingBudgetException("Budget is required to provide a recommendation.");
        }
    }

    private Crop chooseCropCategory(FarmerRequest request) {
        if (request.getBudget().equalsIgnoreCase("High")) {
            return new CashCrop("Cash Crop");
        }
        if (request.getBudget().equalsIgnoreCase("Medium")) {
            return new HorticultureCrop("Horticulture Crop");
        }
        return new FoodCrop("Food Crop");
    }

    private YieldLevel computeYield(FarmerRequest request, String cropName) {
        int score = 0;
        if (request.getSoilType().equalsIgnoreCase("Loamy") && cropName.equalsIgnoreCase("Wheat")) {
            score += 40;
        }
        if (request.getSeason().equalsIgnoreCase("Kharif") && cropName.equalsIgnoreCase("Cotton")) {
            score += 35;
        }
        if (request.getBudget().equalsIgnoreCase("High")) {
            score += 25;
        }
        if (score >= 70) {
            return YieldLevel.HIGH;
        }
        if (score >= 40) {
            return YieldLevel.MEDIUM;
        }
        return YieldLevel.LOW;
    }
}
