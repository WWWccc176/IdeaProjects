import java.util.ArrayList;
import java.util.List;

public class Controller {
    public static void main(String[] args) {
        ArrayList<String> myCourses = new ArrayList<>(
                List.of("CPT208", "CPT401")
        );

        Main me = new Main("Liu", "123", 'M', myCourses, 65);

        System.out.println("My name is: " + me.getName() + ".");
        System.out.println("My id is: " + me.getIdNumber() + ".");

        me.Courses.add("not a course");
        System.out.println("My course is: " + me.getCourses() + ".");
    }
}
