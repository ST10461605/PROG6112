    /**
 * Main class for the TV Series Management Application
 * Entry point for the application
 */
public class SeriesManagement {
    /**
     * Main method - entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Create an instance of the Series class and start the application
        Series series = new Series();
        series.displayMenu();
    }
}