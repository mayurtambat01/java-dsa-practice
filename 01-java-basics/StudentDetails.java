import java.util.Scanner;

public class StudentDetails {

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Your Name: ");
        String name = s.nextLine();

        System.out.println("Enter Your Age: ");
        int age = s.nextInt();

        System.out.println("Enter Your Percentage: ");
        double percentage = s.nextDouble();

        System.out.println("Enter Your Grade: ");
        char grade = s.next().charAt(0);

        System.out.println("Student Details");

        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Percentage: "+percentage);
        System.out.println("Grade: "+grade);

        s.close();
    }    
}