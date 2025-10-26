import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

/**
 * 教学用示例代码。
 */

public class Student1 {
    //enum gender
    public enum Gender {
        MALE, FEMALE, NON_BINARY, DONT_WANT_TO_SAY //一般枚举的数据需要全部大写，而且可以限制输出的范围只能是我设置的类型。
    }

    //private classes
    private String name;
    private String idNumber;
    private Gender Gender;       // 添加枚举类型字段
    private ArrayList<String> Courses;
    private int averageGrade;
    private int yearOfStudy; // 添加 yearOfStudy 字段
    private static final int GRADE_TO_PASS = 40; // 定义及格分数线常量

    //limits of grade upperbound
    private static final int MAX_GRADE = 100;

    public Student1(String name, String idNumber, Gender gender, ArrayList<String> Courses,int yearOfStudy, int averageGrade) {
        this.name = name;
        this.idNumber = idNumber;
        this.Gender = gender;
        this.Courses = Courses;
        this.yearOfStudy = yearOfStudy;
        this.averageGrade = averageGrade;

        //成绩范围检查
        if (averageGrade < 0) {
            throw new IllegalArgumentException("average grade must be a positive number");
        }
        if (averageGrade > MAX_GRADE) {
            throw new IllegalArgumentException("average grade must not larger than 100");
        }
        this.averageGrade = averageGrade;
    }

    //Getter
    public String getName() {
        return name;
    }

    public String getIdNumber() {
        return idNumber;
    }

    /**
     * 返回一个Arraylist的List copy, 安全性高。
     * 添加了对课程代码的考察
     */
    public ArrayList<String> getCourses() {
        return new ArrayList<>(List.copyOf(Filteraion(Courses)));
    }

    public Gender getGender() {  // 添加 Gender 的 Getter
        return Gender;
    }

    public int getAverageGrade() {
        return averageGrade;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    @Override
    public String toString() {
        return "Student {id=" + idNumber + ", name=" +
                name + ", gender=" + Gender + ", Courses=" +
                Courses + ", averageGrade=" + averageGrade +
                ", averageGrade=" + yearOfStudy + "}";
    }

    //验证课程是否合规的方法
    //输出字符串
    private static List<String> Filteraion(List<String> inputList) {
        List<String> Validlist = new ArrayList<>();
        for (String str : inputList) {
            if (isValidCourse(str)) {
                Validlist.add(str);
            }
            if (!isValidCourse(str)) {
                Validlist.add("Course code is not valid");
            }
        }
        return Validlist;
    }

    //验证单个字符串是否符合规则
    private static boolean isValidCourse(String course) {
        if (course == null || course.length() != 6) {
            throw new IllegalArgumentException("You must enter a valid course");
        }
        for (int i = 0; i < 3; i++) {
            char c = course.charAt(i);
            if (!Character.isUpperCase(c)) {
                return false;
            }
        }
        for (int i = 3; i < 6; i++) {
            char c = course.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    //判断年级合法性
    private boolean isValidYearOfStudy(int yearOfStudy) {
        return yearOfStudy >= 1 && yearOfStudy <= 4;
    }

    public void endOfYear() {
        if (averageGrade >= GRADE_TO_PASS) {
            if (yearOfStudy < 4) {
                yearOfStudy++; // 升到下一年级
                System.out.println("Student " + name + " has progressed to year " + yearOfStudy + ".");
            } else {
                System.out.println("Congratulations, Student " + name + ", you have graduated!"); // final year, graduated
            }
        } else {
            System.out.println("Student " + name + " did not pass and remains in year " + yearOfStudy + "."); // did not pass, remain in current year
        }
    }
}
