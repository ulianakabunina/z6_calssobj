import java.util.Scanner;

class User {
    private String name;
    private Integer age;

    public User() {
        this.name = name;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + ", возраст " + age + " лет";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        User user1 = new User();
        User user2 = new User();

        System.out.print("Введите имя первого пользователя: ");
        user1.setName(in.nextLine());

        System.out.print("Введите возраст первого пользователя: ");
        user1.setAge(in.nextInt());
        in.nextLine();

        System.out.print("Введите имя второго пользователя: ");
        user2.setName(in.nextLine());

        System.out.print("Введите возраст второго пользователя: ");
        user2.setAge(in.nextInt());

        System.out.println(user1);
        System.out.println(user2);
    }
}
