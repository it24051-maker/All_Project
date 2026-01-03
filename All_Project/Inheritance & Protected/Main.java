class Animal {
    protected String type = "Animal";
}

class Dog extends Animal {
    void showType() {
        System.out.println("Type: " + type);
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.showType();
    }
}
