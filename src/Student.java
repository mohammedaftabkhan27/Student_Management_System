public class Student {
    private int rollNumber;
    private String name;
    private int age;
    private double marks;

    public Student(int rollNumber,String name,int age,double marks){
        this.rollNumber=rollNumber;
        this.name=name;
        this.age=age;
        this.marks=marks;
    }

    public int getRollNumber(){
        return rollNumber;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public double getMarks(){
        return marks;
    }

    public void setMarks(double marks){
        if(marks >=0 && marks <=100){
            this.marks=marks;
        }else {
            System.out.println("Invalid Marks");
        }
    }

    public void displayDetails(){
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Marks : "+marks);
    }
}
