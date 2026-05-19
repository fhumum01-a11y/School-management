import java.util.*;
public class Main_menu {
    public static Scanner scanner = new Scanner(System.in);


    public static void menu() {
        RegisterNewStudent User = new RegisterNewStudent();
        HelpDeskManager helpDeskManager = new HelpDeskManager();
        char choice = '\0';
        do {
            System.out.print(
                """
                    ****************************************
                    Welcome to the School Management System
                    ****************************************
                    Please select an option
                    1. Register New Student
                    2. Login
                    3. Help Desk
                    4. Exit
                    Enter choice here :"""
            );
            choice = scanner.next().charAt(0);
            Manager.fastclear();

            switch (choice) {
                case '1':
                    User.registerNewStudent();
                    break;
                case '2':
                    LoginMenu.Loginmenu();
                    break;
                case '3':
                    helpDeskManager.showHelpDeskMenu();
                    break;
                case '4':
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        } while (choice != '4');

    }
}
