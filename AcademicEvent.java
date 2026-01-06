/**
 * Represents the academic event type
 * @author Christy Nguyen
 * @version 11/29/2025
 */
public class AcademicEvent extends Event{
    private String subjectArea;
    /**
     * Creats an academic event with the given information and the subject area
     * @param name the name of the event
     * @param date the date of the event
     * @param location the location of the event
     * @param attendance the attendance limit 
     * @param subjectArea the subject area of the event
     */
    public AcademicEvent(String name, String date, String location, int attendance, String subjectArea){
        super(name, date, location, attendance);
        this.subjectArea = subjectArea;
    }
    /**
     * Prints out the academic event details
     */
    @Override
    public void printDetails(){
        super.printDetails();
        System.out.println("Type: Academic (" + subjectArea + ")");
        
    }
}
