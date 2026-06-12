package CourseRegSys;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotifyWaitingList {
	private final List<Student> waitList;
	private final Course course;
	
	public NotifyWaitingList(Course course1) {
		waitList = new ArrayList<>();
		this.course = course1;
	}

	public void addToWaitlist(Student Student) {
		if(!waitList.contains(Student)) {
			waitList.add(Student);
			System.out.println("You have been added to the waitlist for " + course.getName());
		}
		else {System.out.println("You'r already in waitlist, don't you remember?");}
	}

	public void removeFromWaitlist(Student Student) {
		if(waitList.contains(Student)) {
			waitList.remove(Student);	
			System.out.println("You have been removed from waitlist of " + course.getName());
		}
	}

	public boolean waitListEmpty() {
		return waitList.isEmpty();
	}

	public void notifyWaitList() {
		for (Student student : waitList) {
			student.notifyCourseAvailable(course);
		}
	}
}

