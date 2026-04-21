public class Person {
    private int id;
    private String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("ID: " + id + " Name: " + name);
    }
}

class Student extends Person {
    Student(int id, String name) {
        super(id, name);
    }

    @Override
    public void display() {
        System.out.println("Student -> ID: " + getId() + " Name: " + getName());
    }
}

class Course {
    private int id;
    private String name;

    Course(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Course -> ID: " + id + " Name: " + name;
    }
}

class Enrollment {
    private Student student;
    private Course course;

    Enrollment(Student s, Course c) {
        this.student = s;
        this.course = c;
    }

    public void display() {
        System.out.println(student.getName() + " enrolled in " + course.getName());
    }
}

class OCMS {
    Student[] students = new Student[5];
    Course[] courses = new Course[5];
    Enrollment[] enrollments = new Enrollment[10];

    int studentCount = 0;
    int courseCount = 0;
    int enrollCount = 0;

    // Overloading
    void addStudent(int id, String name) {
        students[studentCount++] = new Student(id, name);
    }

    void addStudent(Student s) {
        students[studentCount++] = s;
    }

    void addCourse(int id, String name) {
        courses[courseCount++] = new Course(id, name);
    }

    void addCourse(Course c) {
        courses[courseCount++] = c;
    }

    void viewStudents() {
        for (int i = 0; i < studentCount; i++) {
            students[i].display();
        }
    }

    void viewCourses() {
        for (int i = 0; i < courseCount; i++) {
            System.out.println(courses[i]);
        }
    }

    void enroll(int studentId, int courseId) {
        Student s = null;
        Course c = null;

        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == studentId) {
                s = students[i];
            }
        }

        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getId() == courseId) {
                c = courses[i];
            }
        }

        if (s != null && c != null) {
            enrollments[enrollCount++] = new Enrollment(s, c);
            System.out.println("Enrollment successful.");
        } else {
            System.out.println("Invalid IDs.");
        }
    }

    void viewEnrollments() {
        for (int i = 0; i < enrollCount; i++) {
            enrollments[i].display();
        }
    }


    public static void main(String[] args) {

        OCMS system = new OCMS();

        system.addStudent(1, "Ali");
        system.addStudent(2, "Haris");

        system.addCourse(101, "Java");
        system.addCourse(102, "Data Structures");

        system.enroll(1, 101);
        system.enroll(2, 102);

        System.out.println("\nStudents:");
        system.viewStudents();

        System.out.println("\nCourses:");
        system.viewCourses();

        System.out.println("\nEnrollments:");
        system.viewEnrollments();
    }
}