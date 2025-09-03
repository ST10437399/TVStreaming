
package tvstreamingapp;

public class PremiumSeries extends SeriesModel {
    private boolean isOriginalProduction;

    public PremiumSeries(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisodes, boolean isOriginalProduction) {
       
        super(seriesId, seriesName, seriesAge, seriesNumberOfEpisodes);
        this.isOriginalProduction = isOriginalProduction;
    }

    public boolean isOriginalProduction() {
        return isOriginalProduction;
    }
}
