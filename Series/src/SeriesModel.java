/**
 * SeriesModel class to represent TV series data
 * Contains all the fields required for a TV series
 */
public class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;

    /**
     * Constructor to create a new SeriesModel
     * @param seriesId The unique identifier for the series
     * @param seriesName The name of the TV series
     * @param seriesAge The age restriction for the series (2-18)
     * @param seriesNumberOfEpisodes The total number of episodes
     */
    public SeriesModel(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes) {
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    /**
     * Default constructor
     */
    public SeriesModel() {
    }

    /**
     * Returns a string representation of the series
     * @return Formatted string with series details
     */
    @Override
    public String toString() {
        return "SeriesModel{" +
                "SeriesId='" + SeriesId + '\'' +
                ", SeriesName='" + SeriesName + '\'' +
                ", SeriesAge='" + SeriesAge + '\'' +
                ", SeriesNumberOfEpisodes='" + SeriesNumberOfEpisodes + '\'' +
                '}';
    }
}