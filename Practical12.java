interface A {
    void display();
}

interface B extends A {
    void show();
}

class Demo implements B {
    public void display() {
        System.out.println("Display method");
    }

    public void show() {
        System.out.println("Show method");
    }
}

class Practical12 {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.display();
        d.show();
    }
}
