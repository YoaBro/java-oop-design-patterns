package CourseRegSys;

public class Tutor extends User {

	private Lecturer supervisor;

	public Tutor(int id, String name, String password, Lecturer supervisor) {
		super(id, name, password, Role.TUTOR);
		this.supervisor = supervisor;
		System.out.println("You're unique ID number is: "+this.getId());
	}
}