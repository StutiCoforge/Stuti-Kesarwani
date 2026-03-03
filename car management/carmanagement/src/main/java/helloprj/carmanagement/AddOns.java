package helloprj.carmanagement;

public interface AddOns {
	public default void audioSystem() {
		System.out.println("Audio system,by default 2 speaker");
	}
	public default void roofOpen() {
		System.out.println("By default roof open disabaled");
	}

}
