package aviation.unit;

import java.util.ArrayList;
import java.util.List;

/**Composite**/
public class Airline implements AirlineComponent{
	/**List of all components: sub-airlines* or Flights directly owned by this Airline.
	 * coul'd theoretically hold *any* component that implements AirlinaComponent without changing the class (as required for Composite Pattern). 
	 * sub-airline = airline object of AirlineComponent type
	 * However, for the composite- it does not matter what class the component is.**/
	private List<AirlineComponent> components = new ArrayList<>();
	
	private String name; //Name of the airline

	//Constructor
	public Airline(String name) {
		this.name = name;
	}

	//Adds any component (currently sub-airline or flight) to the airline's list of components
	@Override
	public void addComponent(AirlineComponent component) {
		components.add(component);
	}

	//Removes a component from the airline's list of components
	@Override
	public void removeComponent(AirlineComponent component) {
		components.remove(component);
	}

	//Retrieves a component at a specific index
	@Override
	public AirlineComponent getComponent(int index) {
		return components.get(index);
	}
	
	//Retrieves airlines list of components
	@Override
	public List<AirlineComponent> getList() {
		return components;
	}
	
	/**Displays information about the airline and its sub-airlines or flights.
	 * Notice: implementation still doesn't require composite to know concrete classes. 
	 * all sub components, regardless of their class will have the same indentation.**/
	@Override
	public void displayInfo(int level) {
		//Create an indentation string based on the current level of hierarchy
		String indentation = "    ".repeat(level);
		System.out.println(indentation + "Airline: " + name);

		//Iterate through all components and display their info
		for (AirlineComponent component : components) {
			//Pass the next level of hierarchy to the sub-component's displayInfo method
			component.displayInfo(level + 1);
		}
	}
}
