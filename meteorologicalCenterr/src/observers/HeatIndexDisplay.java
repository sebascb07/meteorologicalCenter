package observers;

import subject.WeatherDataSubject;

public class HeatIndexDisplay implements Observer, DisplayElement{
	protected WeatherDataSubject subject;
	private float temp;
	private float hum;
	private double heat;
	
	public HeatIndexDisplay(WeatherDataSubject subject) {
		this.subject = subject;
		subject.registerObserver(this);
	}

	public void update(){
		temp = subject.getTemperature();
		hum = subject.getHumidity();
		heat = -8.78469475556 + (1.61139411*temp) + 
				(2.33854883889*hum) + (-0.14611605*temp*hum) + 
				(-0.012308094*Math.pow(temp, 2)) + (-0.0164248277778*Math.pow(hum, 2)) +
				( 2.211732e-3 *Math.pow(temp,2)*hum) + (7.2546e-4*temp*Math.pow(hum, 2)) +
				(-3.582e-6*Math.pow(temp, 2)*Math.pow(hum, 2));
		display();
	}
	public void display() {
		System.out.println("El indice de calor con la temperatura actual: " + temp + 
				" y la humedad actual: " + hum + " es: " + heat );
	}
}
