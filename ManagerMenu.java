public class ManagerMenu {
    static Manager manager = new Manager();
    public static void managerMenu() {
        System.out.print("""
            ***************************************
            Welcome to the School Management System
            ***************************************
            Please select an option
            1. Add Course
            2. Add Module
            3. View Students
            4. View Courses
            5. Exit
            Enter choice here :"""
        );
        char choice = Main_menu.scanner.next().charAt(0);
        manager.fastclear();

        switch(choice) {
            case '1':
                System.out.print("""
                    ****************************
                             Add Course
                    ****************************
                        """
                );
                System.out.print("Enter Course Name :");
                AcademicService.T_courseName = Main_menu.scanner.next();
                manager.fastclear();
                System.out.print("Enter Course Level :");
                AcademicService.T_level = Main_menu.scanner.next().charAt(0);
                manager.fastclear();
                System.out.print("Enter number of modules Required :");
                AcademicService.T_noOfModules = Main_menu.scanner.nextInt();
                manager.fastclear();

                AcademicService.setCourse(AcademicService.T_courseName, AcademicService.T_level,AcademicService.T_noOfModules);
                break;
            case '2':
                System.out.print("Enter the Course Name to add module to :");
                AcademicService.T_courseName = Main_menu.scanner.next();
                manager.fastclear();
                System.out.print("Enter the Course Level :");
                AcademicService.T_level = Main_menu.scanner.next().charAt(0);
                manager.fastclear();
                System.out.print("""
                    ****************************
                             Add Module
                    ****************************
                        """
                );
                for(course n : AcademicService.getCourse()) {
                    if (n.getCourseName().equals(AcademicService.T_courseName) && n.getLevel() == AcademicService.T_level) {
                        System.out.print("rEnter Module Code :");
                        String moduleCode = Main_menu.scanner.next();
                        manager.fastclear();
                        System.out.print("Enter Module Name :");
                        String moduleName = Main_menu.scanner.next();
                        manager.fastclear();
                        n.setModule(moduleCode, moduleName);
                        break;
                    }
                    System.out.print("\033[31mCourse not found\033[0m\n\n");
                }
                break;
            case '3':
                // code to view students
                break;
            case '4':
                for (course n: AcademicService.getCourse()) {
                    System.out.println("Course Name : " + n.getCourseName());
                    System.out.println("Course Level : " + n.getLevel());
                    System.out.println(
                        """
                        *********************
                           List of Modules
                        *********************     
                        """
                    );
                    for (Module m : n.getModules()) {
                        System.out.println("Module Code : " + m.getModuleCode());
                        System.out.println("Module Name : " + m.getModuleName());
                    }
                    System.out.println();
                }
                break;
            case '5':
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
    }
}