public class LoginMenu {

    public static void Loginmenu() {
        char choice;
        String T_studentNum ;
        
        System.out.println(
            """
                ***************************************
                Welcome to the university of Marvish
                ***************************************
                Please select your role
                1. Manager
                2. Student
                3. Exit
                Enter choice here :"""
        );
        choice = Main_menu.scanner.next().charAt(0);
        Manager.fastclear();
        
        switch (choice) {
            case '1':
                ManagerMenu.managerMenu();
                break;
            case '2':
                System.out.print("Enter your Student number :");
                T_studentNum = Main_menu.scanner.next();
                
                StudentMenu.studentMenu(T_studentNum);
                break;
            case '3':
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }

    }
}