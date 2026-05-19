public class course {
    private String courseName;
    private char level;
    int noOfModules;
    private MyArrayList<Module> modules = new MyArrayList<>();

    public void setModule(String moduleCode, String moduleName) {
        Module newModule = new Module();
        newModule.setModuleCode(moduleCode);
        newModule.setModuleName(moduleName);
        modules.add(newModule);
    }

    public MyArrayList<Module> getModules() 
    {
        return modules;
    }

    public void setCourseName(String CourseName) {
        courseName = CourseName;
    }
    public String getCourseName() {
        return courseName;
    }

    public void setLevel(char Level) {
        level = Level;
    }
    public char getLevel() {
        return level;
    }


}
