class Student {
    String name;
    int id;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Rahim";
        s.id = 101;
        s.display();
    }
}
