public class Module{

    private String moduleCode ,moduleName;
    private MyArrayList<String> studentNumbers= new MyArrayList<>();


    public void addStudent(String studentNumber) {
        studentNumbers.add(studentNumber);
    }

    public MyArrayList<String> getStudent() {
        return studentNumbers;
    }
    
    
    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }
    public String getModuleCode() {
        return moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

}



