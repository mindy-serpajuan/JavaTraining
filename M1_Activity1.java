package ph.com.bpi.hello;
import java.util.Scanner;

public class M1_Activity1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner name_input = new Scanner(System.in);
		System.out.print("What is your name? ");
		String name = name_input.next();
        System.out.println("Hello, " + name + "!");
        
        name_input.close();
        
	}

}
