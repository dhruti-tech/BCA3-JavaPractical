class Practical30 {
    public static void main(String[] args) {
        try {
            try {
                throw new ArithmeticException("Original Exception");
            } catch (ArithmeticException e) {
                throw new RuntimeException("New Exception", e);
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
