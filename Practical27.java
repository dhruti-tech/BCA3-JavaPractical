import java.io.IOException;

class Practical27 {
    static void display() throws IOException {
        throw new IOException("File error occurred");
    }

    public static void main(String[] args) {
        try {
            display();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
