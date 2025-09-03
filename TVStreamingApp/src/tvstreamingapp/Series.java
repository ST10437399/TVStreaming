
package tvstreamingapp;

import java.util.ArrayList;
import java.util.Scanner;


public class Series {
    private final ArrayList<SeriesModel> seriesList;
    private final Scanner scanner;

    public Series() {
        this.seriesList = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }

    public boolean isValidAge(String ageInput){
       try {
        int age = Integer.parseInt(ageInput);
        if (age >= 2 && age <= 18) {
            return true;
        } else {
            return false;
        }
    } catch (NumberFormatException e) {
        return false;
    }
}
    

    public SeriesModel findSeriesById(String id) {
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(id)) {
                return series;
            }
        }
        return null;
    }

    public boolean deleteSeriesById(String id) {
        SeriesModel seriesToDelete = findSeriesById(id);
        if (seriesToDelete != null) {
            seriesList.remove(seriesToDelete);
            return true;
        }
        return false;
    }
    
    public boolean updateSeriesDetails(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel seriesToUpdate = findSeriesById(id);
        if (seriesToUpdate != null) {
            seriesToUpdate.setSeriesName(newName);
            seriesToUpdate.setSeriesAge(newAge);
            seriesToUpdate.setSeriesNumberOfEpisodes(newEpisodes);
            return true;
        }
        return false;
    }

    public void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("********************************");
        
        System.out.print("Is this a premium series? (y/n): ");
        String isPremiumChoice = scanner.nextLine();
        
        System.out.print("Enter the series id: ");
        String seriesId = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String seriesName = scanner.nextLine();
        
        String seriesAgeInput = "";
        while (true) {
            System.out.print("Enter the series age restriction (2-18): ");
            seriesAgeInput = scanner.nextLine();
            if (isValidAge(seriesAgeInput)) {
                break;
            } else {
                System.out.println("You have entered an incorrect series age!");
                System.out.println("Please re-enter the series age");
            }
        }
        
        System.out.print("Enter the number of episodes for " + seriesName + ": ");
        String seriesEpisodes = scanner.nextLine();
        
        if (isPremiumChoice.equalsIgnoreCase("y")) {
            System.out.print("Is this an original production? (y/n): ");
            boolean isOriginal = scanner.nextLine().equalsIgnoreCase("y");
            PremiumSeries newSeries = new PremiumSeries(seriesId, seriesName, seriesAgeInput, seriesEpisodes, isOriginal);
            seriesList.add(newSeries);
        } else {
            SeriesModel newSeries = new SeriesModel(seriesId, seriesName, seriesAgeInput, seriesEpisodes);
            seriesList.add(newSeries);
        }

        System.out.println("Series processed successfully!");
    }

    public void searchSeries() {
        System.out.println("SEARCH FOR A SERIES");
        System.out.println("********************************");
        System.out.print("Enter the series id to search for: ");
        String searchId = scanner.nextLine();

        SeriesModel series = findSeriesById(searchId);

        if (series != null) {
            System.out.println("Series ID: " + series.getSeriesId());
            System.out.println("Series Name: " + series.getSeriesName());
            System.out.println("Series Age Restriction: " + series.getSeriesAge());
            System.out.println("Series Number of Episodes: " + series.getSeriesNumberOfEpisodes());
        } else {
            System.out.println("No series data could be found.");
        }
    }

    public void updateSeries() {
        System.out.println("UPDATE SERIES AGE RESTRICTION");
        System.out.println("********************************");
        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();

        if (findSeriesById(updateId) != null) {
            System.out.println("Series found. Please enter new details.");
            
            System.out.print("Enter the new series name: ");
            String newSeriesName = scanner.nextLine();
            
            String newSeriesAgeInput = "";
            while (true) {
                System.out.print("Enter the new series age restriction (2-18): ");
                newSeriesAgeInput = scanner.nextLine();
                if (isValidAge(newSeriesAgeInput)) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!");
                    System.out.println("Please re-enter the series age");
                }
            }
            
            System.out.print("Enter the new number of episodes for " + newSeriesName + ": ");
            String newSeriesEpisodes = scanner.nextLine();

            updateSeriesDetails(updateId, newSeriesName, newSeriesAgeInput, newSeriesEpisodes);
            System.out.println("Series " + updateId + " updated successfully!!!");
        } else {
            System.out.println("Series with ID " + updateId + " not found!");
        }
    }
    
    public void deleteSeries() {
        System.out.println("DELETE A SERIES");
        System.out.println("********************************");
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();

        if (findSeriesById(deleteId) != null) {
            System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete. ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("y")) {
                deleteSeriesById(deleteId);
                System.out.println("------------------------------------------------");
                System.out.println("Series with Series Id: " + deleteId + " WAS DELETED!");
                System.out.println("------------------------------------------------");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Series with Series Id: " + deleteId + " was not found!");
        }
    }
    
    public void seriesReport() {
        System.out.println("SERIES REPORT - 2025");
        System.out.println("********************************");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series data has been captured yet.");
        } else {
            for (int i = 0; i < seriesList.size(); i++) {
                SeriesModel series = seriesList.get(i);
                
                System.out.println("Series " + (i + 1));
                System.out.println("------------------------------------------");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                if (series instanceof PremiumSeries) {
                    PremiumSeries premiumSeries = (PremiumSeries) series;
                    System.out.println("IS ORIGINAL PRODUCTION: " + (premiumSeries.isOriginalProduction() ? "Yes" : "No"));
                }
                System.out.println("------------------------------------------");
            }
        }
    }

    public void exitSeriesApplication() {
        System.out.println("Exiting application. Goodbye!");
        scanner.close();
    }

    public void printSeriesReport() {
         
       System.out.println("TV Series Report");
       System.out.println();
       
       for (SeriesModel series: seriesList){
           System.out.println("ID:" + series.getSeriesId());
           System.out.println("Name:" + series.getSeriesName());
           System.out.println("Age Rating" + series.getSeriesAge());
           System.out.println("Episodes:" + series.getSeriesNumberOfEpisodes());
           
           if (series instanceof PremiumSeries){
               System.out.println("Type: Premium");
           }
       }
        
        
        
    }
}

    

