package aviation.unit;

import java.util.ArrayList;
import java.util.List;

//Observable for following flight updates
public class ObservableFlight implements Observable{
	private List<Observer> observers;
	private Flight flight;

	public ObservableFlight(Flight flight) {
		this.flight = flight;
		this.observers = new ArrayList<>();
	}

	@Override
	public void addObserver(Observer observer) {
		observers.add(observer);
	}

	@Override
	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	@Override
	public void notifyObservers(String message) {
		for (Observer observer : observers) {
			observer.update(message);
		}
	}

	// Method to notify observers of changes
	public void flightChanged(String message) {
		notifyObservers("Flight " + flight.getFlightNumber() + ": " + message);
	}
}
