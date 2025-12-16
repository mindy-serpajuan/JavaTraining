package ph.com.bpi.hello.M3_Act2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class M3_Activity2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
        Set<String> products = new HashSet<>();

		products.add("Laptop");
		products.add("Mouse");
		products.add("Keyboard");
		products.add("Monitor");
		products.add("Printer");

        int choice;

        do {
            System.out.println("\nSelect an option:");
            System.out.println("1. Search a product");
            System.out.println("2. Add a product");
            System.out.println("3. Print all products and count");
            System.out.println("4. Exit");
            System.out.println(">");
            
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
            
            	// Search a product
                case 1:
                    System.out.print("Enter product name to search: ");
                    String searchProduct = scanner.nextLine();

                    if (products.contains(searchProduct)) {
                        System.out.println("Product found: " + searchProduct);
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                // Add a product    
                case 2:
                    System.out.print("\nEnter product name to add: ");
                    String newProduct = scanner.nextLine();
                    if (products.add(newProduct)) {
                        System.out.println("Product added: " + newProduct);
                    } else {
                        System.out.println("Product already exists.");
                    }
                    break;

                // Print all products and count
                case 3:
                    System.out.println("\nAll products:");
                    for (String product : products) {
                         System.out.println(product);
                    }
                    System.out.println("Total unique products: " + products.size());
                    break;

                // Exit    
                case 4:
                    System.out.println("\nExiting...");
                    break;

                // Invalid Option  
                default:
                    System.out.println("Invalid Option. Please try again!");
            }
        } 
        while (choice != 4);

        scanner.close();
        
    }
}
