class Car {
	void print(){
		System.out.println("This is Parent class");
	}
	
	void Engine() {
		System.out.println("Car has an engine");
	}
	
	void Run1() {
		System.out.println("Car Speeding");
	}
}

class Feature extends Car{
	void Fuel() {
		System.out.println("Using Petrol");
	}
}

public class Demo {
	public static void main(String args[]) {
		Feature f = new Feature();
		f.Fuel();
		f.print();
		f.Engine();
		f.Run1();
	}
}