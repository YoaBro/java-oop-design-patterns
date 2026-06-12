package CourseRegSys;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LecturerMenu implements Menu{

	Lecturer lecturer;
	private List<Course> courses;

	public LecturerMenu(Lecturer loggedInUser, List<Course> openCourses){
		lecturer = loggedInUser;
		courses=openCourses;
	}

	public void openMenu() {
		// Menu for lecturer actions
		//  - Create course
		//  - Manage existing courses (e.g., view enrolled students)
		System.out.println("Lecturer Menu:");
		System.out.println("1. Create Course");
		System.out.println("2. Delete Courses");
		System.out.println("3. Logout");

		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();

		switch (choice) {
		case 1:
			system.createCourse(lecturer);
			break;
		case 2:
			chooseCourseToDelete(lecturer);
			break;
		case 3:
			System.out.println("Logging out...");
			break;
		default:
			System.out.println("Invalid choice");
		}
	}


	private void chooseCourseToDelete(Lecturer lecturer){
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();

		Scanner scanner = new Scanner(System.in);
		System.out.println("Manage Courses:");
		List<Course> lecturersCourses = getCoursesByLecturer(lecturer);

		if (lecturersCourses.isEmpty()) {
			System.out.println("You haven't created any courses yet.");
		} 
		else {//prints all existing assigned courses 
			System.out.println("Your Courses:");
			lecturer.viewUserCourses();

			System.out.print("Enter course number to delete (or 0 to exit): ");//choose course to delete
			int courseToDelete = scanner.nextInt();

			while (courseToDelete > 0){
				if(courseToDelete <= lecturersCourses.size()) {//if 0 exit
					Course course = lecturersCourses.get(courseToDelete - 1);
					try {
						if (system.deleteCourse(course)) {//calls delete method in system
							System.out.println("Course deleted successfully!");
						}
					} catch (IllegalAccessException e) {
						System.out.println("Error: " + e.getMessage());
					}
				} 
				else {System.out.println("Invalid course number.");}
			}
			if(courseToDelete==0) {System.out.println("Exiting...");}
		}
	}

	public List<Course> getCoursesByLecturer(Lecturer lecturer) {
		List<Course> lecturersCourses = new ArrayList<>(lecturer.getMyCourses());
		return lecturersCourses;
	}

}
