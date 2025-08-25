Contest Rating Tracker & Predictor 🏆

A Java-based console application for tracking and predicting competitive programming contest ratings across multiple platforms such as Codeforces and LeetCode.

📋 Table of Contents

Features

OOP Concepts Implemented

Project Structure

Installation & Setup

Usage Guide

Class Documentation

Sample Output

Design Patterns Used

Future Enhancements

✨ Features
Core Functionality

Multi-Platform Support: Enables tracking of ratings from Codeforces and LeetCode, with provision for extension to additional platforms.

Contest Management: Facilitates the addition, viewing, and management of contest histories with detailed information.

Rating Analysis: Provides comprehensive statistics including trends, averages, and performance metrics.

Prediction System: Incorporates multiple algorithms for predicting future ratings based on historical performance data.

Interactive Interface: Offers a user-friendly console menu system with robust error handling.

Advanced Features

Rating Categories: Incorporates platform-specific rating classifications (e.g., Newbie, Pupil, Expert).

Statistical Analysis: Delivers detailed performance metrics and visualized trends.

Flexible Prediction: Allows switching between Linear Regression and Moving Average prediction methods.

Data Persistence: Utilizes in-memory storage with preloaded sample data for immediate demonstration.

🔧 OOP Concepts Implemented
1. Abstraction

The Platform abstract class defines common platform behaviors.

The RatingPredictor interface defines prediction strategies.

2. Inheritance

Codeforces and LeetCode extend Platform.

Method overriding provides platform-specific implementations.

3. Encapsulation

Private fields with controlled access through getters and setters.

Ensures data hiding and validation in model classes.

4. Polymorphism

Runtime method resolution for platform-specific behavior.

Strategy pattern enables multiple prediction algorithms.

📁 Project Structure
Contest Rating Tracker/
├── src/
│   ├── Platform.java              # Abstract base class
│   ├── Codeforces.java            # Codeforces platform implementation
│   ├── LeetCode.java              # LeetCode platform implementation
│   ├── Contest.java               # Contest data model
│   ├── RatingPredictor.java       # Prediction interface
│   ├── LinearRegressionPredictor.java
│   ├── MovingAveragePredictor.java
│   ├── RatingStatistics.java      # Statistics utility
│   ├── ContestManager.java        # Main business logic
│   └── Main.java                  # Application entry point
└── README.md

🚀 Installation & Setup
Prerequisites

Java Development Kit (JDK) version 8 or higher

A Java IDE or text editor

Access to a terminal/command prompt

Compilation Steps

Clone or download all Java files into a single directory.

Compile all classes:

javac *.java


Execute the application:

java Main

Quick Start

The application includes preloaded sample data for immediate testing. Simply execute the program and explore the menu options.

📖 Usage Guide
Main Menu Options

Add New Contest

Input contest name, date, old rating, new rating, and platform.

Automatically computes rating changes.

Validates supported platforms.

View Contest History

Displays contests in chronological order.

Shows rating changes with positive/negative indicators.

Provides platform-specific details.

Show Rating Trend

Illustrates the timeline of rating progression.

Reflects platform-specific rating categories.

Offers a visual representation of performance.

Show Statistics

Presents detailed performance metrics.

Includes win/loss ratios and averages.

Predict Future Rating

Utilizes the selected prediction algorithm.

Displays prediction confidence and expected rating category.

Change Prediction Method

Enables switching between Linear Regression and Moving Average methods.

Supports customization of prediction parameters.

Show Platform Information

Provides details on supported platforms.

Lists rating ranges and categories.

Input Formats

Date: YYYY-MM-DD (e.g., 2024-01-15)

Ratings: Integer values (e.g., 1200, 1450)

Platform: Case-insensitive (Codeforces, LeetCode)

📚 Class Documentation
Core Classes
Platform (Abstract)
public abstract class Platform {
    protected String platformName;
    public abstract String getRatingCategory(int rating);
    public abstract int getMaxRating();
}

Contest (Model)
public class Contest {
    private String contestName;
    private String date;
    private int oldRating, newRating, ratingChange;
    private Platform platform;
    // Getters, setters, and utility methods
}

ContestManager (Service)
public class ContestManager {
    private List<Contest> contests;
    private Map<String, Platform> platforms;
    private RatingPredictor predictor;
    // Core functionality methods
}

Platform Implementations
Codeforces Rating System

Newbie: < 1200

Pupil: 1200–1399

Specialist: 1400–1599

Expert: 1600–1899

Candidate Master: 1900–2099

Master: 2100–2299

International Master: 2300–2399

Grandmaster: 2400–2599

International Grandmaster: 2600–2999

Legendary Grandmaster: ≥ 3000

LeetCode Rating System

Bronze: < 1500

Silver: 1500–1799

Gold: 1800–2099

Platinum: 2100–2399

Diamond: ≥ 2400

Prediction Algorithms
Linear Regression Predictor

Analyzes rating progression trends.

Computes slope and intercept.

Best suited for consistent improvement patterns.

Moving Average Predictor

Relies on recent contest history (configurable window).

Default window size: 5 contests.

Effective for stable performance phases.

📊 Sample Output
=== CONTEST RATING TRACKER & PREDICTOR ===
Welcome to the Contest Rating Management System!
Sample data loaded successfully!
Total contests in database: 5

==================================================
CONTEST RATING TRACKER MENU
==================================================
1. Add New Contest
2. View Contest History
3. Show Rating Trend
4. Show Statistics
5. Predict Future Rating
6. Change Prediction Method
7. Show Platform Information
0. Exit

=== RATING STATISTICS ===
Total Contests: 5
Current Rating: 1598
Max Rating: 1598
Min Rating: 1189
Average Rating: 1368.20
Total Rating Change: +398
Average Rating Change: +79.60
Positive Contests: 4 (80.0%)
Negative Contests: 1 (20.0%)

=== RATING PREDICTION ===
Method: Linear Regression
Predicted Next Rating: 1634
Predicted Category: Gold

🎨 Design Patterns Used

Strategy Pattern

RatingPredictor interface with multiple implementations.

Supports runtime switching of prediction algorithms.

Template Method Pattern

Platform abstract class provides structure.

Subclasses define platform-specific behavior.

Factory Pattern (Implicit)

Platforms are created via HashMap lookup.

Simplifies extensibility for new platforms.

Model-View-Controller (MVC)

Contest serves as Model.

Console interface acts as View.

ContestManager functions as Controller.

🔮 Future Enhancements
Technical Improvements

Data persistence via CSV/JSON.

Database integration (e.g., PostgreSQL/MySQL).

REST API for external system integration.

GUI implementation (JavaFX/Swing).

Feature Additions

Support for more platforms: AtCoder, TopCoder, CodeChef.

Advanced analytics including graphs, streaks, and goal tracking.

Team contest management.

Export functionality (PDF reports, visualization charts).

Algorithm Enhancements

Machine learning-based prediction models.

Seasonal analysis to account for contest difficulty variation.

Additional performance metrics (e.g., solve rate, efficiency).

Peer comparison and ranking features.

🤝 Contributing

To extend the project:

Add New Platform

class NewPlatform extends Platform {
    // Implement abstract methods
}


Add Prediction Algorithm

class CustomPredictor implements RatingPredictor {
    // Implement prediction logic
}


Extend Statistics

Add new metrics within RatingStatistics.

Implement additional visualization methods.

📄 License

This project has been developed for educational purposes, with a primary focus on demonstrating Object-Oriented Programming principles in Java.

👨‍💻 Author

Contest Rating Tracker & Predictor – A comprehensive solution designed for competitive programming enthusiasts to systematically track progress and forecast future performance across multiple platforms.