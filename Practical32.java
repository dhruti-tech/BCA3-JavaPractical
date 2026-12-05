class Practical32 {
    static class Inner {
        void display() {
            System.out.println("This is Static Inner Class");
        }
    }
    public static void main(String[] args) {
    Practical32.Inner obj = new Practical32.Inner();
    obj.display(); 
    }
}
