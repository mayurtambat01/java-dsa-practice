import java.util.Scanner;

public class LargestOfThreeNumbers {
    
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Your 1st Number:");
        int num1 = s.nextInt();
        
        System.out.println("Enter Your 2nd Number:");
        int num2 = s.nextInt();
        
        System.out.println("Enter Your 3rd Number:");
        int num3 = s.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println("Largest Number Between Three Numbers is "+num1);
        }else if(num2 > num1 && num2 > num3){
            System.out.println("Largest Number Between Three Numbers is "+num2);
        }else{
            System.out.println("Largest Number Between Three Numbers is "+num3);
        }
        s.close();
    }
}
