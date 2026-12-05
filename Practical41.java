class Practical41 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Thread is running");
        });

        t1.setName("MyThread");
        t1.setPriority(8);

        System.out.println("Thread Name: " + t1.getName());
        System.out.println("Thread Priority: " + t1.getPriority());

        t1.start();
    }
}
