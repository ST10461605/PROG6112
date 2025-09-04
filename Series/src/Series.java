import java.util.ArrayList;
import java.util.Scanner;

/**
 * Series class for managing TV series operations
 * Contains all working methods for the TV series management application
 */
public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    /**
     * Displays the initial welcome menu
     */
    public void displayMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Displays the main menu and handles user navigation
     */
    private void showMainMenu() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    CaptureSeries();
                    break;
                case "2":
                    SearchSeries();
                    break;
                case "3":
                    UpdateSeries();
                    break;
                case "4":
                    DeleteSeries();
                    break;
                case "5":
                    SeriesReport();
                    break;
                case "6":
                    ExitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    /**
     * Captures a new TV series and saves it to memory
     * Validates age restrictions (2-18, numbers only)
     */
    public void CaptureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("******************************");
        System.out.print("Enter the series id: ");
        String seriesId = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String seriesName = scanner.nextLine();
        
        String seriesAge;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            seriesAge = scanner.nextLine();
            try {
                int age = Integer.parseInt(seriesAge);
                if (age >= 2 && age <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
        
        System.out.print("Enter the number of episodes for " + seriesName + ": ");
        String episodes = scanner.nextLine();
        
        seriesList.add(new SeriesModel(seriesId, seriesName, seriesAge, episodes));
        System.out.println("Series processed successfully!!!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Searches for a TV series by series ID
     * Displays series details if found, error message if not found
     */
    public void SearchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(searchId)) {
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + searchId + " was not found!");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Updates an existing TV series
     * Allows updating of series name, age restriction, and number of episodes
     */
    public void UpdateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(updateId)) {
                System.out.print("Enter the series name: ");
                series.SeriesName = scanner.nextLine();
                
                String seriesAge;
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    seriesAge = scanner.nextLine();
                    try {
                        int age = Integer.parseInt(seriesAge);
                        if (age >= 2 && age <= 18) {
                            series.SeriesAge = seriesAge;
                            break;
                        } else {
                            System.out.println("You have entered an incorrect series age!!!");
                            System.out.print("Please re-enter the series age >> ");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                        System.out.print("Please re-enter the series age >> ");
                    }
                }
                
                System.out.print("Enter the number of episodes: ");
                series.SeriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Enter (1) to launch menu or any other key to exit");
                String choice = scanner.nextLine();
                if (choice.equals("1")) {
                    showMainMenu();
                }
                return;
            }
        }
        
        System.out.println("Series with Series Id: " + updateId + " was not found!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Deletes a TV series from the system
     * Requires user confirmation before deletion
     */
    public void DeleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).SeriesId.equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                if (confirmation.toLowerCase().equals("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                }
                System.out.println("Enter (1) to launch menu or any other key to exit");
                String choice = scanner.nextLine();
                if (choice.equals("1")) {
                    showMainMenu();
                }
                return;
            }
        }
        
        System.out.println("Series with Series Id: " + deleteId + " was not found!");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Displays a report of all TV series in the system
     * Shows series details in a formatted report
     */
    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("\nNo series available in the system!");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                System.out.println("\nSeries " + (i + 1));
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            }
        }
        
        System.out.println("\n******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            showMainMenu();
        }
    }

    /**
     * Exits the TV series management application
     */
    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }

    /**
     * Validates if the provided age restriction is valid
     * @param age The age restriction to validate
     * @return true if valid (between 2 and 18), false otherwise
     */
    public boolean isValidAgeRestriction(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Gets the total number of series in the system
     * @return The number of series
     */
    public int getTotalSeries() {
        return seriesList.size();
    }

    /**
     * Checks if a series with the given ID exists
     * @param seriesId The series ID to check
     * @return true if series exists, false otherwise
     */
    public boolean seriesExists(String seriesId) {
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(seriesId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets a series by its ID
     * @param seriesId The series ID to search for
     * @return The SeriesModel if found, null otherwise
     */
    public SeriesModel getSeriesById(String seriesId) {
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(seriesId)) {
                return series;
            }
        }
        return null;
    }
}