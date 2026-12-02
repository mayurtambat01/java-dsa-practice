import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter First Number:");
        double a = s.nextDouble();

        System.out.println("Enter Second Number:");
        double b = s.nextDouble();

        System.out.println("Simple Calculator");
        System.out.println("Addition: "+ (a+b));
        System.out.println("Subtraction: "+ (a-b));
        System.out.println("Multiplication: "+ (a*b));

        if(b != 0){
            System.out.println("Division: "+(a/b));
            System.out.println("Remainder: "+(a%b));
        }else{
            System.out.println("Division: Cannot Divide by Zero");
            System.out.println("Remainder: Cannot Divide by Zero");
        }
        s.close();
    }
}
