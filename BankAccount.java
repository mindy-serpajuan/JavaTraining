package ph.com.bpi.hello.M4_Act1;

public class BankAccount {

	public static void main(String[] args) {
		
		System.out.println("=== Bank Account Name Display ===");
		
		testCase("ACC-001"); 
		testCase("ACC-999");
		
		System.out.println("=== Program completed successfully! ===");
	}

	private static void testCase(String accountNumber) {
		System.out.println("\nLooking up account : " + accountNumber);
        try {
            String name = getAccountName(accountNumber); 
            String upperName =name.toUpperCase();
            System.out.println("Account holder : " + upperName);
        } catch (NullPointerException e) {
            System.out.println("Error : Account not found!\n");
        }
	}
        public static String getAccountName(String accountNumber) {
            if (accountNumber.equals("ACC-001")) {
                return "Juan Dela Cruz";
            } else if (accountNumber.equals("ACC-002")) {
                return "Maria Santos";
            } else {
                return null;
            }
	}
	
}
