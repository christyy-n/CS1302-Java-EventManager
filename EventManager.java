import java.util.ArrayList;
import java.util.Scanner;
/**
 * Manages the events by creating, viewing, and removing the event
 * @author Christy Nguyen
 * @version 12/01/2025
 */
public class EventManager {
    private static ArrayList<Event> events = new ArrayList<>();
    private static Event event;
    private static Scanner in = new Scanner(System.in);
    /**
     * This method asks the users for event details
     * and stores them in variables.
     * @param choice the choice that the user make for the event type
     */
    public static void addEvent(int choice){
        
        System.out.print("Enter event name: ");
        String eventName = in.nextLine();
        System.out.print("Enter event date: ");
        String eventDate = in.nextLine();
        System.out.print("Enter event location: ");
        String eventLocation = in.nextLine();
        System.out.print("Enter expected attendance: ");
        int eventAttendance = in.nextInt();
        in.nextLine();
        if (choice == 1){
            event = new Event(eventName, eventDate, eventLocation, eventAttendance);
        }
        else if (choice == 2){
            System.out.print("Enter sport type: ");
            String sportType = in.nextLine();
            event = new SportsEvent(eventName, eventDate, eventLocation, eventAttendance, sportType);
            
        }
        else if (choice == 3){
            System.out.print("Enter subject area: ");
            String subjectArea = in.nextLine();
            event = new AcademicEvent(eventName, eventDate, eventLocation, eventAttendance, subjectArea);
        }
        events.add(event);
        System.out.println("Event added!");
        
    }
    /**
     * This method prints out all the events
     */
    public static void viewEvents(){
        if(events.size() == 0){
            System.out.println("No event stored.");
        }
        else{
            for(Event e : events){
                e.printDetails();
                System.out.println("");
            }
        }
    }
    /**
     * This method removes the event 
     */
    public static void removeEvent(){
        System.out.print("Enter event name to remove: ");
        String eventName = in.nextLine();
        for(Event e : events){
            if(eventName.equals(e.getEventName())){
                event = e;
            }
        }
        events.remove(event);
        System.out.println("Event removed.");
        
    }
    /**
     * Allows the user to search an event and prints out the event details
     */
    public static void searchEvent(){
        System.out.print("Enter event name to search: ");
        boolean found = false;
        String eventName = in.nextLine();
        for(Event e : events){
            if(eventName.equals(e.getEventName())){
                System.out.println("Event found: ");
                e.printDetails();
                event = e;
                found = true;
            }
        }
        if(!found){
            System.out.println("No results. Check your spelling.");
        }
    }
}
