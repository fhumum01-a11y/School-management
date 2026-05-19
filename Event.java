public class Event {
    String eventName;
    String hallName;
    String date; // Format: YYYY-MM-DD for proper sorting
    String time;
    int bookedByStudentId;
    
    public Event(String eventName, String hallName, String date, String time, int bookedByStudentId) {
        this.eventName = eventName;
        this.hallName = hallName;
        this.date = date;
        this.time = time;
        this.bookedByStudentId = bookedByStudentId;
    }
    
    @Override
    public String toString() {
        return date + " " + time + " | " + hallName + " | " + eventName + " | StudentID: " + bookedByStudentId;
    }
}
