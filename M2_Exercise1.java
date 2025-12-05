package ph.com.bpi.hello;

public class M2_Exercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car1 = new Car();
		
		car1.setBrand ("Mazda");
		car1.setModel ("2");
		
		Car car2 = new Car("Mazda", "3");
		
		car1.displayInfo();
		car2.displayInfo();
	}

}
