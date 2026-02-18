package observers;

import subject.WeatherDataSubject;

public class ForecastDisplay implements Observer, DisplayElement{
	protected WeatherDataSubject subject;
	private float lastpressure;
	private float currentpressure;
	
	public ForecastDisplay(WeatherDataSubject subject) {
		this.subject = subject;
		subject.registerObserver(this);
	}
	@Override
	public void update() {
		lastpressure = currentpressure;
		currentpressure = subject.getPressure();
		display();
		
	}
	public void display() {
		if(currentpressure > lastpressure) {
			System.out.println("Pronostico: va a haber un buen tiempo, mas estable y despejado");
		}else if (currentpressure < lastpressure) {
			System.out.println("Pronostico: va a haber mal tiempo, inestabilidad con nubes y posible lluvia ");
		}else {
			System.out.println("Pronostico: va a haber un tiempo similar al ya registrado ");
		}
	}
}
