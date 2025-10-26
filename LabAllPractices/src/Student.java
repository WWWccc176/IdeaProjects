import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person { // Student 继承 Person
    private ArrayList<Course> courses;
    private int averageGrade;
    private int yearOfStudy;

    /**
     * Constructs a new Student object, inheriting from Person.
     *
     * @param id           The student's ID number (inherited from Person).
     * @param name         The student's name (inherited from Person).
     * @param gender       The student's gender (inherited from Person).
     * @param courses      The list of courses the student is enrolled in.
     * @param averageGrade The student's average grade.
     * @param yearOfStudy  The student's year of study (1-4 for undergraduate).
     * @throws IllegalArgumentException if averageGrade, yearOfStudy, or course is invalid.
     */
    //构造器重载
    public Student(String id, String name, Gender gender, ArrayList<Course> courses, int averageGrade) {
        this(id, name, gender, courses, averageGrade, 1); // 调用本类的另一个构造器，yearOfStudy 默认设为 1
    }

    public Student(String id, String name, Gender gender, ArrayList<Course> courses, int averageGrade, int yearOfStudy) {
        super(id, name, gender); // 调用父类 Person 的构造器初始化 id, name, gender
        this.courses = courses;
        this.averageGrade = averageGrade;
        this.yearOfStudy = yearOfStudy;
    }

    //getter 方法和 toString() 方法
    @Override
    public String toString() {
        return "Student{" +
                "id='" + getId() + '\'' + // 使用父类的 getter 方法访问父类私有属性
                ", name='" + getName() + '\'' +
                ", gender=" + getGender() +
                ", courses=" + courses +
                ", averageGrade=" + averageGrade +
                ", yearOfStudy=" + yearOfStudy +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false; // 1. 调用父类 Person 的 equals() 方法比较父类属性 (例如 id)

        Student student = (Student) o;

        // 2. 比较 Student 类自身的属性 (例如 yearOfStudy, averageGrade, courses)
        if (yearOfStudy != student.yearOfStudy) return false;
        if (averageGrade != student.averageGrade) return false;
        return Objects.equals(courses, student.courses); // 使用 Objects.equals() 比较 List<Course>
    }

    @Override
    public int hashCode() {
        int result = super.hashCode(); // 1. 调用父类 Person 的 hashCode() 方法获取父类属性的哈希码
        result = 31 * result + yearOfStudy; // 2. 组合 Student 类自身的属性的哈希码
        result = 31 * result + averageGrade;
        result = 31 * result + (courses != null ? courses.hashCode() : 0); // 处理 courses 可能为 null 的情况
        return result;
    }
}