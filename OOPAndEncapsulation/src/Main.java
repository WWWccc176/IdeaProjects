import java.util.ArrayList;

public class Main {
    //fields, or instance variables
    String name;
    String idNumber;
    char gender;//'F' for female, 'M' foe female
    ArrayList<String> Courses;
    int averageGrade;

    //constructor
    public Main(String name, String idNumber, char gender, ArrayList<String> Courses, int averageGrade) {
        this.name = name;
        this.idNumber = idNumber;
        this.gender = gender;
        this.Courses = Courses;
        this.averageGrade = averageGrade;
    }

    //Getter
    public String getName() {
        return this.name;
    }
    public String getIdNumber() {
        return this.idNumber;
    }
    public ArrayList<String> getCourses() {
        return this.Courses;
    }
}