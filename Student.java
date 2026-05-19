public class Student {
    String firstName, lastName, fullName, studentNumber, course;
    
    MyArrayList<String> modules = new MyArrayList<>();

    public void addModule(String module) {
        modules.add(module);
    }

    
    public String toString() {
        return "Full Name: " + fullName +
                "\nStudent Number: " + studentNumber +
                "\nCourse: " + course +
                "\nModules: " + modules;
    }
}



