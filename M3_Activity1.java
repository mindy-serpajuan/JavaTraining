package ph.com.bpi.hello.M3_Act1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class M3_Activity1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> products = new ArrayList<>();
		products.add ("Laptop");
		products.add ("Mouse");
		products.add ("Keyboard");
		products.add ("Monitor");
		products.add ("Printer");
		
		System.out.println("All products:");
		printProducts(products);
		products.add("Webcam");
		products.remove("Mouse");
		
		System.out.println("\nAfter adding and removing products:");
		printProducts(products);
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\nEnter product name to search: ");
		String searchItem = scanner.nextLine();
		
		boolean found = false;
		for (String product : products) {
			if (product.equalsIgnoreCase(searchItem)) {
				found = true;
				break;
			}
		}
		
		if (found) {
			System.out.println("Product found: " + searchItem);
		} else {
			System.out.println("Product not found.");
		}
		
		scanner.close();
	}

	private static void printProducts(List<String> products) {
		// TODO Auto-generated method stub
		int index =  1;
		for (String product : products) {
			System.out.println(index + ". " + product);
			index++;
		}
	}


}
