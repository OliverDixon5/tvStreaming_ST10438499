package tvstreaming;

import java.util.Scanner;
import java.util.ArrayList;



// Users can add new series, search by ID, update age restrictions, delete series, and print a report
public class TvStreaming {
    
    static ArrayList<Series> seriesList = new ArrayList<>();
    
    public static void main(String[] args) {
        
        // Displays the main menu and handles user input to enter or exit the application
        Scanner input = new Scanner(System.in);
        
        int mainChoice;
        
        // Read user choice for main menu
        do {
            System.out.println("Latest Series - 2025");
            System.out.println("____________________");
            System.out.println("");
            System.out.println("Press 1 to Enter or 0 to exit.");
            
            mainChoice = input.nextInt();
            input.nextLine(); 

            switch (mainChoice) {
                case 1:
                    seriesMenu(input);
                    break;
                case 0:
                    System.out.println("Closing Menu.");
                    break;
                default:
                    System.out.println("Please Enter the correct input.");
            }
            
            System.out.println(); 
        } while (mainChoice != 0);
    }
    
    
    //variables
        public static class Series {
            int seriesId;
            String seriesName;
            int ageRestriction;
            int seriesLength;

    // constructor
        public Series(int seriesId, String seriesName, int ageRestriction, int seriesLength) {
            this.seriesId = seriesId;
            this.seriesName = seriesName;
            this.ageRestriction = ageRestriction;
            this.seriesLength = seriesLength;
        }   

    // Prints all details of the series 
        public void printInfo() {
            System.out.println("ID: " + seriesId);
            System.out.println("Name: " + seriesName);
            System.out.println("Age Restriction: " + ageRestriction);
            System.out.println("Episodes: " + seriesLength);
        }
    }
        
        
    //Sub menu
    
    // Allows the user to add, search, update, delete, or print series
        
    public static void seriesMenu(Scanner input) {
        
        int menuChoice;
        
        // Display menu options for series management
        do {
            System.out.println("Please select one of the following menu items: ");
            System.out.println("");
            
            System.out.println("(1)Capture a new Series.");
            System.out.println("(2)Search for a Series.");
            System.out.println("(3)Update series age restriction.");
            System.out.println("(4)Delete a series.");
            System.out.println("(5)Print Series report");
            System.out.println("(6)Exit Application.");

            menuChoice = input.nextInt();
            input.nextLine(); 

            switch (menuChoice) {
                case 1:
                    newSeries(input);
                    break;
                case 2:
                    searchSeries(input);
                    break;
                case 3:
                    ageSeries(input);
                    break;
                case 4:
                    delSeries(input);
                    break;    
                case 5:
                    reportSeries(input);
                    break;    
                case 6:
                    System.out.println("test");
                    System.out.println("Returning to Main Menu");
                    break;
                default:
                    System.out.println("Please Enter the correct input.");
            }
            
            System.out.println();
        } while (menuChoice != 6);
    }
    
    //creat a series 1
    public static void newSeries(Scanner input) {
        
        //Asks the user for series ID, series name, age restriction, number of episodes
        
        System.out.println("Create a New Series");
        System.out.println("");

    //Series ID
    
        int seriesId;
        while (true) {
            System.out.print("Enter the new series Id: ");
        if (input.hasNextInt()) {
                seriesId = input.nextInt();
                input.nextLine(); 
                
            if (seriesId > 0 && seriesId <= 999) {
                break;
            } else {
                System.out.println("Your series id is outside of the range");
            }
        } else {
            System.out.println("Your didnt enter a correct series id.");
            input.nextLine(); 
            }
        }

    //Series Name
    
        String seriesName;
        while (true) {
            System.out.print("Enter the new series Name: ");
            seriesName = input.nextLine();
        if (!seriesName.isEmpty()) {
            break;
        } else {
            System.out.println("You have to enter a correct series name");
            }
        }

    //Age Restriction
    
        int ageRestriction;
        while (true) {
            System.out.print("Enter the Age Restriction: ");
        if (input.hasNextInt()) {
                ageRestriction = input.nextInt();
                input.nextLine(); 
            if (ageRestriction >= 2 && ageRestriction <= 18) {
                break;
            } else {
                System.out.println("You entered a number outside of the range");
            }
        } else {
            System.out.println("You didnt enter a correct age restriction");
            input.nextLine(); 
            }
        }

    //Series Length
    
        int seriesLength;
        while (true) {
            System.out.print("Enter the number of episodes for " + seriesName + ": ");
        if (input.hasNextInt()) {
            seriesLength = input.nextInt();
            input.nextLine(); 
            if (seriesLength > 0) {
                break;
            } else {
                System.out.println("You have to enter a correct number of episodes");
            }
        } else {
            System.out.println("You didnt enter a correct number of episodes");
            input.nextLine(); 
            }
        }

        //Create and store the series
        Series newSeries = new Series(seriesId, seriesName, ageRestriction, seriesLength);
        seriesList.add(newSeries);
        
        System.out.println("-----------------------------");
        System.out.println("Series Captured Successfully!");
        System.out.println("-----------------------------");
        }
    
    //search series 2
    public static void searchSeries(Scanner input) {
        System.out.println("Search Series");
        System.out.println("-------------");
        
        //Checks each series in the list and if the id matches then it displays series info
        int searchId;
        while (true) {
            System.out.print("Enter the Series ID to search for: ");
        if (input.hasNextInt()) {
            searchId = input.nextInt();
            input.nextLine(); // consume newline
            break;
        } else {
            System.out.println("You didnt enter a correct series ID");
            input.nextLine(); 
            }
        }
    
        boolean found = false;
    
        for (Series s : seriesList) {
            if (s.seriesId == searchId) {
                System.out.println("Series Found:");
                s.printInfo();  
                found = true;
            break;
            }
        }
    
        if (!found) {
            System.out.println("No series found with ID " + searchId);
        }
        
        System.out.println("-------------");
  
    }
    
    //age restriction 3
    public static void ageSeries(Scanner input) {

        System.out.println("Update Series Age Restriction");
        System.out.println("----------------------------");

        
        int searchId;
        while (true) {
            System.out.print("Enter the Series ID to update: ");
        if (input.hasNextInt()) {
            searchId = input.nextInt();
            input.nextLine(); 
            break;
        } else {
            System.out.println("You have entered an incorrect series");
            input.nextLine(); 
            }
        }

    
        Series foundSeries = null;
        for (Series s : seriesList) {
        if (s.seriesId == searchId) {
            foundSeries = s;
            break;
            }
        }

        if (foundSeries == null) {
            System.out.println("No series found with ID " + searchId);
            return;
        }

    
        int newAge;
        while (true) {
            System.out.print("Enter the new Age Restriction (2-18) for " + foundSeries.seriesName + ": ");
            if (input.hasNextInt()) {
                newAge = input.nextInt();
                input.nextLine(); 
                if (newAge >= 2 && newAge <= 18) {
                    break;
                } else {
                    System.out.println("You have to enter an age bettween 2 and 18");
                }
            } else {
                System.out.println("You have entered an incorrect number");
                input.nextLine(); 
            }
        }

    
        foundSeries.ageRestriction = newAge;
        System.out.println("Age restriction for series " + foundSeries.seriesName + " updated successfully to " + newAge + "!");
    }
    
    
    //delete a series 4
    public static void delSeries(Scanner input) {
        
        System.out.println("Delete a Series");
        System.out.println("----------------");

        
        // Method to delete a series from the list
        
        int searchId;
        while (true) {
            System.out.print("Enter the Series Id to delete: ");
            if (input.hasNextInt()) {
                searchId = input.nextInt();
                input.nextLine(); 
                break;
            } else {
                System.out.println("You have entered the incorrect seriers id");
                input.nextLine(); 
            }
        }

    
        Series foundSeries = null;
        for (Series s : seriesList) {
            if (s.seriesId == searchId) {
                foundSeries = s;
                break;
            }
        }

        if (foundSeries == null) {
            System.out.println("No series found with ID " + searchId);
            return;
        }

    
        System.out.print("Are you sure you want to delete the series? " + foundSeries.seriesName + " y or n: ");
        String confirm = input.nextLine();
        
        if (confirm.equals("y")) {
            seriesList.remove(foundSeries);
            System.out.println("Series " + foundSeries.seriesName + " deleted successfully");
        } else {
            System.out.println("You have chosen to not delete: "+ foundSeries.seriesName);
        }
    }
    
    //series report 5
    public static void reportSeries(Scanner input) {
        System.out.println("Series Report");
        System.out.println("-------------");
        
        //Displays each series info
        
        if (seriesList.isEmpty()) {
            System.out.println("There are no series yet");
            return;
        }

        for (Series s : seriesList) {
            s.printInfo();  
            System.out.println("---------------------"); 
        }
        }
    
}
