package calculator;

	import java.util.Scanner;

	public class SimpleCalculator {

	    // static variable (common for all objects)
	    static String appName = "Simple Java Calculator";

	    // instance variable (belongs to object)
	    double lastResult;

	    public static void main(String[] args) {

	        // local variable
	        Scanner sc = new Scanner(System.in);

	        System.out.println(appName);

	        /* --------------------------
	           Primitive Data Types
	           -------------------------- */

	        int a = 10;        // integer numbers (4 bytes)
	        double b = 20.5;   // decimal numbers (8 bytes)
	        char ch = 'J';     // single character
	        boolean isJavaFun = true; // true / false

	        System.out.println("\nPrimitive Values:");
	        System.out.println(a);
	        System.out.println(b);
	        System.out.println(ch);
	        System.out.println(isJavaFun);

	        /* --------------------------
	           User Input
	           -------------------------- */

	        System.out.print("\nEnter first number: ");
	        double num1 = sc.nextDouble();

	        System.out.print("Enter second number: ");
	        double num2 = sc.nextDouble();

	        System.out.println("\n1.Add  2.Subtract  3.Multiply  4.Divide");
	        System.out.print("Choose operation: ");
	        int choice = sc.nextInt();

	        double result = 0;

	        /* --------------------------
	           Calculator Logic
	           -------------------------- */

	        if (choice == 1) {
	            result = num1 + num2;
	        } 
	        else if (choice == 2) {
	            result = num1 - num2;
	        } 
	        else if (choice == 3) {
	            result = num1 * num2;
	        } 
	        else if (choice == 4) {
	            if (num2 == 0) {
	                System.out.println("Cannot divide by zero");
	                sc.close();
	                return;
	            }
	            result = num1 / num2;
	        } 
	        else {
	            System.out.println("Invalid choice");
	            sc.close();
	            return;
	        }

	        /* --------------------------
	           Type Casting
	           -------------------------- */

	        int intResult = (int) result; // double → int

	        /* --------------------------
	           Output Formatting
	           -------------------------- */

	        System.out.printf("\nResult = %.2f\n", result);
	        System.out.println("Result after casting to int = " + intResult);

	        /* --------------------------
	           Instance Variable
	           -------------------------- */

	        SimpleCalculator calc = new SimpleCalculator();
	        calc.lastResult = result;

	        System.out.println("Last result stored = " + calc.lastResult);

	        sc.close();
	        System.out.println("\nProgram Ended");
	    }
	}

