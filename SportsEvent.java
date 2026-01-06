/**
 * Represents the sport event type
 * @author Christy Nguyen
 * @version 11/29/2025
 */
public class SportsEvent extends Event{
    private String sportType;
    /**
     * Creates a sport event with the given information and sport type
     * @param name the name of the event
     * @param date the date of the event
     * @param location the location of the event
     * @param attendance the attendance limit
     * @param sportType the type of sport
     */
    public SportsEvent(String name, String date, String location, int attendance, String sportType){
        super(name, date, location, attendance);
        this.sportType = sportType;
    }
    /**
     * Prints out the sport event details
     */
    @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Type: Sport (" + sportType + ")");
        
    }
}
