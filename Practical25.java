class Practical25 {
    public static void main(String[] args) {
        try {
            int num = Integer.parseInt(args[0]);
            int result = 10 / num;

            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);

        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        }
    }
}
