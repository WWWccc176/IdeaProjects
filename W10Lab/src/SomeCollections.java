import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Queue;
import java.util.ArrayDeque; // ArrayDeque 是 Queue 的常用实现
import java.util.Arrays;
import java.util.TreeSet; // 用于后续Set的比较

public class SomeCollections {
    public static void main(String[] args) {
        // 1.1 熟悉基本集合操作
        System.out.println("--- 1.1 熟悉基本集合操作 ---");
        // 创建一个ArrayList
        List<String> arrayList = new ArrayList<>(); // 创建一个字符串类型的ArrayList
        arrayList.add("Apple"); // 添加元素
        arrayList.add("Banana");
        arrayList.add("Cherry");
        System.out.println("ArrayList: " + arrayList); // 打印ArrayList
        arrayList.remove("Banana"); // 删除元素
        System.out.println("ArrayList after removing Banana: " + arrayList);

        // 创建一个LinkedList
        List<String> linkedList = new LinkedList<>(); // 创建一个字符串类型的LinkedList
        linkedList.add("Dog"); // 添加元素
        linkedList.add("Cat");
        linkedList.add("Elephant");
        System.out.println("LinkedList: " + linkedList); // 打印LinkedList
        linkedList.remove(0); // 按索引删除元素
        System.out.println("LinkedList after removing index 0: " + linkedList);

        // 创建一个HashSet
        Set<Integer> hashSet = new HashSet<>(); // 创建一个整数类型的HashSet
        hashSet.add(10); // 添加元素
        hashSet.add(20);
        hashSet.add(10); // 尝试添加重复元素，HashSet不允许重复
        System.out.println("HashSet: " + hashSet); // 打印HashSet (注意顺序可能不是添加顺序，且重复的10只会出现一次)
        hashSet.remove(20); // 删除元素
        System.out.println("HashSet after removing 20: " + hashSet);

        // 创建一个Queue (使用ArrayDeque实现)
        Queue<String> queue = new ArrayDeque<>(); // 创建一个字符串类型的Queue，使用ArrayDeque实现
        queue.offer("First"); // 入队 (添加元素到队列尾部)
        queue.offer("Second");
        queue.offer("Third");
        System.out.println("Queue: " + queue); // 打印Queue
        String head = queue.poll(); // 出队 (移除并返回队列头部元素)
        System.out.println("Polled from Queue: " + head);
        System.out.println("Queue after poll: " + queue);
        System.out.println("Queue head (peek): " + queue.peek()); // 查看队列头部元素但不移除

        // 1.2 创建HashSet包含平方数
        System.out.println("\n--- 1.2 HashSet包含平方数 ---");
        Set<Integer> squares = new HashSet<>(); // 创建一个整数类型的HashSet
        for (int i = 0; i < 10; i++) { // 循环从0到9
            boolean added = squares.add(i * i); // 计算平方并添加到HashSet
            System.out.println("Adding " + (i * i) + ", result: " + added); // 打印add方法返回的结果
        }
        System.out.println("HashSet of squares: " + squares); // 打印结果
        boolean addedDuplicate = squares.add(25); // 尝试添加已存在的元素 5*5 = 25
        System.out.println("Attempting to add 25 again, result: " + addedDuplicate); // 打印添加重复元素的结果
        System.out.println("HashSet after attempting to add 25 again: " + squares); // 再次打印，确认集合内容未变

        // 现象：当你尝试添加一个已经存在于HashSet中的元素时，add() 方法会返回 false，并且集合的内容不会改变。
        // 这是因为Set接口（HashSet是其实现）的定义就是不允许重复元素。

        // 1.3 理解mutable values in HashSet (理论，无代码示例)
        System.out.println("\n--- 1.3 Mutable values in HashSet ---");
        // 讨论点：当将可变对象（如自定义的类实例，且没有正确实现 equals() 和 hashCode() 方法，或者实现后对象状态发生变化导致 equals/hashCode 改变）放入 HashSet 时，
        // 如果对象的状态在放入 Set 之后发生了改变，那么后续的查找、删除操作可能无法找到该对象。
        // 危险性：你可能无法正确地判断一个对象是否在 Set 中，或者无法将其从 Set 中移除，导致 Set 的行为不符合预期。
        // 例如，如果你有一个 Person 对象，它有两个字段 name 和 age，并且 hashCode 和 equals 方法依赖于这两个字段。
        // 如果你将这个 Person 对象添加到 HashSet 中，然后改变了这个 Person 对象的 age 字段，那么当你尝试用一个新的 Person 对象（name相同，age不同）来查找或删除原来的对象时，或者尝试直接删除改变age后的对象时，可能会失败，因为它的哈希码或 equals 比较结果已经改变了。

        // 1.4 Set接口作为声明类型 (Upcasting)
        System.out.println("\n--- 1.4 Set接口作为声明类型 ---");
        Set<Integer> squaresUpcasted = new HashSet<>(); // 声明为Set，实际创建HashSet
        // 优点：
        // 1. 灵活性：你可以轻松地在不改变使用代码的情况下，切换底层具体的实现类（例如从 HashSet 切换到 LinkedHashSet 或 TreeSet），
        //    只要新的实现类实现了 Set 接口即可。
        // 2. 面向接口编程：这是一种良好的编程习惯，使得代码更通用、更易于维护和测试。它隐藏了具体的实现细节，只暴露接口定义的功能。
        // 3. 减少依赖：使用接口作为类型可以减少你的代码对具体实现类的直接依赖。

        // 1.5 尝试不同的Set实现并打印
        System.out.println("\n--- 1.5 尝试不同的Set实现 ---");
        List<Integer> numbersForSet = Arrays.asList(5, 2, 8, 1, 5, 9, 2, 4); // 包含重复和无序数字的List

        // 使用 HashSet 初始化
        Set<Integer> hashSetExample = new HashSet<>(numbersForSet); // 使用List初始化HashSet
        System.out.println("HashSet from List: " + hashSetExample); // 打印 HashSet (无序，无重复)

        // 使用 LinkedHashSet 初始化
        Set<Integer> linkedHashSetExample = new LinkedHashSet<>(numbersForSet); // 使用List初始化LinkedHashSet
        System.out.println("LinkedHashSet from List: " + linkedHashSetExample); // 打印 LinkedHashSet (保留添加顺序，无重复)

        // 使用 TreeSet 初始化
        Set<Integer> treeSetExample = new TreeSet<>(numbersForSet); // 使用List初始化TreeSet
        System.out.println("TreeSet from List: " + treeSetExample); // 打印 TreeSet (自然排序，无重复)

        // 区别：
        // HashSet: 不保证元素的顺序。
        // LinkedHashSet: 保持元素的插入顺序。
        // TreeSet: 根据元素的自然顺序或提供的Comparator进行排序。

        // 1.6 List.of(...) 和 ArrayList 构造函数
        System.out.println("\n--- 1.6 List.of(...) 和 ArrayList 构造函数 ---");
        // (a) List.of(...) 方法的文档：
        // 返回类型：返回一个不可修改的 List。
        // 作用：创建并返回一个包含指定元素的、大小固定的、不可修改的 List。试图修改这个 List（如 add, remove, clear）会抛出 UnsupportedOperationException。
        // 它通常是创建小型固定列表的方便方法。

        List<String> immutableList = List.of("Red", "Green", "Blue"); // 使用 List.of 创建不可修改的List
        System.out.println("Immutable List created with List.of(): " + immutableList);
        // Try adding (will fail):
        // try {
        //     immutableList.add("Yellow");
        // } catch (UnsupportedOperationException e) {
        //     System.out.println("Attempted to modify immutable list: " + e);
        // }

        // (b) ArrayList<> (List.of(...)); 调用哪个构造函数？
        // 查看 ArrayList 文档，它有一个构造函数：ArrayList(Collection<? extends E> c)
        // 这个构造函数使用参数 Collection 中的元素来填充新创建的 ArrayList，元素的顺序是 Collection 的迭代器返回的顺序。
        // `List.of(...)` 方法返回一个 `List`，而 `List` 是 `Collection` 的子接口。
        // 所以 `new ArrayList<>(List.of(...))` 调用的是 `ArrayList(Collection<? extends E> c)` 这个构造函数。

        ArrayList<String> mutableListFromImmutable = new ArrayList<>(List.of("One", "Two", "Three")); // 使用 List.of 返回的 Collection 来初始化 ArrayList
        System.out.println("ArrayList initialized from List.of(): " + mutableListFromImmutable);

        // 1.7 使用 Collection 初始化 Set (或反之)
        System.out.println("\n--- 1.7 使用 Collection 初始化 Set ---");
        List<String> fruitList = new ArrayList<>(List.of("Apple", "Banana", "Orange", "Apple")); // 创建一个List
        System.out.println("Original List: " + fruitList);

        Set<String> fruitSet = new HashSet<>(fruitList); // 使用List初始化HashSet
        System.out.println("HashSet initialized from List: " + fruitSet); // HashSet将去除重复元素

        // 优点：这是一种方便的方式来转换集合类型，例如从一个可能包含重复的 List 快速得到一个包含所有唯一元素的 Set。
        // 或者从一个 Set 得到一个 List (元素的顺序取决于 Set 的实现)。

        // 1.8 List 包含重复值 -> HashSet 会发生什么？
        System.out.println("\n--- 1.8 List with duplicates -> HashSet ---");
        List<Integer> numbersWithDuplicates = List.of(1, 2, 2, 3, 1, 4, 5, 4); // 使用List.of创建包含重复的List
        System.out.println("List with duplicates: " + numbersWithDuplicates);

        Set<Integer> uniqueNumbersSet = new HashSet<>(numbersWithDuplicates); // 使用这个List初始化HashSet
        System.out.println("HashSet from list with duplicates: " + uniqueNumbersSet);

        // 现象：如上例所示，HashSet 构造函数在初始化时会遍历输入的 Collection，并将每个元素添加到 Set 中。
        // 由于 Set 不允许重复，重复的元素会被自动忽略。最终得到的 Set 只包含 List 中的唯一元素。

        // 1.9 Set.of() 方法
        System.out.println("\n--- 1.9 Set.of() 方法 ---");
        // Set.of() 类似于 List.of()，用于创建不可修改的 Set。
        Set<String> immutableSet = Set.of("A", "B", "C"); // 创建一个不可修改的 Set
        System.out.println("Immutable Set created with Set.of(): " + immutableSet);
        // Try adding (will fail):
        // try {
        //     immutableSet.add("D");
        // } catch (UnsupportedOperationException e) {
        //     System.out.println("Attempted to modify immutable set: " + e);
        // }

        // 注意：Set.of() 创建的 Set 也不保证元素的顺序。

    }
}


