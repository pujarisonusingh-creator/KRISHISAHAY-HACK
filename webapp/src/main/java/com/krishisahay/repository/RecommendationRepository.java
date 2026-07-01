package com.krishisahay.repository;

import com.krishisahay.model.Recommendation;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RecommendationRepository {

    private final Optional<Connection> connection;
    private static final List<Recommendation> inMemoryStore = new ArrayList<>();
    private static int nextId = 1;

    public RecommendationRepository(Optional<Connection> connection) {
        this.connection = connection;
    }

    public Recommendation save(Recommendation recommendation) throws SQLException {
        if (connection.isPresent()) {
            String sql = "INSERT INTO recommendations (farmer_name, soil_type, season, budget, crop, yield_prediction) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement statement = connection.get().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, recommendation.getFarmerName());
                statement.setString(2, recommendation.getSoilType());
                statement.setString(3, recommendation.getSeason());
                statement.setString(4, recommendation.getBudget());
                statement.setString(5, recommendation.getCrop());
                statement.setString(6, recommendation.getYieldPrediction());
                statement.executeUpdate();
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (keys.next()) {
                        recommendation.setId(keys.getInt(1));
                    }
                }
            }
        } else {
            recommendation.setId(nextId++);
            recommendation.setCreatedAt(java.time.LocalDateTime.now().toString());
            inMemoryStore.add(recommendation);
        }
        return recommendation;
    }

    public List<Recommendation> findAll() throws SQLException {
        if (connection.isPresent()) {
            String sql = "SELECT * FROM recommendations ORDER BY created_at DESC";
            List<Recommendation> list = new ArrayList<>();
            try (PreparedStatement statement = connection.get().prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Recommendation recommendation = mapRow(resultSet);
                    list.add(recommendation);
                }
            }
            return list;
        } else {
            return new ArrayList<>(inMemoryStore);
        }
    }

    public void deleteById(int id) throws SQLException {
        if (connection.isPresent()) {
            try (PreparedStatement statement = connection.get().prepareStatement("DELETE FROM recommendations WHERE id = ?")) {
                statement.setInt(1, id);
                statement.executeUpdate();
            }
        } else {
            inMemoryStore.removeIf(r -> r.getId() == id);
        }
    }

    private Recommendation mapRow(ResultSet resultSet) throws SQLException {
        Recommendation recommendation = new Recommendation();
        recommendation.setId(resultSet.getInt("id"));
        recommendation.setFarmerName(resultSet.getString("farmer_name"));
        recommendation.setSoilType(resultSet.getString("soil_type"));
        recommendation.setSeason(resultSet.getString("season"));
        recommendation.setBudget(resultSet.getString("budget"));
        recommendation.setCrop(resultSet.getString("crop"));
        recommendation.setYieldPrediction(resultSet.getString("yield_prediction"));
        recommendation.setCreatedAt(resultSet.getTimestamp("created_at").toString());
        return recommendation;
    }
}
