class Person {
    String name;
    int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

class Student extends Person {
    String course;

    Student(String name, int id, String course) {
        super(name, id);
        this.course = course;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Course: " + course);
    }
}

class Teacher extends Person {
    String subject;

    Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Subject: " + subject);
    }
}

class Main {
    public static void main(String[] args) {
        Person p1 = new Student("Abel", 101, "Computer Science");
        Person p2 = new Student("Hana", 102, "Software Engineering");
        Person p3 = new Teacher("Dawit", 201, "Mathematics");
        Person p4 = new Teacher("Selam", 202, "Physics");

        p1.display();
        System.out.println();
        p2.display();
        System.out.println();
        p3.display();
        System.out.println();
        p4.display();
    }
}