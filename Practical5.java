import java.util.Scanner;

class Practical5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter integer value: ");
        int a = sc.nextInt();

        System.out.print("Enter decimal value: ");
        double b = sc.nextDouble();

        System.out.print("Enter character: ");
        char c = sc.next().charAt(0);

        System.out.print("Enter string: ");
        String name = sc.next();

        System.out.println("Integer: " + a);
        System.out.println("Double: " + b);
        System.out.println("Character: " + c);
        System.out.println("String: " + name);

        sc.close();
    }
}
