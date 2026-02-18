package observers;

import subject.WeatherDataSubject;

public class StatisticsDisplay implements Observer, DisplayElement{
	protected WeatherDataSubject subject;
	private float min = Float.MAX_VALUE;
	private float max = Float.MIN_VALUE;
	private float current;
	
	public StatisticsDisplay(WeatherDataSubject subject) {
		this.subject = subject;
		subject.registerObserver(this);
	}
	
	@Override
	public void update() {
		float temp = subject.getTemperature();
		current = temp;
		min = Math.min(min, temp);
		max = Math.max(max, temp);
		display();
	}
	
	public void display() {
		System.out.println(
				"Temperatura actual: " + current +
				" Temperatura minima: " + min + 
				" Temperatura Maxima: " + max	
		);
	}

}
