package CourseRegSys;

import java.util.ArrayList;
import java.util.List;

//it's abstract as part of factory design pattern
public abstract class User {

	private int id;
	private String name;
	private String password;
	private Role role;
	private List<Course> myCourses = new ArrayList<>();

	public User(int id, String name, String password, Role role) {
		this.id = id;
		this.name = name;
		this.password = password;
		this.role = role;
	}

	public int getId() {
		return this.id;
	}

	public String getName() {
		String copyName = new String(this.name);
		return copyName;
	}

	public String getPassword() {
		String copyPassword = new String(this.password);
		return copyPassword;
	}

	public Role getRole() {
		return this.role;
	}

	public void addToMyCourses(Course course) {
		if(!myCourses.contains(course)) {
			myCourses.add(course);
		}
		else System.out.println("Already exists in myCourses");
	}
	public void removeFromMyCourses(Course course) {
		if(myCourses.contains(course)) {
			myCourses.remove(course);
		}
		else System.out.println("Doesn't exist in myCourses");
	}
	
	public List<Course> getMyCourses(){
		List<Course> copyMyCourses = new ArrayList<>(myCourses);
		return copyMyCourses;
	}
	
	public void viewUserCourses() {
		int i = 0;
		for (Course course : this.myCourses) {
			System.out.println((i++) + ". " + course.getName());
		}
	}



}
