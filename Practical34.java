class Practical34 { 
    interface Message {
        void display();
    }
}
class Demo implements Practical34.Message {
    public void display() {
        System.out.println("This is Nested Interface");
    }
}
class Test {
    public static void main(String[] args) {
        Demo obj = new Demo(); 
        obj.display();
    }
}