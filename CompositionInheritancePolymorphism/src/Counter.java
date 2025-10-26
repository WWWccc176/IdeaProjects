public class Counter {

    private static int count = 0; // 类变量 (静态变量)，所有 Counter 对象共享

    public Counter() {
        count++; // 每次创建 Counter 对象，count 加 1
    }

    public static int getCount() { // 静态方法，访问类变量
        return count;
    }

    public void displayCount() {
        System.out.println("当前 Counter 对象数量: " + count);
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.displayCount(); // 输出：当前 Counter 对象数量: 3
        c2.displayCount(); // 输出：当前 Counter 对象数量: 3
        c3.displayCount(); // 输出：当前 Counter 对象数量: 3

        System.out.println("总 Counter 对象数量: " + Counter.getCount()); // 通过类名访问静态方法，输出：总 Counter 对象数量: 3
    }
}


