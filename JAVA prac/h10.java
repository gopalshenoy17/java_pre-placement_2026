import java.util.Scanner;

public class h10 {
    public static void main(String []args){
        int rollNo;
        String name;
        double cgpa;
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n = scanner.nextInt();
        for(int i=0; i<n; i++){
            System.out.print("Enter roll number: ");
            rollNo = scanner.nextInt();
            System.out.print("Enter name: ");
            name = scanner.next();
            System.out.print("Enter CGPA: ");
            cgpa = scanner.nextDouble();

System.out.println("--------------------------------------------------------------");
            System.out.println("Student Details:");
            System.out.println("Roll Number: " + rollNo);
            System.out.println("Name: " + name);
            System.out.println("CGPA: " + cgpa);
System.out.println("--------------------------------------------------------------");   
        
           
        }
        scanner.close();
        
    }
    
}
