public class Controller {
    public static void main(String[] args) {
        Student me = new Student(
                "12345678",
                "Ccc L",
                "Male",
                new String[]{"CPT206", "MTH208", "MTH232", "FIN202"},
                70
        );

        String[] myCourses = me.getCourses(); // 获取课程数组的引用
        myCourses[0] = "NEW_COURSE";

        // 使用 getter 方法访问 Student 对象的数据
        System.out.println("学生姓名: " + me.getName());
        System.out.println("学生学号: " + me.getId());
        System.out.println("学生性别: " + me.getGender());
        System.out.println("学生平均成绩: " + me.getAverageGrade());
        System.out.println("学生课程列表: " + java.util.Arrays.toString(me.getCourses()));// 打印数组内容
    }
}
