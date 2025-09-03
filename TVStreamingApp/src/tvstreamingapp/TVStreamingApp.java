// (Farrell, 2022)
package tvstreamingapp;

import java.util.Scanner;

public class TVStreamingApp {

    
    public static void main(String[] args) {
        
        Series seriesManager = new Series();
        
        seriesManager.getSeriesList().add (new SeriesModel("101", "Extreme Sports", "12", "10"));
        seriesManager.getSeriesList().add (new PremiumSeries("201", "Future", "16", "8", true));
        
        
        Scanner scanner = new Scanner(System.in);
        boolean continueApp = true;

        while (continueApp) {
            System.out.println("LATEST SERIES - 2025");
            System.out.println("********************************");
            System.out.println("Enter (1) to launch menu or any other key to exit");

            String userInput = scanner.nextLine();

            if (userInput.equals("1")) {
                boolean MainMenu = true;
                while (MainMenu) {
                    System.out.println("Please select one of the following menu items:");
                    
                    System.out.println("(1) Capture a new series.");
                    System.out.println("(2) Search for a series.");
                    System.out.println("(3) Update series age restriction.");
                    System.out.println("(4) Delete a series.");
                    System.out.println("(5) Print series report - 2025.");
                    System.out.println("(6) Exit Application.");
                    System.out.print("Enter your choice: ");
                    
                    String menuOption = scanner.nextLine();

                    switch (menuOption) {
                        case "1":
                            seriesManager.captureSeries();
                            break;
                        case "2":
                            seriesManager.searchSeries();
                            break;
                        case "3":
                            seriesManager.updateSeries();
                            break;
                        case "4":
                            seriesManager.deleteSeries();
                            break;
                        case "5":
                            seriesManager.seriesReport();
                            break;
                        case "6":
                            seriesManager.exitSeriesApplication();
                            MainMenu = false;
                            continueApp = false;
                            break;
                        default:
                            System.out.println("Invalid option. Please try again.");
                            break;
                    }
                    
                    if (MainMenu) {
                        System.out.println("Enter (1) to return to main menu or any other key to exit");
                        String exitOption = scanner.nextLine();
                        if(!exitOption.equals("1")) {
                            MainMenu = false; 
                            continueApp = false;
                        }
                    }
                }
            } else {
                continueApp = false;
            }
        }
        if (continueApp) {
             seriesManager.exitSeriesApplication();
        }
    } 
} //Farrell, J. (2022). Java Programming. Andover: Cengage Learning.

    
    

