package helloprj.carmanagement;

public class DieselCar extends Car implements AddOns {

	@Override
	public void engineType() {
		// TODO Auto-generated method stub
		System.out.println("Engine type is my diesel type");
		
	}
	public void audioSystem() {
		System.out.println("Audio System is with 6 speaker , woofers added");
		
	}
	public DieselCar(String model) {
		super(model);
	}
	

}
