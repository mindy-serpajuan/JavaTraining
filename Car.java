package ph.com.bpi.hello;

public class Car {
	
	private String brand;
	private String model;
		
		public Car(String brand, String model) {
			this.brand = brand;
			this.model = model;
        }

		public Car() {
			this.brand = "Unknown";
			this.model = "Unknown";
		}
		
		public String getBrand() {
			return brand;
		}
		public String getModel() {
			return model;	
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public void setModel(String model) {
			this.model = model;
		}
		public void displayInfo() {
			System.out.println("Brand: " + brand);
			System.out.println("Model: " + model);
		}
		
}
