package ph.com.bpi.hello;
import java.util.Scanner;

public class M1_Activity3 {
	
    public static int add_num(int a, int b) {
	    return a + b;
    }
    
    public static int difference_num(int a, int b) {
	    return a - b;
    }	
    
    public static int product_num(int a, int b) {
	    return a * b;
    }	
    public static void main(String[] args) {
    	Scanner input = new Scanner(System.in);
    	
   	 System.out.println("Enter first integer ");
   	 int num1 = input.nextInt();
   	
   	 System.out.println("Enter second integer ");
   	 int num2 = input.nextInt();
   	 
   	 int sum = add_num(num1, num2);
   	 int difference = difference_num(num1, num2);
   	 int product = product_num(num1, num2);
   	 
   	 System.out.println("Sum: " + sum);
   	 System.out.println("Difference: " + difference);
   	 System.out.println("Product: " + product);	
   	 
   	 input.close();
    }
	
}
