class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}

class Practical28 {
    public static void main(String[] args) {
        int age = 15;

        try {
            if (age < 18) {
                throw new MyException("Age is not valid");
            }
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}
