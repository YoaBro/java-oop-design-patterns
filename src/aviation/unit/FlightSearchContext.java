package aviation.unit;

import java.util.ArrayList;
import java.util.List;

public class FlightSearchContext{
	private FlightSearchStrategy strategy;

	//Choose strategy
	public void setStrategy(FlightSearchStrategy strategy) {
		this.strategy = strategy;
	}

	//Chosen strategy class searches and returns sorted list by strategy
	public List<Flight> searchFlights(AirlineComponent airComp) {
		List<AirlineComponent> airCompList = new ArrayList<>(airComp.getList());
		return strategy.searchFlights(airCompList);
	}
	
	public void printS(AirlineComponent airComp) {
		List<AirlineComponent> airCompList = new ArrayList<>(airComp.getList());
		strategy.printS(airCompList);
	}
}
