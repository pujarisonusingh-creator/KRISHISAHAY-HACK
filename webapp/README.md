# KrishiSahay – Crop Advisory and Farmer Support System

This is a beginner-friendly full-stack Java Spring Boot application with a responsive Bootstrap 5 frontend, MySQL database, JDBC, custom exceptions, multithreading, and academic requirements covered.

## Features
- Crop advisory form with rule-based recommendation engine
- Yield prediction with score progress bar
- Advisory history stored in MySQL
- Search, filter, delete history records
- Custom exception handling with user validation
- Multithreading support for farmer request processing
- Responsive web pages: Home, Advisory, History, About

## Run locally
1. Install Java 17+ and MySQL
2. Create database and run `webapp/src/main/resources/db/schema.sql`
3. Configure `src/main/resources/application.properties`
4. Run with Gradle:
   - `./gradlew bootRun`

## Database
- Table: `recommendations`
- Columns: id, farmer_name, soil_type, season, budget, crop, yield_prediction, created_at

## Project structure
- `controller`
- `service`
- `repository`
- `model`
- `exception`
- `thread`
- `config`
