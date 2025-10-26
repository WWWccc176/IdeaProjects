import java.util.ArrayList;
import java.util.List;

public class W9controller {
    public static void main(String[] args) {
        ArrayList<String> Courses = new ArrayList<>(
                List.of("CPT206", "MTH208", "PHY302")
        );

        Person s1 = new Student("S12345678", "Alice", Person.Gender.FEMALE, null, 80, 2); // 创建 Student 对象
        Person s2 = new Student("S87654321", "Bob", Person.Gender.MALE, null, 70, 3); // 创建 Student 对象
        Person p1 = new Person("Charlie", Person.Gender.MALE); // 创建 Person 对象

        System.out.println("Number of people = " + Person.getNumberOfPeople()); // 调用 Person.getNumberOfPeople() 静态方法
    }
}
