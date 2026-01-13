import java.util.Scanner;

class Student {
    String name;
    double marks;
    
    Student(String n, double m) {
        name = n;
        marks = m;
    }
    
    void show() {
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

class GradeCalculator {
    String getGrade(double marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "D";
    }
}

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        
        Student s = new Student(name, marks);
        GradeCalculator gc = new GradeCalculator();
        
        s.show();
        System.out.println("Grade: " + gc.getGrade(marks));
        sc.close();
    }
}
