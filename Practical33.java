class Practical33 {
    void display() {
        class Local {
            void show() {
                System.out.println("This is Local Inner Class");
            }
        }

        Local obj = new Local();
        obj.show();
    }

    public static void main(String[] args) {
        Practical33 obj = new Practical33();
        obj.display();
    }
}
