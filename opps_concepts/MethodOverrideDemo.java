package opps_concepts;

class Car{
	void ApplyBrake(){
		
		System.out.println("Apply brake");
	}
}

class Tata extends Car{
	
	void ApplyBrake(){
		
		System.out.println(" Tata Apply brake");
	}
	
}



public class MethodOverrideDemo {
	public static void main(String[] args) {
	Car car = new Tata();
	car.ApplyBrake();
	
	Tata tata= new Tata();
	tata.ApplyBrake();
	
	Car car1 = new Car();
	car1.ApplyBrake();

	}
}
