package observers;

import subject.WeatherDataSubject;

public class PressureDisplay implements Observer, DisplayElement {
	protected WeatherDataSubject subject;
	private float currentpressure;
	
	public PressureDisplay(WeatherDataSubject subject) {
		this.subject = subject;
		subject.registerObserver(this);
	}
	public void update() {
		currentpressure = subject.getPressure();
		display();
	}
	public void display() {
		System.out.println("Presion actual: " + currentpressure + " hPa");
	}
	
}
