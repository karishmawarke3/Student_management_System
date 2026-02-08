package Student_Managment_System;

import java.util.Scanner;
import java.util.ArrayList;
//import java.io.BufferedWriter;
//import java.io.FileWriter;
//import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Student_Mangament {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> Students = new ArrayList<Student>();

    public static void main(String[] arg) {
        System.out.println("Welcome to Student Management System");

        Students.add(new Student(101, "Karishma", 19, 89.5, "Computer Science"));
        Students.add(new Student(102, "veena", 20, 92.0, "computer Science"));
        Students.add(new Student(103, "Palavi", 19, 87.5, "computer Science"));

        boolean isAdmin = true;
        while (isAdmin) {

            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("Enter Your Choice =>");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Add Student");
                    AddStudent();
                    break;

                case 2:
                    System.out.println("Veiw All Student Info");
                    ViewAllStudent();
                    break;

                case 3:
                    System.out.println("Search Student");
                    SearchStudent();
                    break;

                case 4:
                    System.out.println("Update Student Info");
                    UpdateStudent();
                    break;

                case 5:
                    System.out.println("Delete Student Info");
                    DeleteStudent();
                    break;

                case 6:
                    System.out.println("Exit");
                    isAdmin = false;
                    break;


                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    static void AddStudent() {

        System.out.println("Enter the student Roll Number");
        int RollNumber = sc.nextInt();

        System.out.println("Enter the student name");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.println("Enter the student age");
        int age = sc.nextInt();

        System.out.println("Enter the student marks");
        double marks = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter the student department");
        String department = sc.nextLine();

        String  query = "INSERT INTO students VALUES (" + RollNumber + ", '" + name + "', " + age + ", " + marks + ", '" + department + "')";
        DataBase_Student.executeQuery(query);

        /*Student student = new Student(RollNumber, name, age, marks, department);
        Students.add(student);
        student.displayInfo();*/

    }

    static void ViewAllStudent() {

        for (Student student : Students) {
            student.displayInfo();
        }

    }

    static void SearchStudent() {

        System.out.println("Enter the student Roll Number you want to search");
        int RollNumber = sc.nextInt();

        for (Student student : Students) {
            if (student.getRollNumber() == RollNumber) {
                student.displayInfo();
                return;
            }
        }
        System.out.println("Student with Roll Number " + RollNumber + " not found.");

    }

    static void UpdateStudent() {

        System.out.print("Enter Roll Number to update: ");
        int RollNumber = sc.nextInt();

        for (Student student : Students) {
            if (student.getRollNumber() == RollNumber) {
                sc.nextLine(); // Consume newline

                System.out.print("New Name (press Enter to skip): ");
                String name = sc.nextLine();
                if (!name.isEmpty())
                    student.setname(name);

                System.out.print("New Department (press Enter to skip): ");
                String department = sc.nextLine();
                if (!department.isEmpty())
                    student.setdepartment(department);

                System.out.print("New Age (0 to skip): ");
                int age = sc.nextInt();
                if (age > 0)
                    student.setage(age);

                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student with Roll Number " + RollNumber + " not found.");

    }

    static void DeleteStudent() {

        System.out.println("Enter the RollNumber you want to delete");
        int RollNumber = sc.nextInt();

        for (Student student : Students) {
            if (student.getRollNumber() == RollNumber) {
                Students.remove(student);
                System.out.println("Student with Roll Number " + RollNumber + " deleted successfully.");
                return;
            } else {
                System.out.println("Student with Roll Number " + RollNumber + " not found.");
            }
        }

    }

    /*static void saveToFile() {

       try {
    

          BufferedWriter bw = new BufferedWriter(
             new FileWriter("students.txt"));


         for (Student student : Students) {
               bw.write(student.getRollNumber() + "," + student.getname() + "," +
                     student.getdepartment() + "," + student.getMarks());
               bw.newLine();
        }

        bw.close();

     } 
    
       catch (IOException ex) {
          System.out.println("Error: " + ex.getMessage());
      }

    }*/

  // by using file handling 
 /*static void loadFromFile() {

    try {
        File file = new File("students.txt");
        if (!file.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            Students.add(new Student(
                Integer.parseInt(parts[0]), parts[1],
                Integer.parseInt(parts[2]), Double.parseDouble(parts[3]), parts[4]));
        }
        br.close();
    } catch (IOException ex) { }


        loadFromFile();  
  }*/

  
  
  
  //by using database connectivity


   static void loadFromDatabase() {
    Students.clear();    
    try{
        
        ResultSet rs = DataBase_Student.executeSelectQuery("SELECT * FROM students");

        while(rs.next()) {
            
            int rolno = rs.getInt("RollNumber");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            double marks = rs.getDouble("marks");
            String department = rs.getString("department");

            Students.add(new Student(rolno, name, age, marks, department));
        }
    }
    catch (SQLException e) {
        e.printStackTrace();
    }
  }





}
