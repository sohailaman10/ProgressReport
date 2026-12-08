package DAY_6;

import java.util.Scanner;

class Student {
    int registrationId;
    String name;
    double attendancePercentage;
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create two student objects
        Student s1 = new Student();
        Student s2 = new Student();

        // Read first student details
        s1.registrationId = sc.nextInt();
        s1.name = sc.next();
        s1.attendancePercentage = sc.nextDouble();

        // Read second student details
        s2.registrationId = sc.nextInt();
        s2.name = sc.next();
        s2.attendancePercentage = sc.nextDouble();

        // Read registration ID to select
        int searchId = sc.nextInt();

        // Read new attendance percentage
        double newAttendance = sc.nextDouble();

        // Select existing student object
        Student selectedStudent = null;

        if (s1.registrationId == searchId) {
            selectedStudent = s1;
        } else if (s2.registrationId == searchId) {
            selectedStudent = s2;
        }

        // Update attendance
        if (selectedStudent != null) {
            selectedStudent.attendancePercentage = newAttendance;
            System.out.println("Selected Student: " + selectedStudent.name);
        } else {
            System.out.println("Student not found.");
        }

        // Display both student records
        System.out.println(s1.registrationId + " - " + s1.name + " - " + s1.attendancePercentage + "%");

        System.out.println(s2.registrationId + " - " + s2.name + " - " + s2.attendancePercentage + "%");

        sc.close();
    }
}
