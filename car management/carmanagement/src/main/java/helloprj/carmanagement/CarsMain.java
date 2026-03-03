package helloprj.carmanagement;

public class CarsMain {
	public static void main(String[] args) {
	 PetrolCar p=new PetrolCar("Swift");
	 p.engineType();
	 p.audioSystem();
	 p.showModel();
	 p.roofOpen();
	 DieselCar d=new DieselCar("a");
	 d.engineType();
	 d.audioSystem();
	 d.showModel();
	 d.roofOpen();
	 
 }
}
