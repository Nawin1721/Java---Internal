class Student {
    int id;
    String name;
    int age;

    Student() {
        id = 0;
        name = "Not Assinged";
        age = 0;
    }

    Student(int i, String n) {
        id = i;
        name = n;
        age = 0;
    }

    Student(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name : " + name + "\t" +  "ID : " + id + "\t" + "Age : " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(101, "NAWIN");
        Student s3 = new Student(102, "LAKSHMAN", 19);
        s1.display();
        s2.display();
        s3.display();
    }
}
