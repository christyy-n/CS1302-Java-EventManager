/**
 * This program allows the user to
 * create, view, and clear multiple events
 * @author Christy Nguyen
 * @version 11/29/2025
 */
import java.util.Scanner;
public class Main {
    private static Scanner in = new Scanner(System.in);
    /**
     * Allows user to choose the type of the event
     */
    public static void addEventMenu(){
        int choice = 0;
        System.out.println("Choose event type: ");
        System.out.println("1. General Type");
        System.out.println("2. Sports Event");
        System.out.println("3. Academic Event");
        System.out.print("Choice: ");
        choice = in.nextInt();
        in.nextLine();
        EventManager.addEvent(choice);
    }
    /**
     * 
     * @param args not used
     */
    public static void main(String[] args) {
        int option = 0;
        while (option != 5){
            //Display the menu
            System.out.println("--- Event Manager (Part 2, OOP) ---");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Search Event");
            System.out.println("4. Remove Event");
            System.out.println("5. Exit");

            System.out.print("Choose an option: ");
            option = in.nextInt();
            in.nextLine();
            if(option == 1){addEventMenu();}
            else if(option == 2){EventManager.viewEvents();}
            else if(option == 3){EventManager.searchEvent();}
            else if(option == 4){EventManager.removeEvent();}
            System.out.println(" ");
        }
        
    }
}
