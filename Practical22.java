class Practical22 {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0;
            int c = a / b;
            System.out.println("Result: " + c);
        } catch (Exception e) {
            System.out.println("Exception handled");
        }

        System.out.println("Program continues");
    }
}
