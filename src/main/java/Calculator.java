import java.util.Scanner;

public class Calculator {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        System.out.println("Select 1 to Add; Select 2 to Subtract; Select 3 to Multiply; Select 4 to Divide;");
        int Opr = sc.nextInt();

        switch(Opr){
            case 1:
                System.out.println("Sum of " +a+ " and " +b+ " is " + (a+b));
                break;
            case 2:
                System.out.println("Subtraction of " +a+ " and " +b+ " is " + (a-b));;
                break;
            case 3:
                System.out.println("Multiplication of " +a+ " and " +b+ " is " + (a*b));
                break;
            case 4:
                if(b == 0){
                    System.out.println("Undefined");
                } else {
                    System.out.println("Division of " +a+ " and " +b+ " is " + (a/b));;
                }
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
