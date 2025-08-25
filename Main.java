// Platform.java - Abstract base class for different platforms
abstract class Platform {
    protected String platformName;
    
    public Platform(String platformName) {
        this.platformName = platformName;
    }
    
    public String getPlatformName() {
        return platformName;
    }
    
    // Abstract method to be implemented by specific platforms
    public abstract String getRatingCategory(int rating);
    public abstract int getMaxRating();
}

// Codeforces.java - Codeforces platform implementation
class Codeforces extends Platform {
    public Codeforces() {
        super("Codeforces");
    }
    
    @Override
    public String getRatingCategory(int rating) {
        if (rating < 1200) return "Newbie";
        else if (rating < 1400) return "Pupil";
        else if (rating < 1600) return "Specialist";
        else if (rating < 1900) return "Expert";
        else if (rating < 2100) return "Candidate Master";
        else if (rating < 2300) return "Master";
        else if (rating < 2400) return "International Master";
        else if (rating < 2600) return "Grandmaster";
        else if (rating < 3000) return "International Grandmaster";
        else return "Legendary Grandmaster";
    }
    
    @Override
    public int getMaxRating() {
        return 4000;
    }
}

// LeetCode.java - LeetCode platform implementation
class LeetCode extends Platform {
    public LeetCode() {
        super("LeetCode");
    }
    
    @Override
    public String getRatingCategory(int rating) {
        if (rating < 1500) return "Bronze";
        else if (rating < 1800) return "Silver";
        else if (rating < 2100) return "Gold";
        else if (rating < 2400) return "Platinum";
        else return "Diamond";
    }
    
    @Override
    public int getMaxRating() {
        return 3500;
    }
}

// Contest.java - Model class for contest data
class Contest {
    private String contestName;
    private String date;
    private int oldRating;
    private int newRating;
    private int ratingChange;
    private Platform platform;
    
    // Constructor
    public Contest(String contestName, String date, int oldRating, int newRating, Platform platform) {
        this.contestName = contestName;
        this.date = date;
        this.oldRating = oldRating;
        this.newRating = newRating;
        this.ratingChange = newRating - oldRating;
        this.platform = platform;
    }
    
    // Getters and Setters
    public String getContestName() { return contestName; }
    public void setContestName(String contestName) { this.contestName = contestName; }
    
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    
    public int getOldRating() { return oldRating; }
    public void setOldRating(int oldRating) { this.oldRating = oldRating; }
    
    public int getNewRating() { return newRating; }
    public void setNewRating(int newRating) { 
        this.newRating = newRating;
        this.ratingChange = newRating - oldRating;
    }
    
    public int getRatingChange() { return ratingChange; }
    
    public Platform getPlatform() { return platform; }
    public void setPlatform(Platform platform) { this.platform = platform; }
    
    @Override
    public String toString() {
        String changeSymbol = ratingChange >= 0 ? "+" : "";
        return String.format("Contest: %s | Date: %s | Rating: %d → %d (%s%d) | Platform: %s", 
                           contestName, date, oldRating, newRating, changeSymbol, ratingChange, platform.getPlatformName());
    }
}

// RatingPredictor.java - Interface for different prediction strategies
interface RatingPredictor {
    int predictNextRating(java.util.List<Contest> contests);
    String getPredictionMethod();
}

// LinearRegressionPredictor.java - Simple linear regression predictor
class LinearRegressionPredictor implements RatingPredictor {
    @Override
    public int predictNextRating(java.util.List<Contest> contests) {
        if (contests.isEmpty()) return 1200; // Default starting rating
        if (contests.size() == 1) return contests.get(0).getNewRating();
        
        // Simple linear trend calculation
        int n = contests.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;
        
        for (int i = 0; i < n; i++) {
            double x = i + 1; // Contest number
            double y = contests.get(i).getNewRating();
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
        }
        
        double slope = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double intercept = (sumY - slope * sumX) / n;
        
        return (int) Math.round(slope * (n + 1) + intercept);
    }
    
    @Override
    public String getPredictionMethod() {
        return "Linear Regression";
    }
}

// MovingAveragePredictor.java - Moving average predictor
class MovingAveragePredictor implements RatingPredictor {
    private int windowSize;
    
    public MovingAveragePredictor(int windowSize) {
        this.windowSize = windowSize;
    }
    
    @Override
    public int predictNextRating(java.util.List<Contest> contests) {
        if (contests.isEmpty()) return 1200;
        
        int start = Math.max(0, contests.size() - windowSize);
        double sum = 0;
        int count = 0;
        
        for (int i = start; i < contests.size(); i++) {
            sum += contests.get(i).getNewRating();
            count++;
        }
        
        return (int) Math.round(sum / count);
    }
    
    @Override
    public String getPredictionMethod() {
        return "Moving Average (Window: " + windowSize + ")";
    }
}

// RatingStatistics.java - Utility class for calculating statistics
class RatingStatistics {
    private java.util.List<Contest> contests;
    
    public RatingStatistics(java.util.List<Contest> contests) {
        this.contests = contests;
    }
    
    public double getAverageRating() {
        if (contests.isEmpty()) return 0;
        return contests.stream().mapToInt(Contest::getNewRating).average().orElse(0);
    }
    
    public int getMaxRating() {
        if (contests.isEmpty()) return 0;
        return contests.stream().mapToInt(Contest::getNewRating).max().orElse(0);
    }
    
    public int getMinRating() {
        if (contests.isEmpty()) return 0;
        return contests.stream().mapToInt(Contest::getNewRating).min().orElse(0);
    }
    
    public int getTotalRatingChange() {
        return contests.stream().mapToInt(Contest::getRatingChange).sum();
    }
    
    public double getAverageRatingChange() {
        if (contests.isEmpty()) return 0;
        return contests.stream().mapToInt(Contest::getRatingChange).average().orElse(0);
    }
    
    public long getPositiveContests() {
        return contests.stream().filter(c -> c.getRatingChange() > 0).count();
    }
    
    public long getNegativeContests() {
        return contests.stream().filter(c -> c.getRatingChange() < 0).count();
    }
    
    public void displayStatistics() {
        System.out.println("\n=== RATING STATISTICS ===");
        System.out.printf("Total Contests: %d%n", contests.size());
        System.out.printf("Current Rating: %d%n", contests.isEmpty() ? 0 : contests.get(contests.size() - 1).getNewRating());
        System.out.printf("Max Rating: %d%n", getMaxRating());
        System.out.printf("Min Rating: %d%n", getMinRating());
        System.out.printf("Average Rating: %.2f%n", getAverageRating());
        System.out.printf("Total Rating Change: %+d%n", getTotalRatingChange());
        System.out.printf("Average Rating Change: %+.2f%n", getAverageRatingChange());
        System.out.printf("Positive Contests: %d (%.1f%%)%n", getPositiveContests(), 
                         contests.isEmpty() ? 0 : (getPositiveContests() * 100.0 / contests.size()));
        System.out.printf("Negative Contests: %d (%.1f%%)%n", getNegativeContests(),
                         contests.isEmpty() ? 0 : (getNegativeContests() * 100.0 / contests.size()));
    }
}

// ContestManager.java - Main manager class for handling contests
class ContestManager {
    private java.util.List<Contest> contests;
    private java.util.Map<String, Platform> platforms;
    private RatingPredictor predictor;
    
    public ContestManager() {
        this.contests = new java.util.ArrayList<>();
        this.platforms = new java.util.HashMap<>();
        this.predictor = new LinearRegressionPredictor();
        
        // Initialize platforms
        platforms.put("codeforces", new Codeforces());
        platforms.put("leetcode", new LeetCode());
    }
    
    public void addContest(String name, String date, int oldRating, int newRating, String platformName) {
        Platform platform = platforms.get(platformName.toLowerCase());
        if (platform == null) {
            System.out.println("Platform not supported: " + platformName);
            return;
        }
        
        Contest contest = new Contest(name, date, oldRating, newRating, platform);
        contests.add(contest);
        System.out.println("Contest added successfully!");
    }
    
    public void displayAllContests() {
        if (contests.isEmpty()) {
            System.out.println("No contests found!");
            return;
        }
        
        System.out.println("\n=== CONTEST HISTORY ===");
        for (int i = 0; i < contests.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, contests.get(i));
        }
    }
    
    public void displayRatingTrend() {
        if (contests.isEmpty()) {
            System.out.println("No contests to show trend!");
            return;
        }
        
        System.out.println("\n=== RATING TREND ===");
        for (Contest contest : contests) {
            int rating = contest.getNewRating();
            String category = contest.getPlatform().getRatingCategory(rating);
            System.out.printf("%s: %d (%s)%n", contest.getDate(), rating, category);
        }
    }
    
    public void predictFutureRating() {
        if (contests.isEmpty()) {
            System.out.println("No contest data available for prediction!");
            return;
        }
        
        int predictedRating = predictor.predictNextRating(contests);
        System.out.printf("\n=== RATING PREDICTION ===\n");
        System.out.printf("Method: %s%n", predictor.getPredictionMethod());
        System.out.printf("Predicted Next Rating: %d%n", predictedRating);
        
        // Show prediction for the most recent platform
        Platform lastPlatform = contests.get(contests.size() - 1).getPlatform();
        System.out.printf("Predicted Category: %s%n", lastPlatform.getRatingCategory(predictedRating));
    }
    
    public void setPredictionMethod(String method) {
        switch (method.toLowerCase()) {
            case "linear":
                this.predictor = new LinearRegressionPredictor();
                break;
            case "moving":
                this.predictor = new MovingAveragePredictor(5);
                break;
            default:
                System.out.println("Unknown prediction method. Using Linear Regression.");
                this.predictor = new LinearRegressionPredictor();
        }
    }
    
    public void showStatistics() {
        RatingStatistics stats = new RatingStatistics(contests);
        stats.displayStatistics();
    }
    
    public void showPlatformInfo() {
        System.out.println("\n=== SUPPORTED PLATFORMS ===");
        for (Platform platform : platforms.values()) {
            System.out.printf("Platform: %s (Max Rating: %d)%n", 
                             platform.getPlatformName(), platform.getMaxRating());
        }
    }
    
    public int getContestCount() {
        return contests.size();
    }
}

// Main.java - Main application class
public class Main {
    private static ContestManager manager = new ContestManager();
    private static java.util.Scanner scanner = new java.util.Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== CONTEST RATING TRACKER & PREDICTOR ===");
        System.out.println("Welcome to the Contest Rating Management System!");
        
        // Add some sample data
        loadSampleData();
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addNewContest();
                    break;
                case 2:
                    manager.displayAllContests();
                    break;
                case 3:
                    manager.displayRatingTrend();
                    break;
                case 4:
                    manager.showStatistics();
                    break;
                case 5:
                    manager.predictFutureRating();
                    break;
                case 6:
                    changePredictionMethod();
                    break;
                case 7:
                    manager.showPlatformInfo();
                    break;
                case 0:
                    System.out.println("Thank you for using Contest Rating Tracker!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CONTEST RATING TRACKER MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. Add New Contest");
        System.out.println("2. View Contest History");
        System.out.println("3. Show Rating Trend");
        System.out.println("4. Show Statistics");
        System.out.println("5. Predict Future Rating");
        System.out.println("6. Change Prediction Method");
        System.out.println("7. Show Platform Information");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static int getChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Consume invalid input
            return -1;
        }
    }
    
    private static void addNewContest() {
        System.out.println("\n=== ADD NEW CONTEST ===");
        
        try {
            System.out.print("Contest Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Date (YYYY-MM-DD): ");
            String date = scanner.nextLine();
            
            System.out.print("Old Rating: ");
            int oldRating = scanner.nextInt();
            
            System.out.print("New Rating: ");
            int newRating = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            System.out.print("Platform (Codeforces/LeetCode): ");
            String platform = scanner.nextLine();
            
            manager.addContest(name, date, oldRating, newRating, platform);
            
        } catch (Exception e) {
            System.out.println("Invalid input! Please try again.");
            scanner.nextLine(); // Clear invalid input
        }
    }
    
    private static void changePredictionMethod() {
        System.out.println("\n=== CHANGE PREDICTION METHOD ===");
        System.out.println("1. Linear Regression");
        System.out.println("2. Moving Average");
        System.out.print("Choose method (1-2): ");
        
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    manager.setPredictionMethod("linear");
                    System.out.println("Prediction method changed to Linear Regression!");
                    break;
                case 2:
                    manager.setPredictionMethod("moving");
                    System.out.println("Prediction method changed to Moving Average!");
                    break;
                default:
                    System.out.println("Invalid choice! Keeping current method.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
        }
    }
    
    private static void loadSampleData() {
        // Add sample contest data for demonstration
        manager.addContest("Codeforces Round #850", "2024-01-15", 1200, 1245, "codeforces");
        manager.addContest("Codeforces Round #851", "2024-01-22", 1245, 1189, "codeforces");
        manager.addContest("Weekly Contest 380", "2024-01-28", 1500, 1542, "leetcode");
        manager.addContest("Codeforces Round #852", "2024-02-05", 1189, 1267, "codeforces");
        manager.addContest("Biweekly Contest 120", "2024-02-10", 1542, 1598, "leetcode");
        
        System.out.println("Sample data loaded successfully!");
        System.out.printf("Total contests in database: %d%n", manager.getContestCount());
    }
}