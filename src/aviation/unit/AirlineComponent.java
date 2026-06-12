package aviation.unit;

import java.util.List;

public interface AirlineComponent {
	//Adds a component (sub-airline or flight) to the current component
    void addComponent(AirlineComponent component);

    //Removes a component from the current component
    void removeComponent(AirlineComponent component);

    //Retrieves a component at a specific index
    AirlineComponent getComponent(int index);
    
    //Retrieves "tree" list of composite
	List<AirlineComponent> getList();

    //Displays information about the current component and its sub-components
    void displayInfo(int level);
}
