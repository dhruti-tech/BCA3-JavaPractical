class Student {
    private int rollno;
    private String name;

    public void setData(int r, String n) {
        rollno = r;
        name = n;
    }

    public void display() {
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
    }
}

class Practical21 {
    public static void main(String[] args) {
        Student s = new Student();
        s.setData(101, "Ram");
        s.display();
    }
}
