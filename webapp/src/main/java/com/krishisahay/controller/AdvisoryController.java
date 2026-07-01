package com.krishisahay.controller;

import com.krishisahay.exception.InvalidSoilException;
import com.krishisahay.exception.MissingBudgetException;
import com.krishisahay.model.FarmerRequest;
import com.krishisahay.model.Recommendation;
import com.krishisahay.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AdvisoryController {

    private final RecommendationService recommendationService;

    public AdvisoryController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping("/recommend")
    public ResponseEntity<Recommendation> recommend(@RequestBody FarmerRequest request)
            throws InvalidSoilException, MissingBudgetException {
        Recommendation recommendation = recommendationService.processFarmerRequest(request);
        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/history")
    public ResponseEntity<List<Recommendation>> history() {
        return ResponseEntity.ok(recommendationService.getHistory());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        recommendationService.deleteRecommendation(id);
        return ResponseEntity.ok("Record deleted successfully");
    }
}
