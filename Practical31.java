class Practical31 {
    class Inner {
        void display() {
            System.out.println("This is Inner Class");
        }
    }

    public static void main(String[] args) {
        Practical31 obj = new Practical31();
        Practical31.Inner in = obj.new Inner();

        in.display();
    }
}
