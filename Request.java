public class Request {
    // Simple structure for a student help desk request
    private String studentNumber;
    private String message;

    public Request(String studentNumber, String message) {
        this.studentNumber = studentNumber;
        this.message = message;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "Student: " + studentNumber + " | Issue: " + message;
    }
}
