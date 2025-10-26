import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Objects;

public class Student {
    private String id;//”Private“ 可以将数据封存在一个类里，使之不能被外部的方法修改。安全性高。
    private String name;
    private String gender;
    private String[] courses;
    private int averageGrade;

    public Student(String id, String name, String gender, String[] courses, int averageGrade) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.courses = courses;
        this.averageGrade = averageGrade;
    }

    //getter
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String[] getCourses() {
        return Arrays.copyOf(courses, courses.length); // 注意：直接返回数组引用，可能存在安全隐患，直接使用拷贝Array的副本会更安全
    }

    public int getAverageGrade() {
        return averageGrade;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // 基于 id 字段生成 hashCode
    }
}
