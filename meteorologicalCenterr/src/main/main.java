package main;

import observers.CurrentConditionsDisplay;
import observers.ForecastDisplay;
import observers.HeatIndexDisplay;
import observers.PressureDisplay;
import observers.StatisticsDisplay;
import subject.WeatherData;

public class main {
	public static void main(String[] args) {
		WeatherData weatherData = new WeatherData();
		
		new CurrentConditionsDisplay(weatherData);
		new StatisticsDisplay(weatherData);
		new ForecastDisplay(weatherData);
		new PressureDisplay(weatherData);
		new HeatIndexDisplay(weatherData);
		
		weatherData.measurementsChanged(25, 67, 1015);
		System.out.println("_______________________________________________________");
		weatherData.measurementsChanged(30, 71, 1020);
		System.out.println("_______________________________________________________");
		weatherData.measurementsChanged(17, 42, 1009);
	}

}
