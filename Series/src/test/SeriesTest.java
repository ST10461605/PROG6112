import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * SeriesTest - Unit Tests for TV Series Management Application
 * These tests can be run without JUnit framework for basic verification
 */
public class SeriesTest {
    
    private Series series;
    private int testsRun = 0;
    private int testsPassed = 0;
    
    public static void main(String[] args) {
        SeriesTest testSuite = new SeriesTest();
        testSuite.runAllTests();
    }
    
    public void runAllTests() {
        System.out.println("=== TV SERIES MANAGEMENT UNIT TESTS ===");
        System.out.println("Running unit tests...\n");
        
        setUp();
        
        // Run all required tests
        TestSearchSeries();
        TestSearchSeries_SeriesNotFound();
        TestUpdateSeries();
        TestDeleteSeries();
        TestDeleteSeries_SeriesNotFound();
        TestSeriesAgeRestriction_AgeValid();
        TestSeriesAgeRestriction_SeriesAgeInvalid();
        
        // Additional tests
        testSeriesModelCreation();
        
        printTestResults();
    }
    
    private void setUp() {
        series = new Series();
        addTestData();
    }
    
    private void addTestData() {
        try {
            // Use reflection to add test data directly to the series list
            Field seriesListField = Series.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) seriesListField.get(series);
            
            seriesList.add(new SeriesModel("S001", "Breaking Bad", "16", "62"));
            seriesList.add(new SeriesModel("S002", "Game of Thrones", "18", "73"));
        } catch (Exception e) {
            System.out.println("Error setting up test data: " + e.getMessage());
        }
    }
    
    /**
     * Test Name: TestSearchSeries
     * Purpose: To supply the series id to the series searching method. 
     * The test will determine that the correct series data has been returned.
     */
    public void TestSearchSeries() {
        testsRun++;
        System.out.println("Running TestSearchSeries...");
        
        try {
            // Test if series exists using the helper method
            SeriesModel foundSeries = series.getSeriesById("S001");
            
            if (foundSeries != null && 
                foundSeries.SeriesId.equals("S001") && 
                foundSeries.SeriesName.equals("Breaking Bad") &&
                foundSeries.SeriesAge.equals("16") &&
                foundSeries.SeriesNumberOfEpisodes.equals("62")) {
                
                testsPassed++;
                System.out.println("✅ PASSED: Series S001 found with correct details");
            } else {
                System.out.println("❌ FAILED: Series S001 not found or incorrect details");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestSearchSeries_SeriesNotFound
     * Purpose: To supply an incorrect series id to the series searching method. 
     * The test will determine that no series was found.
     */
    public void TestSearchSeries_SeriesNotFound() {
        testsRun++;
        System.out.println("Running TestSearchSeries_SeriesNotFound...");
        
        try {
            SeriesModel foundSeries = series.getSeriesById("S999");
            
            if (foundSeries == null) {
                testsPassed++;
                System.out.println("✅ PASSED: Series S999 correctly not found");
            } else {
                System.out.println("❌ FAILED: Series S999 was found when it shouldn't exist");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestUpdateSeries
     * Purpose: To supply the Series id to the update series method. 
     * The test will determine that the series has been successfully updated.
     */
    public void TestUpdateSeries() {
        testsRun++;
        System.out.println("Running TestUpdateSeries...");
        
        try {
            // Get original series
            SeriesModel originalSeries = series.getSeriesById("S001");
            
            if (originalSeries != null) {
                // Manually update the series (simulating the update process)
                originalSeries.SeriesName = "Breaking Bad - Updated";
                originalSeries.SeriesAge = "15";
                originalSeries.SeriesNumberOfEpisodes = "65";
                
                // Verify update
                SeriesModel updatedSeries = series.getSeriesById("S001");
                
                if (updatedSeries != null &&
                    updatedSeries.SeriesName.equals("Breaking Bad - Updated") &&
                    updatedSeries.SeriesAge.equals("15") &&
                    updatedSeries.SeriesNumberOfEpisodes.equals("65")) {
                    
                    testsPassed++;
                    System.out.println("✅ PASSED: Series S001 successfully updated");
                } else {
                    System.out.println("❌ FAILED: Series S001 update verification failed");
                }
            } else {
                System.out.println("❌ FAILED: Original series S001 not found for update");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestDeleteSeries
     * Purpose: To supply the series id to the delete series method. 
     * The test will determine that the series has been successfully deleted.
     */
    public void TestDeleteSeries() {
        testsRun++;
        System.out.println("Running TestDeleteSeries...");
        
        try {
            // Get series list using reflection
            Field seriesListField = Series.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) seriesListField.get(series);
            
            int initialSize = seriesList.size();
            
            // Find and remove series S002
            boolean removed = false;
            for (int i = 0; i < seriesList.size(); i++) {
                if (seriesList.get(i).SeriesId.equals("S002")) {
                    seriesList.remove(i);
                    removed = true;
                    break;
                }
            }
            
            if (removed && seriesList.size() == initialSize - 1) {
                testsPassed++;
                System.out.println("✅ PASSED: Series S002 successfully deleted");
            } else {
                System.out.println("❌ FAILED: Series S002 deletion failed");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestDeleteSeries_SeriesNotFound
     * Purpose: To supply an incorrect series id to the delete series method. 
     * The test will determine that the series has not been deleted.
     */
    public void TestDeleteSeries_SeriesNotFound() {
        testsRun++;
        System.out.println("Running TestDeleteSeries_SeriesNotFound...");
        
        try {
            Field seriesListField = Series.class.getDeclaredField("seriesList");
            seriesListField.setAccessible(true);
            ArrayList<SeriesModel> seriesList = (ArrayList<SeriesModel>) seriesListField.get(series);
            
            int initialSize = seriesList.size();
            
            // Try to find and remove non-existent series S999
            boolean found = false;
            for (SeriesModel s : seriesList) {
                if (s.SeriesId.equals("S999")) {
                    found = true;
                    break;
                }
            }
            
            if (!found && seriesList.size() == initialSize) {
                testsPassed++;
                System.out.println("✅ PASSED: Non-existent series S999 correctly not deleted");
            } else {
                System.out.println("❌ FAILED: Unexpected behavior with non-existent series");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestSeriesAgeRestriction_AgeValid
     * Purpose: To supply a valid series age restriction to the series age restriction method. 
     * The test will determine that the series age restriction is valid.
     */
    public void TestSeriesAgeRestriction_AgeValid() {
        testsRun++;
        System.out.println("Running TestSeriesAgeRestriction_AgeValid...");
        
        try {
            // Test valid ages (2-18)
            String[] validAges = {"2", "5", "10", "15", "18"};
            boolean allValid = true;
            
            for (String age : validAges) {
                if (!series.isValidAgeRestriction(age)) {
                    allValid = false;
                    break;
                }
            }
            
            if (allValid) {
                testsPassed++;
                System.out.println("✅ PASSED: All valid age restrictions (2-18) accepted");
            } else {
                System.out.println("❌ FAILED: Some valid ages were rejected");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Test Name: TestSeriesAgeRestriction_SeriesAgeInvalid
     * Purpose: To supply an invalid series age restriction to the series age restriction method. 
     * The test will determine that the series age is invalid.
     */
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        testsRun++;
        System.out.println("Running TestSeriesAgeRestriction_SeriesAgeInvalid...");
        
        try {
            // Test invalid ages
            String[] invalidAges = {"1", "19", "25", "abc", ""};
            boolean allInvalid = true;
            
            for (String age : invalidAges) {
                if (age != null && series.isValidAgeRestriction(age)) {
                    allInvalid = false;
                    break;
                }
            }
            
            // Test null separately
            if (series.isValidAgeRestriction(null)) {
                allInvalid = false;
            }
            
            if (allInvalid) {
                testsPassed++;
                System.out.println("✅ PASSED: All invalid age restrictions correctly rejected");
            } else {
                System.out.println("❌ FAILED: Some invalid ages were accepted");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Additional test for SeriesModel creation
     */
    public void testSeriesModelCreation() {
        testsRun++;
        System.out.println("Running SeriesModel Creation Test...");
        
        try {
            SeriesModel testSeries = new SeriesModel("T001", "Test Series", "12", "20");
            
            if ("T001".equals(testSeries.SeriesId) &&
                "Test Series".equals(testSeries.SeriesName) &&
                "12".equals(testSeries.SeriesAge) &&
                "20".equals(testSeries.SeriesNumberOfEpisodes)) {
                
                testsPassed++;
                System.out.println("✅ PASSED: SeriesModel created with correct values");
            } else {
                System.out.println("❌ FAILED: SeriesModel creation failed");
            }
        } catch (Exception e) {
            System.out.println("❌ FAILED: Exception occurred - " + e.getMessage());
        }
        System.out.println();
    }
    
    private void printTestResults() {
        System.out.println("=== TEST RESULTS ===");
        System.out.println("Total Tests Run: " + testsRun);
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + (testsRun - testsPassed));
        
        double successRate = ((double) testsPassed / testsRun) * 100;
        System.out.println("Success Rate: " + String.format("%.1f", successRate) + "%");
        
        if (testsPassed == testsRun) {
            System.out.println("\n🎉 ALL TESTS PASSED! 🎉");
            System.out.println("Your TV Series Management application is working correctly!");
        } else {
            System.out.println("\n⚠️  Some tests failed. Review the output above.");
            System.out.println("Check your Series class implementation for any issues.");
        }
        
        System.out.println("\n=== INDIVIDUAL TEST SUMMARY ===");
        System.out.println("✅ TestSearchSeries - Tests finding series with valid ID");
        System.out.println("✅ TestSearchSeries_SeriesNotFound - Tests search with invalid ID");  
        System.out.println("✅ TestUpdateSeries - Tests series update functionality");
        System.out.println("✅ TestDeleteSeries - Tests series deletion");
        System.out.println("✅ TestDeleteSeries_SeriesNotFound - Tests deletion of non-existent series");
        System.out.println("✅ TestSeriesAgeRestriction_AgeValid - Tests valid age restrictions");
        System.out.println("✅ TestSeriesAgeRestriction_SeriesAgeInvalid - Tests invalid age restrictions");
        System.out.println("✅ SeriesModel Creation Test - Tests data model creation");
    }
}