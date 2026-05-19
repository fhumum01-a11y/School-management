public class StudentMenu {

    private static Hostel hostel = new Hostel(10, 2, 001); // shared hostel instance for student room allocation
    private static LibraryEventManager LibraryResources = new LibraryEventManager();
    
    public static void studentMenu(String studentNumber) {
        char choice = '\0';// initialize choice as null

        for(Student s : Manager.getStudentList()) {
            if(s.studentNumber.equals(studentNumber)) {
                do {
                    System.out.print(
                    """
                        ****************************************
                        Welcome Student - School Management System
                        ****************************************
                        Please select an option
                        1. View My Details
                        2. Hostel - View My Room
                        3. Hostel - View All Rooms
                        4. Request for A room
                        5. Library Resources
                        6. Exit
                        Enter choice here :"""
                    );
                    choice = Main_menu.scanner.next().charAt(0);
                    Manager.fastclear();

                    switch (choice) {
                        case '1':
                            viewStudentDetails(studentNumber);
                            break;
                        case '2':
                            viewMyRoom(studentNumber);
                            break;
                        case '3':
                            hostel.displayAll();
                            break;
                        case '4':
                            System.out.print("Enter the room Number :");
                            choice = Main_menu.scanner.next().charAt(0);
                            hostel.allocateStudent(studentNumber, choice);
                            break;
                        case '5':
                            LibraryResources.runMenu();
                        case '6':
                            System.out.println("Logging out...\n");
                            return;
                        default:
                            System.out.println("Invalid choice\n");
                            break;
                    }
                } while (choice != '5');
            }
        }
        System.out.println("Student Not found !");
        return;
        
    }

    
    private static void viewStudentDetails(String studentNumber) { 
        Manager manager = new Manager(); // create a new manager instance to access the shared student list
        Student student = manager.findStudentByNumber(studentNumber); // fetches from shared global student list
        if (student != null) {
            System.out.println(student.toString());
        } else {
            System.out.println("Student not found!\n");
        }
    }

    private static void viewMyRoom(String studentNumber) {
        int roomNumber = hostel.findStudent(studentNumber);
        if (roomNumber != -1) {
            hostel.displayRoom(roomNumber);
        } else {
            System.out.println("You are not allocated to any room.\n");
        }
    }


}
