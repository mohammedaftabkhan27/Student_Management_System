import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager(100);
        int choice ;

        do{
            System.out.println("====STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Students");
            System.out.println("6. Exit");

            System.out.println("Enter your choice : ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Roll Number: ");
                    int rollNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Name");
                    String name = sc.nextLine();

                    System.out.println("Enter The Age");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter The Marks");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(rollNumber,name,age,marks);

                    manager.addStudent(s);
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    System.out.println("Enter Roll Number to Search : ");
                    int SearchrollNumber = sc.nextInt();
                    manager.searchStudent(SearchrollNumber);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Update : ");
                    int updateRollNumber = sc.nextInt();

                    System.out.print("Enter New Marks : ");
                    double newMarks = sc.nextDouble();

                    manager.updateStudent(updateRollNumber,newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to Delete : ");
                    int deleteRollNumber = sc.nextInt();

                    manager.deleteStudent(deleteRollNumber);
                    break;

                case 6:
                    System.out.println("Thank You! Exiting Student Management System");
                    break;

                default:
                    System.out.println("Invalid Choice. Please Try Again");
            }
        }while (choice != 6);

        sc.close();
    }
}
