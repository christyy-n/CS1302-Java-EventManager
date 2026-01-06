/**
 * Represents a general event type with name, date, location, and attendance limit
 * @author Christy Nguyen
 * @version 11/29/2025
 */
public class Event implements Printable{
    private String name;
    private String date;
    private String location;
    private int attendance;
    /**
     * Creates an event with name, date, location, and attendance limit
     * @param name the name of the event
     * @param date the date of the event
     * @param location the location of the event
     * @param attendance the attendance limit of the event
     */
    public Event(String name, String date, String location, int attendance){
        this.name = name;
        this.date = date;
        this.location = location;
        this.attendance = attendance;
    }
    /**
     * Prints out the event details
     */
    public void printDetails(){
        String event = "Event: " + name + " | Date: " + date + " | Location: " + location + " | Attendance: " + attendance + " people";
        System.out.println(event);
    }
    /**
     * Gets the event name for the searchEvent() method
     * @return the event name as a String
     */
    public String getEventName(){
        return this.name;
    }
}
