import java.util.TreeMap;

public class EventScheduler {
    // TreeMap keeps events sorted by date automatically - O(log n) insert/search
    private TreeMap<String, Event> events = new TreeMap<>();
    
    
  public void bookHall(String date, String time, String hallName, String eventName, int studentId) {
        String key = date + "_" + time + "_" + hallName; // Unique key prevents double booking
        
        if(events.containsKey(key)) {
            System.out.println(">> ERROR: " + hallName + " already booked on " + date + " at " + time);
        } else {
            Event newEvent = new Event(eventName, hallName, date, time, studentId);
            events.put(key, newEvent);
            System.out.println(">> SUCCESS: Booked " + hallName + " for " + eventName + " on " + date);
        }
    }
    
    public void cancelBooking(String date, String time, String hallName) {
        String key = date + "_" + time + "_" + hallName;
        if(events.remove(key) != null) {
            System.out.println(">> Booking cancelled for " + hallName + " on " + date);
        } else {
            System.out.println(">> No booking found for that slot");
        }
    }
    
   
  public void viewAllEvents() {
        System.out.println("\n=== All Campus Events - Sorted by Date ===");
        if(events.isEmpty()) {
            System.out.println("No events booked yet");
            return;
        }
        int count = 1;
        for(Event e : events.values()) {
            System.out.println(count + ". " + e);
            count++;
        }
    }
    
    
  public void viewEventsByDate(String date) {
        System.out.println("\n=== Events on " + date + " ===");
        boolean found = false;
        for(Event e : events.values()) {
            if(e.date.equals(date)) {
                System.out.println("- " + e);
                found = true;
            }
        }
        if(!found) System.out.println("No events on this date");
    }
}
