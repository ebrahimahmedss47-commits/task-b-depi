import java.util.ArrayList;
import java.util.List;

// ==================== ABSTRACT CLASS ====================
abstract class Course {
    private String name;

    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Abstract method to return course type ("Theory" or "Lab")
    public abstract String getType();

    @Override
    public String toString() {
        return "Course: " + name + " [" + getType() + "]";
    }
}

// ==================== INHERITANCE: CONCRETE CLASSES ====================
class TheoryCourse extends Course {
    public TheoryCourse(String name) {
        super(name); // Constructor Chaining
    }

    @Override
    public String getType() {
        return "Theory";
    }
}

class LabCourse extends Course {
    public LabCourse(String name) {
        super(name); // Constructor Chaining
    }

    @Override
    public String getType() {
        return "Lab";
    }
}

// ==================== STUDENT CLASS ====================
class Student {
    private String name;
    private List<Course> enrolledCourses;

    public Student(String name) {
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
    }

    public void displayCourses() {
        System.out.println("Courses enrolled by " + name + ":");
        if (enrolledCourses.isEmpty()) {
            System.out.println("  No courses enrolled.");
        } else {
            for (Course course : enrolledCourses) {
                System.out.println("  - " + course); // Demonstrating Polymorphism via toString()
            }
        }
    }
}

// ==================== DEPARTMENT CLASS ====================
class Department {
    private String name;
    private List<Course> courses;
    private List<Student> students;

    public Department(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void displayDepartmentInfo() {
        System.out.println("=== Department: " + name + " ===");
        System.out.println("Available Courses:");
        for (Course course : courses) {
            System.out.println("  - " + course);
        }
        System.out.println("\nRegistered Students:");
        for (Student student : students) {
            System.out.println("  - " + student.getName());
        }
        System.out.println("=====================================\n");
    }
}

// ==================== MAIN CLASS ====================
public class Main {
    public static void main(String[] args) {
        // 1. Create a Department
        Department csDepartment = new Department("Computer Science");

        // 2. Create Theory and Lab courses (Polymorphism)
        Course javaTheory = new TheoryCourse("Java Programming Fundamentals");
        Course oopTheory = new TheoryCourse("Object-Oriented Programming");
        Course databaseLab = new LabCourse("Database Management System Lab");
        Course softwareTestingLab = new LabCourse("Software Testing & QA Lab");

        // Add courses to department
        csDepartment.addCourse(javaTheory);
        csDepartment.addCourse(oopTheory);
        csDepartment.addCourse(databaseLab);
        csDepartment.addCourse(softwareTestingLab);

        // 3. Create two students
        Student student1 = new Student("Ahmed Zohdy");
        Student student2 = new Student("Omar Ali");

        // Add students to department
        csDepartment.addStudent(student1);
        csDepartment.addStudent(student2);

        // Enroll students in different courses
        student1.enroll(javaTheory);
        student1.enroll(softwareTestingLab);

        student2.enroll(oopTheory);
        student2.enroll(databaseLab);
        student2.enroll(softwareTestingLab);

        // 4. Display all courses in department and courses of each student
        csDepartment.displayDepartmentInfo();

        System.out.println("=== Student Enrolled Courses ===");
        student1.displayCourses();
        System.out.println();
        student2.displayCourses();
    }
}