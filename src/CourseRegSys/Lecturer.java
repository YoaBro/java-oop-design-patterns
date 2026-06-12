package CourseRegSys;

import java.util.List;

public class Lecturer extends User {

	private List<String> departments;

	public Lecturer(int id, String name, String password,List<String> departments) {
		super(id, name, password, Role.LECTURER);
		this.departments = departments;
		System.out.println("You're unique ID number is: "+this.getId());
	}
}