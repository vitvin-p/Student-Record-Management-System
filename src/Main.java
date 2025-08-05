import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int id = 1;
        Student student = new Student();
        while(true){

            System.out.println("1. Add Student \n2. View All Students \n3. Update Student \n4. Delete Student");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.print("\nEnter Student name : ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Student Mark : ");
                    int marks = sc.nextInt();
                    sc.nextLine();

                    list.add(new Student(id++,name,marks));
                    System.out.println("Student Added Successfully...\n");
                    break;

                case 2:
                    for (Student s : list){
                        System.out.println(s);
                    }
                    break;

                case 3:
                    System.out.print("\nEnter Student Id : ");
                    int id1 = sc.nextInt();
                    sc.nextLine();
                    Student student1 = null;
                    for (Student s2 : list){
                        if(s2.getStudentId() == id1){
                            student1 = s2;
                        }
                    }

                    if (student1 == null){
                        System.out.println("Student not found.. ");
                        break;
                    }

                    System.out.println("\n1. Update Name \n2. Update Marks");
                    System.out.print("Enter your choice : ");
                    int choice2 = sc.nextInt();
                    switch (choice2){
                        case 1:
                            System.out.print("\nEnter the new name : ");
                            sc.nextLine();
                            String str = sc.nextLine();
                            student1.setStudentName(str);
                            break;

                        case 2:
                            System.out.print("\nEnter the new mark : ");
                            int mark = sc.nextInt();
                            sc.nextLine();
                            student1.setMarks(mark);
                            System.out.println("Student Updated Successfully...\n");
                            break;
                    }
                    break;
                case 4:
                    System.out.print("\nEnter Student Id : ");
                    int id2 = sc.nextInt();
                    sc.nextLine();
                    Student student2 = null;
                    for (Student s2 : list){
                        if(s2.getStudentId() == id2){
                            student2 = s2;
                            list.remove(s2);
                            System.out.println("Student Deleted Successfully...\n");
                            break;
                        }
                    }

                    if (student2 == null){
                        System.out.println("Student not found.. ");
                        break;
                    }
                    break;
            }
        }
    }
}