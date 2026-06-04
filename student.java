class Student {
    String name;
    int rollNo;
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }
    void display() {
        System.out.println("Name: `" + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println();
    }
     public static void main(String[] args) {
        Student s1 = new Student("Ram", 101);
        Student s2 = new Student("Tom", 102);
        s1.display();
        s2.display();
    }
}