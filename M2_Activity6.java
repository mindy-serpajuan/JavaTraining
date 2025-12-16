package ph.com.bpi.hello.M2_Act6;

public class M2_Activity6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car = new Car(4,"Mazda");
		Truck truck = new Truck(6,"Isuzu");
		
		car.startEngine();
		car.refuel();

		truck.startEngine();
		truck.refuel();
		
		destroyVehicle(car);
		destroyVehicle(truck);
		
	}

	private static void destroyVehicle(Vehicle vehicle) {
		vehicle.destroy();
	}
	
}
