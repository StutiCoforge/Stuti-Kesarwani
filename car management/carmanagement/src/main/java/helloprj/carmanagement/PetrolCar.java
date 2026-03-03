package helloprj.carmanagement;

public class PetrolCar extends Car implements AddOns{
	public void engineType() {
		System.out.println("Engine type is petrol type");
		
	
	}
	public void audioSystem() {
		System.out.println("Audio System is with 6 speaker , woofers added");
		
	}
	public PetrolCar(String model) {
		super(model);
	}
}
