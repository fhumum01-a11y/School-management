
public class Manager {
    String T_firstName,T_lastName,T_fullName,T_studentNumber;
    private static MyArrayList<course> allCourses = new MyArrayList<>();
    private static MyArrayList<Student> studentsList = new MyArrayList<>();
  
    public static void setStudentList(Student newStudent) {
        studentsList.add(newStudent);
    }

    public static MyArrayList<Student> getStudentList() {
        return studentsList;
    }

    public static Student findStudentByNumber(String studentNumber) {
        for (Student student : studentsList) {
            if (student.studentNumber.equals(studentNumber)) {
                return student;
            }
            
        }
        System.out.print ("\033[31m" + "Student not found!" + "\033[0m \n");
        return null;
    }

    public course getCourseByPosition(int position) {
        return allCourses.get(position);
    }

    public List<course> getAllCourses() {
        return allCourses;
    }
    public static void setAllCourses(course newCourse) {
        allCourses.add(newCourse);
    }

    public void courseList() {
        int count = 1;
        for (course currentCourse : allCourses) {
            System.out.println(count + ". " + currentCourse.getCourseName());
            count++;
        }
    }

    public static void fastclear() {
        System.out.print("\033[H\033[2J");
    }
}
