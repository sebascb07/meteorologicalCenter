package subject;

import java.util.ArrayList;
import java.util.List;

import observers.Observer;

public class WeatherData implements WeatherDataSubject {
	
	private List<Observer> observers = new ArrayList<>();
	
	private float temperature;
	private float humidity;
	private float pressure;
	
	@Override
	public void registerObserver(Observer o){
		observers.add(o);
	}
	
	@Override
	public void removeObserver(Observer o) {
		observers.remove(o);
	}
	@Override
	public void notifyObservers() {
		for(Observer o : observers) {
			o.update();
		}
	}
	
	public void measurementsChanged(float t, float h, float p) {
		this.temperature = t;
		this.humidity = h;
		this.pressure = p;
		notifyObservers();
	}

	@Override
	public float getTemperature() {
		return temperature;
	}
	@Override
	public float getHumidity() {
		return humidity;
	}
	@Override
	public float getPressure() {
		return pressure;
	}
}
