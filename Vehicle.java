package ph.com.bpi.hello.M2_Act6;

public abstract class Vehicle {

	private String brand;
	private int numOfWheels = 4;
	
	public Vehicle(String brandName, int numWheels) {
		this.brand = brandName;
		this.numOfWheels  = numWheels;	
	}
	
	public Vehicle () {
	}
	
	public void destroy() {
		System.out.println(this.getBrand() + " is destroyed");
	}
   
	public void setBrand(String brandName) {
		this.brand = brandName;
	}
	
	public String getBrand() {
		return brand;
	}

	public void setWheels(int numWheels) {
		this.numOfWheels = numWheels;
	}
	
	public int getWheels() {
		return numOfWheels;
	}
	
	abstract void startEngine();

	public void refuel() {
	}

}
