package CourseRegSys;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Student extends User implements CourseObserver {

	private String major;

	public Student(int id, String name, String password, String major) {
		super(id, name, password, Role.STUDENT);
		this.major = major;
		System.out.println("You're unique ID number is: "+this.getId());
	}

	@Override
	public void notifyCourseAvailable(Course course) {
		System.out.println(String.format("Notification: A seat is now available in course %s", course.getName()));
	}
}
