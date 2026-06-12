package CourseRegSys;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentMenu implements Menu{

	Student student;
	private List<Course> courses;
	
	public StudentMenu(Student loggedInUser, List<Course> openCourses){
		student = loggedInUser;
		courses=openCourses;
	}

	public void openMenu() {
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();
		Scanner scanner = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\nStudent Menu:");
			System.out.println("1. View Available Courses");
			System.out.println("2. Register for Course");
			System.out.println("3. Unregister for Course");
			System.out.println("4. Logout");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();

			switch (choice) {
			case 1:
				viewAvailableCourses(student);
				break;
			case 2:
				chooseCourseToRegister(student);
				break;
			case 3:
				chooseCourseToCancelRegisteration(student);
				break;
			case 4:
				System.out.println("Logging out...");
				break;
			default:
				System.out.println("Invalid choice");
			}
		} while (choice != 4);
		
	}
	
	private void viewAvailableCourses(Student student) {
		List<Course> availableCourses = new ArrayList<>();
		for (Course course : courses) {
			if (!course.checkAvailability()) {
				availableCourses.add(course);
			}
		}

		if (availableCourses.isEmpty()) {
			System.out.println("There are currently no available courses.");
		} else {
			System.out.println("\nAvailable Courses:");
			for (int i = 0; i < availableCourses.size(); i++) {
				Course course = availableCourses.get(i);
				System.out.println((i + 1) + ". " + course.getName() + " (Capacity: " + course.getCapacity() + ")");
			}
		}
	}

	private void chooseCourseToRegister(Student student){
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();
		Scanner scanner = new Scanner(System.in);
		int choice;

		//Prompt
		do {
			System.out.println("\nRegister for Course:");
			System.out.println("1. View Available Courses");
			System.out.println("2. Enter Course Number");
			System.out.println("3. Back to Student Menu");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();

			switch (choice) {
			case 1:
				viewAvailableCourses(student);
				break;
			case 2:
				System.out.print("Enter course number: ");
				int courseNumber = scanner.nextInt();

				if (courseNumber > 0 && courseNumber <= courses.size()) {
					Course selectedCourse = courses.get(courseNumber - 1);

					system.registerToCourse(student,selectedCourse);
				} else {
					System.out.println("Invalid course number.");
				}
				break;
			case 3:
				// Back to student menu
				break;
			default:
				System.out.println("Invalid choice");
			}

		} while (choice != 3);
	}
	
	private void chooseCourseToCancelRegisteration(Student student) {
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();

		Scanner scanner = new Scanner(System.in);
		int choice=10;
		List<Course> copyList = student.getMyCourses();

		//Prompt
		while (choice != 0) {
			System.out.println("\nWhich course would you like to cancel registraion (enter course num):");
			student.viewUserCourses();
			System.out.println("Enter 0 to return to Student Menu");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();

			if (choice > 0 && choice <= copyList.size()) {
				Course selectedCourse = copyList.get(choice - 1);
				system.cancelRegisteration(student, selectedCourse);
			} else {
				System.out.println("Invalid course number.");
			}

			System.out.println("Invalid choice");
		}// Back to student menu
	}	
}
