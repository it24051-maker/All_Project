class Person {
    public String name;
    private int age;

    void setAge(int age) {
        this.age = age;
    }

    int getAge() {
        return age;
    }
}

public class Main {
    public static void main(String[] args) {
        Person p = new Person();
        p.name = "Karim";
        p.setAge(22);

        System.out.println("Name: " + p.name);
        System.out.println("Age: " + p.getAge());
    }
}
