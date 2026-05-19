import java.util.Scanner;

public class RegisterNewStudent implements Registration{

    Scanner scanner = new Scanner(System.in);
    Manager manager = new Manager();


    @Override
    public void registerNewStudent() {

        char choice ;
        Student newStudent = new Student();
        System.out.print("First Name :");
        newStudent.firstName = scanner.next();
        manager.fastclear();

        System.out.print("Last Name :");
        newStudent.lastName = scanner.next();
        manager.fastclear();

        newStudent.fullName = newStudent.firstName + " " + newStudent.lastName;
        System.out.print("Student Number :");
        newStudent.studentNumber = scanner.next();
        manager.fastclear();

        System.out.print(
                """
                    ****************************
                         Choose the Degree
                    ****************************
                """
        );
        manager.courseList();
        System.out.print("Enter choice here :");
        choice = scanner.next().charAt(0);
        manager.fastclear();

        int DegreePosition = choice - '1';
        if(manager.getAllCourses().isEmpty()) {
            System.out.print("No courses available at the moment!!\n\n");
            return;
        }
        System.out.print(
                """
                    ****************************
                            Choose Module
                    ****************************
                """
        );


        
        int count = 1;
        while(count != manager.getCourseByPosition(DegreePosition).noOfModules) {
            
        
           for(int i = 0 ; i < manager.getCourseByPosition(DegreePosition).getModules().size(); i++) {
                
                System.out.println((i+1) + ". " + manager.getCourseByPosition(DegreePosition).getModules().get(i).getModuleName());
                
            }
            System.out.print("Enter choice here :");
            choice = scanner.next().charAt(0);
            manager.fastclear();

            int modulePosition = choice - '1';
            newStudent.addModule(manager.getCourseByPosition(DegreePosition).getModules().get(modulePosition).getModuleName());
            count++;}



        
        newStudent.course = manager.getCourseByPosition(DegreePosition).getCourseName();
        manager.setStudentList(newStudent);
        System.out.print(
            """
                New Student Registered Successfully!
                ************************************
                           Student INFO
                ************************************
            """       
                                
        );

        System.out.println("Full name     : "+newStudent.fullName);
        System.out.println("Student num   :"+newStudent.studentNumber);
        System.out.println("Degree        :"+newStudent.course);
        System.out.println("Level of study:"+manager.getCourseByPosition(DegreePosition).getLevel()+"\n\n");
        


    }

    
    public void login() {
        System.out.print("Enter your Student number :");
        String studentNumber = scanner.next();
        manager.fastclear();

        Student student = manager.findStudentByNumber(studentNumber);

        if (student == null) {
            System.out.print("Student does not exist in our system!!\n\n");
            return;
        }

        System.out.print("Welcome back " + student.fullName + "\n\n");
        StudentMenu.studentMenu(studentNumber);
    }
}
