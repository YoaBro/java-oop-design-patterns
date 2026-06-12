package CourseRegSys;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TutorMenu implements Menu{

	Tutor tutor;
	private List<Course> courses;

	public TutorMenu(Tutor loggedInUser, List<Course> openCourses){
		tutor = loggedInUser;
		courses=openCourses;
	}

	public void openMenu() {
		// Menu for tutor actions
		//  - Create course
		//  - Manage existing courses (e.g., view enrolled students)
		System.out.println("Tutor Menu:");
		System.out.println("1. Create Course");
		System.out.println("2. Delete Courses");
		System.out.println("3. Logout");

		//
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();

		switch (choice) {
		case 1:
			system.createCourse(tutor);
			break;
		case 2:
			chooseCourseToDelete(tutor);
			break;
		case 3:
			System.out.println("Logging out...");
			break;
		default:
			System.out.println("Invalid choice");
		}
	}


	private void chooseCourseToDelete(Tutor tutor){
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();

		Scanner scanner = new Scanner(System.in);
		System.out.println("Manage Courses:");
		List<Course> tutorsCourses = getCoursesByTutor(tutor);

		if (tutorsCourses.isEmpty()) {
			System.out.println("You haven't created any courses yet.");
		} 
		else {//prints all existing assigned courses 
			System.out.println("Your Courses:");
			tutor.viewUserCourses();

			System.out.println("Enter course number to delete (or 0 to exit): ");//choose course to delete
			int courseToDelete = scanner.nextInt();

			while (courseToDelete > 0){//if 0 exit
				if(courseToDelete <= tutorsCourses.size()) {
					Course course = tutorsCourses.get(courseToDelete - 1);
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

	public List<Course> getCoursesByTutor(Tutor tutor) {
		List<Course> tutorsCourses = new ArrayList<>(tutor.getMyCourses());
		return tutorsCourses;
	}

}