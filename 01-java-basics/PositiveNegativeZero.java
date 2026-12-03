import java.util.Scanner;

public class PositiveNegativeZero {

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Your Number:");
        int num = s.nextInt();
        if(num < 0){
            System.out.println("Your Number "+num+" is Negative");
        }else if(num > 0){
            System.out.println("Your Number "+num+" is Positive");
        }else{
            System.out.println("Your Number "+num+" is Zero");
        }
        s.close();
    }
}