interface Printable {
    void print();
}

class Message implements Printable {
    public void print() {
        System.out.println("Hello Java");
    }
}

class Practical17 {
    public static void main(String[] args) {
        Message m = new Message();
        m.print();
    }
}
