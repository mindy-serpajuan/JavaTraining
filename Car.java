package ph.com.bpi.hello.M2_Act6;

public class Car extends Vehicle implements Refuelable {

	public Car(int numofWheels, String brandName) {
		this.setBrand(brandName);
		this.setWheels(numofWheels);
	}
	
	@Override
	public void startEngine() {
		System.out.println(this.getBrand() + " starting the engine");
		System.out.println(this.getWheels() + " wheels");
	}
	
	@Override
	public void refuel() {
		System.out.println("Refueling " + this.getBrand());
	}
	
	@Override
	public void destroy() {
		System.out.println(this.getBrand() + " Car is destroyed");
	}
}
