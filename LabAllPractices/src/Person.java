import java.util.Objects;

public class Person {
    private String id;
    private String name;
    private Gender gender;

    public enum Gender {
        FEMALE, MALE, NON_BINARY, PREFER_NOT_TO_SAY
    }
    public Person(String id, String name, Gender gender) {
        // 数据验证
        if (!isValidName(name)) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }

        this.id = id;
        this.name = name;
        this.gender = gender;
    }

    private boolean isValidName(String name) {
        return name != null && !name.isEmpty();
    }

    //Getter
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public static int getNumberOfPeople() { // static getter 方法
        return numberOfPeople;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // 1. 自反性检查: 对象是否与自身比较 (优化性能)
        if (o == null || getClass() != o.getClass()) return false; // 2. 类型检查: 对象是否为 null 或类型是否相同

        Person person = (Person) o; // 类型转换

        // 3. 属性比较: 比较关键属性 (这里以 id 为例)
        return Objects.equals(id, person.id); // 使用 Objects.equals() 进行 null 安全的比较
    }

    @Override
    public int hashCode() {
        return Objects.hash(id); // 使用 Objects.hash() 生成哈希码 (可以包含多个属性)
    }

}
