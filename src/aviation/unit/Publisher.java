package aviation.unit;

import java.util.ArrayList;
import java.util.List;

//Observable for creating broadcast messaging list
public class Publisher implements Observable{
	private List<Observer> observers;

	public Publisher() {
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
}
