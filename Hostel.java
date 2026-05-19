

public class Hostel {
    private MyStack<String>[] rooms; // Array to store room stacks
    private int totalRooms;
    private int bedsPerRoom;
    private int startRoomNumber;

    @SuppressWarnings("unchecked")
    public Hostel(int totalRooms, int bedsPerRoom, int startRoomNumber) {
        this.totalRooms = totalRooms;
        this.bedsPerRoom = bedsPerRoom;
        this.startRoomNumber = startRoomNumber;
        this.rooms = new MyStack[totalRooms]; // initializing the rooms array

        for (int i = 0; i < totalRooms; i++) { // initializing all rooms as empty
            this.rooms[i] = new MyStack<>();
        }
    }

    private int getRoomNumber(int index) { // converts array index to actual room number
        return startRoomNumber + index;
    }

    private int getIndex(int roomNumber) { // converts actual room number to array index 
        return roomNumber - startRoomNumber; // assuming room number are sequentionce and start from startRoonNumber 
    }
       
    public boolean allocateStudent(String studentNumber, int roomNumber) {
        int index = roomNumber-'0';
        System.out.println("index     :"+ index);
        System.out.println("Total rooms :"+ totalRooms);
        if (index < 0 || index >= totalRooms) {
            System.out.println("Invalid room number!");
            return false;
        }
         // this one just cgeck if the room is full or not by counting the occupants in that room and comparing 
        int currentOccupants = countOccupants(index);
        if (currentOccupants >= bedsPerRoom) {
            System.out.println("Room " + roomNumber + " is full!");
            return false;
        }
         // this one check if the student is only allocated to one room by searching for the student in all rooms 
        if (findStudent(studentNumber) != -1) {
            System.out.println("Student already has a room!");
            return false;
        }
           // if all the above checks are passed then we can allocate the student to the room 
        rooms[index].push(studentNumber);

        System.out.println("Student " + studentNumber + " allocated to Room " + index);
        return true;
    }
        // this count the number of students in a room by by traversing the liked list of the room and counting the nodes utill it reaches the end of that linked list
    private int countOccupants(int index) {
        return rooms[index].size();
    }

    public int findStudent(String studentNumber) { // returns room number if student is found, otherwize returns -1
        for (int i = 0; i < totalRooms; i++) {
            if (rooms[i].contains(studentNumber)) {
                return getRoomNumber(i);
            }
        }
        return -1;
    }

    public boolean removeStudent(String studentNumber) {
        for (int i = 0; i < totalRooms; i++) {
            if (rooms[i].remove(studentNumber)) {
                System.out.println("Student " + studentNumber + " removed from Room " + getRoomNumber(i));
                return true;
            }
        }
        System.out.println("Student not found in any room!");
        return false;
    }

    public void displayAll() {
        System.out.println("\n================ HOSTEL ALLOCATION ================");

        for (int i = 0; i < totalRooms; i++) {
            int roomNum = getRoomNumber(i);
            int count = countOccupants(i);
            System.out.print("Room " + roomNum + " [" + count + "/" + bedsPerRoom + "]: ");

            if (rooms[i].isEmpty()) {
                System.out.println("(empty)");
            } else {
                boolean first = true;
                for (String student : rooms[i]) {
                    if (!first) {
                        System.out.print(", ");
                    }
                    System.out.print(student);
                    first = false;
                }
                System.out.println();
            }
        }

        System.out.println();
    }

    public void displayRoom(int roomNumber) {
        int index = getIndex(roomNumber);
        if (index < 0 || index >= totalRooms) {
            System.out.println("Invalid room!");
            return;
        }

        System.out.println("\n--- Room " + roomNumber + " ---");
        int count = countOccupants(index);
        System.out.println("Occupancy: " + count + "/" + bedsPerRoom);

        if (rooms[index].isEmpty()) {
            System.out.println("No occupants.");
        } else {
            for (String student : rooms[index]) {
                System.out.println("  -> " + student);
            }
        }
    }
}


