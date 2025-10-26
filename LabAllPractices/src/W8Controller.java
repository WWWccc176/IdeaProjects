import java.util.ArrayList;
import java.util.List;

public class W8Controller {
    public static void main(String[] args) {
        ArrayList<String> Courses = new ArrayList<>(
                List.of("CPT206", "MTH208", "PHY302")
        );
        Student1 me = new Student1("Ccc.L", "123", Student1.Gender.MALE, Courses,4, 70);

        System.out.println("学生姓名: " + me.getName());
        System.out.println("学生学号: " + me.getIdNumber());
        System.out.println("学生性别: " + me.getGender());
        System.out.println("学生平均成绩: " + me.getAverageGrade());
        System.out.println("学生课程列表: " + me.getCourses());
        System.out.println("学生年级: " + me.getYearOfStudy());

        System.out.println(me);
    }
}
