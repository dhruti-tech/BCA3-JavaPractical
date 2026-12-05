class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

class Practical39 {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
    }
}
