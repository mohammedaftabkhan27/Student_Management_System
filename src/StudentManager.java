public class StudentManager {
    private Student[] students;
    private int count;

    StudentManager(int capacity) {
        this.students = new Student[capacity];
        this.count = 0;
    }

    public void addStudent(Student student) {
        if(count<students.length){

            for(int i = 0; i < count; i++){
                if(students[i].getRollNumber()==student.getRollNumber()){
                    System.out.println("Roll Number Already Exists");
                    return;
                }
            }

            if(!(student.getMarks()>=0 && student.getMarks()<=100)){
                System.out.println("Invalid Marks");
                return;
            }
            students[count] = student;
            count++;
            System.out.println("Student Added Successfully");
        }else {
            System.out.println("Storage Full");
        }
    }

    public void displayAllStudents() {
        if (count == 0) {
            System.out.println("No Student Found");
        } else {
            for (int i = 0; i < count; i++)
                students[i].displayDetails();
        }
    }

    public void searchStudent(int rollNumber) {
        for (int i = 0; i < count; i++) {
            if (students[i].getRollNumber() == rollNumber) {
                students[i].displayDetails();
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    public void updateStudent(int rollNumber, double marks) {
        for (int i = 0; i < count; i++) {
            if (students[i].getRollNumber() == rollNumber) {
                students[i].setMarks(marks);
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    public void deleteStudent(int rollNumber) {
        for (int i = 0; i < count; i++) {
            if (students[i].getRollNumber() == rollNumber) {

                for (int j = i; j < count-1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                count--;

                System.out.println("Student Deleted Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }
}