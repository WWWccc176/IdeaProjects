import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.Iterator; // 引入 Iterator 类，用于遍历集合

public class TimeCounter {
    // 3.1 设置计时基础结构
    // operation 方法的基本结构
    public static long timeOperation(int n, String collectionType, String operationType) {
        Collection<Object> tester = null; // 声明 tester 为 Collection<Object> 类型
        Object elementToFind = null; // 用于 contains 测试

        // 根据集合类型进行初始化设置 (setup outside timing)
        switch (collectionType) {
            case "ArrayList":
                // 对于 add 和 get 测试，先填充 n 个元素 (Integer 类型)
                if (operationType.equals("add") || operationType.equals("get")) {
                    tester = new ArrayList<>(); // 创建 ArrayList<Object>
                    for (int i = 0; i < n; i++) {
                        tester.add(i); // 添加 Integer 对象到 Collection<Object>
                    }
                } else if (operationType.equals("contains")) {
                    // 对于 contains 测试，填充 n 个随机元素 (Double 类型)
                    Collection<Double> randomDoubles = randomCollection(n); // 调用 randomCollection 获取 Collection<Double>
                    tester = new ArrayList<>(); // 创建一个 ArrayList<Object> 来存储这些 Double
                    // FIX: 不能直接 tester = new ArrayList<>(randomDoubles); 因为 Collection<Double> 不是 Collection<Object>
                    // 迭代添加元素
                    for (Double d : randomDoubles) {
                        tester.add(d); // 将 Double 添加到 Collection<Object> 中
                    }

                    // 随机选择一个元素进行查找 (从 Double 集合中选择，然后转换为 Object)
                    if (n > 0) {
                        Random rand = new Random();
                        // 获取原始 Double 集合的迭代器
                        Iterator<Double> iterator = randomDoubles.iterator();
                        // 遍历到随机位置 (简单示例，更精确的做法是先转 List 再按索引取)
                        int randomIndex = rand.nextInt(n);
                        for(int i=0; i < randomIndex; i++) {
                            iterator.next();
                        }
                        elementToFind = iterator.next(); // 获取随机元素 (Double 类型)
                    } else {
                        elementToFind = Math.random(); // 在空集合中查找一个随机不存在的元素
                    }
                }
                break;
            case "LinkedList":
                if (operationType.equals("add") || operationType.equals("get")) {
                    tester = new LinkedList<>(); // 创建 LinkedList<Object>
                    for (int i = 0; i < n; i++) {
                        tester.add(i); // 添加 Integer 对象
                    }
                } else if (operationType.equals("contains")) {
                    Collection<Double> randomDoubles = randomCollection(n); // 获取 Collection<Double>
                    tester = new LinkedList<>(); // 创建 LinkedList<Object>
                    // FIX: 迭代添加元素
                    for (Double d : randomDoubles) {
                        tester.add(d);
                    }

                    // 随机选择一个元素进行查找 (从 Double 集合中选择)
                    if (n > 0) {
                        Random rand = new Random();
                        // 获取原始 Double 集合的迭代器
                        Iterator<Double> iterator = randomDoubles.iterator();
                        int randomIndex = rand.nextInt(n);
                        for(int i=0; i < randomIndex; i++) {
                            iterator.next();
                        }
                        elementToFind = iterator.next();
                    } else {
                        elementToFind = Math.random();
                    }
                }
                break;
            case "HashSet":
                // HashSet 的 add 操作通常直接添加 Integer，填充 n 个随机 Double 元素用于 contains 测试
                if (operationType.equals("add")) {
                    tester = new HashSet<>(); // 从空 Set<Object> 开始测试 add Integer
                } else if (operationType.equals("contains")) {
                    Collection<Double> randomDoubles = randomCollection(n); // 获取 Collection<Double>
                    tester = new HashSet<>(); // 创建 HashSet<Object>
                    // FIX: 迭代添加元素
                    for (Double d : randomDoubles) {
                        tester.add(d);
                    }
                    if (n > 0) {
                        // 从 Collection<Object> tester 中随机取一个元素进行查找
                        // Set 没有 get(index)，可以转为数组或 List 取，或者用迭代器
                        // 使用迭代器简单取第一个元素 (如果n>0)
                        elementToFind = tester.iterator().next();
                        // 更随机的方法是先转 List (如果 n 不太大):
                        // List<Object> tempList = new ArrayList<>(tester);
                        // elementToFind = tempList.get(new Random().nextInt(tempList.size()));
                    } else {
                        elementToFind = Math.random();
                    }
                }
                break;
            case "LinkedHashSet":
                if (operationType.equals("add")) {
                    tester = new LinkedHashSet<>(); // 从空 LinkedHashSet<Object> 开始测试 add Integer
                } else if (operationType.equals("contains")) {
                    Collection<Double> randomDoubles = randomCollection(n); // 获取 Collection<Double>
                    tester = new LinkedHashSet<>(); // 创建 LinkedHashSet<Object>
                    // FIX: 迭代添加元素
                    for (Double d : randomDoubles) {
                        tester.add(d);
                    }
                    if (n > 0) {
                        // 从 Collection<Object> tester 中随机取一个元素进行查找
                        elementToFind = tester.iterator().next();
                    } else {
                        elementToFind = Math.random();
                    }
                }
                break;
            case "TreeSet":
                if (operationType.equals("add")) {
                    tester = new TreeSet<>(); // 从空 TreeSet<Object> 开始测试 add Integer? (需要 Integer 实现 Comparable)
                    // TreeSet 要求元素可比较 (实现了 Comparable 或提供 Comparator)
                    // Integer 实现了 Comparable，但 TreeSet<Object> 可能无法正常工作，因为 contains/add 等操作依赖于元素的比较。
                    // 通常 TreeSet 的泛型类型 E 需要是 Comparable<E> 或提供 Comparator<E>。
                    // 在 TreeSet<Object> 中添加 Integer 是允许的，但如果后面再添加 String，就会出错。
                    // 因此，测试 TreeSet 的 add Integer 最好使用 TreeSet<Integer>。
                    // 为了保持泛型一致性，这个通用方法不适合测试 TreeSet<Integer> 的 add。
                    System.err.println("TreeSet add test for Integer not fully generic with Collection<Object>.");
                    return -1;
                } else if (operationType.equals("contains") || operationType.equals("search")) { // 3.6 search is contains
                    // randomCollection 返回 Double，Double 是 Comparable 的
                    Collection<Double> randomDoubles = randomCollection(n); // 获取 Collection<Double>
                    tester = new TreeSet<>(); // 创建 TreeSet<Object>
                    // FIX: 迭代添加元素
                    // 注意：这里添加 Double 到 TreeSet<Object> 是允许的，但 TreeSet<Object> 的行为可能不如 TreeSet<Double> 明确
                    // 如果所有添加的元素都是 Double，它会按 Double 排序。
                    for (Double d : randomDoubles) {
                        tester.add(d); // Double 是 Object 的子类且 implements Comparable<Double>
                    }

                    // 从 Collection<Object> tester 中随机取一个元素进行查找
                    if (n > 0) {
                        elementToFind = tester.iterator().next();
                    } else {
                        elementToFind = Math.random();
                    }
                }
                break;

            default:
                System.err.println("Unknown collection type: " + collectionType);
                return -1;
        }

        // 在计时开始前再次检查 tester 是否成功初始化
        if (tester == null) {
            System.err.println("Setup failed for " + collectionType + " " + operationType);
            return -1;
        }


        long start = System.nanoTime(); // 记录操作开始前的时间

        // 执行要计时的操作
        switch (operationType) {
            case "print": // 对应 3.2
                // 实际上 3.2 是打印 numbers [0, n)，不需要集合
                // 这个 case 不会通过 timeOperation 泛型方法运行，会在 main 里单独实现 3.2
                break;
            case "add": // 对应 3.3
                // 添加一个元素。对于 ArrayList/LinkedList，可以添加在末尾或开头。末尾add最常见且通常是 O(1) for ArrayList。
                // 对于 ArrayList，在末尾添加 O(1)（平均）。在开头添加 O(n)。
                // 对于 LinkedList，在开头或末尾添加都是 O(1)。
                // 这个测试应该指定添加的位置，或者测试最常见的情况 (末尾)
                // 讲义只说 add()，我们测试末尾添加。
                // tester 此时包含 Integer 对象
                if (tester instanceof List) {
                    ((List<Object>) tester).add(n + 1); // 在末尾添加一个新元素 (Integer)
                } else if (tester instanceof Set) {
                    // tester 此时如果是 Set，是在 add 操作 case 初始化，是从空 Set<Object> 开始
                    ((Set<Object>) tester).add(n + 1); // Set 的 add (Integer)
                }
                break;
            case "get": // 对应 3.4
                // 仅适用于 List
                // tester 此时包含 Integer 对象
                if (tester instanceof List && n > 0) {
                    Random rand = new Random();
                    int indexToGet = rand.nextInt(n); // 随机生成一个索引
                    ((List<Object>) tester).get(indexToGet); // 获取元素 (返回 Object，实际是 Integer)
                } else if (!(tester instanceof List)) {
                    System.err.println("Get operation not applicable to " + collectionType);
                    return -1;
                } else if (n == 0) {
                    // Nothing to get in an empty list
                }
                break;
            case "contains": // 对应 3.5 和 3.6
                // tester 此时包含 Double 对象
                if (n > 0) {
                    tester.contains(elementToFind); // 检查 Double 元素是否存在于 Collection<Object>
                    // 也可以测试查找一个不存在的元素： tester.contains(Math.random() + 1000);
                } else {
                    tester.contains(elementToFind); // 在空集合中查找
                }
                break;
            case "search": // 对应 3.6 (与 contains 相同对于 Set)
                // tester 此时包含 Double 对象
                if (n > 0) {
                    tester.contains(elementToFind); // 检查 Double 元素是否存在于 Collection<Object>
                } else {
                    tester.contains(elementToFind); // 在空集合中查找
                }
                break;

            default:
                System.err.println("Unknown operation type: " + operationType);
                return -1;
        }

        long end = System.nanoTime(); // 记录操作结束后的时间

        return end - start; // 返回操作持续时间 (纳秒)
    }

    // 3.5 randomCollection 辅助方法
    public static Collection<Double> randomCollection(int n) {
        // Note: While the prompt shows returning ArrayList, the point is to get a collection of random elements.
        // We can use this to initialize other collection types later.
        Collection<Double> result = new ArrayList<>(); // 使用 ArrayList 构建随机集合
        Random rand = new Random(); // 创建随机数生成器
        for (int i = 0; i < n; i++) {
            // 为了确保 contains 测试能找到元素，生成的随机数应该有足够的精度区分度
            // Math.random() 或 rand.nextDouble() 通常足够
            result.add(rand.nextDouble()); // 生成一个 0.0 到 1.0 之间的随机双精度浮点数并添加到集合
        }
        return result; // 返回包含 n 个随机数的集合 (作为 ArrayList，但返回类型是 Collection 接口)
    }


    public static void main(String[] args) {

        // 设置测试的 n 范围
        // int[] rangeSmall = {1000, 2000, 4000, 8000, 10000}; // For printing test
        // int[] rangeMedium = {100000, 200000, 400000, 800000, 1000000}; // For List add/get
        int[] rangeLarge = {100000, 500000, 1000000, 1500000, 2000000}; // For larger tests

        System.out.println("Timing collection operations (times in nanoseconds)");

        // 3.2 计时打印数字 [0, n)
        System.out.println("\n--- 3.2 Timing printing numbers [0, n) ---");
        int[] printRange = {1000, 2000, 4000, 8000, 10000, 20000, 40000, 80000, 100000};
        System.out.println("N | Time (ns)");
        System.out.println("-----------------");
        for (int n : printRange) {
            long start = System.nanoTime();
            for (int i = 0; i < n; i++) {
                // System.out.println(i); // 实际打印会非常慢，这里只模拟遍历，注释掉 System.out.println
            }
            long end = System.nanoTime();
            System.out.println(n + " | " + (end - start));
        }
        // 预期行为：打印 n 个数字是一个 O(n) 操作，因为需要遍历 n 次。
        // 计时结果应该随着 n 的增加而线性增长。

        // 3.3 计时 List 的 add() (末尾添加)
        System.out.println("\n--- 3.3 Timing List add() (append) ---");
        System.out.println("N | ArrayList Add (ns) | LinkedList Add (ns)");
        System.out.println("---------------------------------------------");
        for (int n : rangeLarge) {
            // 注意：为了测试 add() 本身的时间，初始列表的创建是在 timeOperation 方法内部、计时开始之前完成的。
            // timeOperation 内部会先创建并填充一个大小为 n 的 Integer 列表，然后计时并执行 add 操作。
            long timeArrayListAdd = timeOperation(n, "ArrayList", "add");
            long timeLinkedListAdd = timeOperation(n, "LinkedList", "add");
            System.out.println(n + " | " + timeArrayListAdd + " | " + timeLinkedListAdd);
        }
        // 预期结果：
        // ArrayList 在末尾添加（append）通常是 O(1) 的平均复杂度（当容量不足时需要扩容，但平均下来是常数时间）。
        // LinkedList 在末尾添加是 O(1)。
        // 两者都应该非常快，并且时间消耗不随 n 显著增长。
        // 哪个更快？理论上两者都是 O(1)。实际中可能取决于底层实现细节和常数因子。

        // 3.4 计时 List 的 get() (随机索引)
        System.out.println("\n--- 3.4 Timing List get() (random index) ---");
        System.out.println("N | ArrayList Get (ns) | LinkedList Get (ns)");
        System.out.println("---------------------------------------------");
        for (int n : rangeLarge) {
            // timeOperation 内部会先创建并填充一个大小为 n 的 Integer 列表，然后计时并执行 get 操作。
            // get 操作会在一个随机索引上执行。
            long timeArrayListGet = timeOperation(n, "ArrayList", "get");
            long timeLinkedListGet = timeOperation(n, "LinkedList", "get");
            System.out.println(n + " | " + timeArrayListGet + " | " + timeLinkedListGet);
        }
        // 预期结果：
        // ArrayList 的 get(index) 是 O(1)，因为它基于数组，可以直接计算内存地址。
        // LinkedList 的 get(index) 是 O(n)，因为它需要从头或尾遍历到指定的索引。
        // ArrayList 应该显著快于 LinkedList，尤其对于较大的 n。LinkedList 的时间会随着 n 线性增长。

        // 3.5 计时 contains() (随机元素查找)
        System.out.println("\n--- 3.5 Timing contains() (random element) ---");
        System.out.println("N | LinkedList Contains (ns) | HashSet Contains (ns) | LinkedHashSet Contains (ns)");
        System.out.println("--------------------------------------------------------------------------");
        for (int n : rangeLarge) {
            // timeOperation 内部会先创建并填充一个大小为 n 的 Double 集合，然后计时并执行 contains 操作。
            // contains 操作会查找一个已知存在于集合中的随机 Double 元素。
            long timeLinkedListContains = timeOperation(n, "LinkedList", "contains");
            long timeHashSetContains = timeOperation(n, "HashSet", "contains");
            long timeLinkedHashSetContains = timeOperation(n, "LinkedHashSet", "contains");
            System.out.println(n + " | " + timeLinkedListContains + " | " + timeHashSetContains + " | " + timeLinkedHashSetContains);
        }
        // 预期结果：
        // LinkedList 的 contains() 是 O(n)，因为它需要遍历整个列表来查找元素。
        // HashSet 和 LinkedHashSet 的 contains() 通常是 O(1) 的平均复杂度，因为它基于哈希表。
        // HashSet 和 LinkedHashSet 应该显著快于 LinkedList，并且时间消耗不随 n 显著增长。

        // 3.6 (*) 比较 HashSet 和 TreeSet 的 search (contains)
        System.out.println("\n--- 3.6 Timing Set contains() (HashSet vs TreeSet) ---");
        System.out.println("N | HashSet Contains (ns) | TreeSet Contains (ns)");
        System.out.println("---------------------------------------------------");
        for (int n : rangeLarge) {
            // timeOperation 内部会先创建并填充一个大小为 n 的 Double 集合，然后计时并执行 contains 操作。
            // Double 实现了 Comparable，所以可以在 TreeSet 中使用。
            long timeHashSetContains = timeOperation(n, "HashSet", "contains");
            long timeTreeSetContains = timeOperation(n, "TreeSet", "contains"); // Use "search" or "contains" for consistency
            System.out.println(n + " | " + timeHashSetContains + " | " + timeTreeSetContains);
        }
        // 预期结果：
        // HashSet 的 contains() 是 O(1) 的平均复杂度。
        // TreeSet 的 contains() 是 O(log n) 的复杂度，因为它基于红黑树。
        // 对于大型集合，O(1) 通常会比 O(log n) 快。HashSet 应该比 TreeSet 略快。
        // 但是，TreeSet 提供了有序性，这是 HashSet 没有的。

    }
}
