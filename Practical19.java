class Parent {
    void display() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    void display() {
        System.out.println("Child class method");
    }
}

class Practical19 {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
