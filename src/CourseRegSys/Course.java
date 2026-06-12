package CourseRegSys;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Course class (Encapsulation)
class Course {
	private int courseNumber;
	private String name;
	private CourseType type;
	private Lecturer lecturer;
	private Tutor tutor;
	private int capacity;
	private List<Student> enrolledStudents;
	private NotifyWaitingList waitList;

	public Course(int courseNumber, String name, CourseType type, Lecturer lecturer, Tutor tutor, int capacity) {
		this.courseNumber = courseNumber;
		this.name = name;
		this.type = type;
		this.lecturer = lecturer;
		this.tutor = tutor;
		this.capacity = capacity;
		this.enrolledStudents = new ArrayList<>();
		this.waitList = new NotifyWaitingList(this);
	}


	public Lecturer getCreator () {
		return this.lecturer;
	}

	public int getCourseNum() {
		return this.courseNumber;
	}

	public int getCapacity() {
		return this.capacity;
	}

	public String getName() {
		String copyName = new String(this.name);
		return copyName;
	}


	public boolean checkAvailability() {
		return enrolledStudents.size() < capacity;
	}

	public void enrollStudent(Student student) {
		if (checkAvailability()) {
			enrolledStudents.add(student);
			waitList.removeFromWaitlist(student); // Remove student from waitlist if applicable
			System.out.println("Successfully registered for " + this.getName());
		} 
		else {//If course capacity full, ask if they want to be added to the waitlist
			System.out.print("Would you like to be added to the waitlist for this course? (y/n): ");
	        Scanner scanner = new Scanner(System.in);
			String addToWaitlist = scanner.nextLine().toLowerCase();
			if (addToWaitlist.equals("y")) {
				waitList.addToWaitlist(student);
			}
		}
	}

	public boolean cancellEnrolled (Student student) {//האם ברגע שיש מקום, צריך שאוטומטית זה יודיע לכולם (במידה uha tbaho c'שןאןמעךןדא)
		if (enrolledStudents.contains(student)) {
			enrolledStudents.remove(student);
			if(!waitList.waitListEmpty()) {
				waitList.notifyWaitList();
			}
			return true;
		}
		System.out.println(student.getName()+" is not registered to "+this.getName());
		return false;
	}
	
	//Observer pattern for notification of wait list
	public void notifyWaitlistedStudents() {
		waitList.notifyWaitList();
	}
}