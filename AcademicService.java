public class AcademicService {
    public static String T_courseName;
    public static char T_level;
    public static int T_noOfModules;
    static Manager manager = new Manager();
    private static MyArrayList<course> courses = new MyArrayList<>();
    

    public static void setCourse(String courseName, char level,int noOfModules) {
        course newCourse = new course();
        newCourse.setCourseName(courseName);
        newCourse.setLevel(level);
        newCourse.noOfModules = noOfModules;
        courses.add(newCourse);
        manager.setAllCourses(newCourse);
        
    }
    public static MyArrayList<course> getCourse() {
        return courses;
    }
}