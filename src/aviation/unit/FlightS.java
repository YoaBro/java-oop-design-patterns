package aviation.unit;

import java.time.Duration;
import java.time.LocalDateTime;

//Sample Flight class
class FlightS {
	//Flight data
	private String flightNumber;
	private double price;
	private LocalDateTime departureTime;
	private Duration duration;

	public FlightS(String flightNumber, double price, LocalDateTime departureTime, Duration duration) {
		this.flightNumber = flightNumber;
		this.price = price;
		this.departureTime = departureTime;
		this.duration = duration;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public double getPrice() {
		return price;
	}

	public LocalDateTime getDepartureTime() {
		return departureTime;
	}

	public Duration getDuration() {
		return duration;
	}
}
