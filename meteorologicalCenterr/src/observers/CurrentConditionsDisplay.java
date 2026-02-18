package observers;

import subject.WeatherDataSubject;

public class CurrentConditionsDisplay implements Observer, DisplayElement{
	
	protected WeatherDataSubject subject;
	private float temp, hum, pressr;
	
	public CurrentConditionsDisplay(WeatherDataSubject subject) {
		this.subject = subject;
		subject.registerObserver(this);
	}
	
	public void update() {
		temp = subject.getTemperature();
		hum = subject.getHumidity();
		pressr = subject.getPressure();
		System.out.println("datos actualizados");
		display();
	}
	public void display() {
		System.out.println(
				"Actual -> Temperature: " + temp +
				" Humedad: " + hum +
				" presion: " + pressr
		);
		
	}

}
