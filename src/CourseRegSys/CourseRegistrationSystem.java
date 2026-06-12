package CourseRegSys;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**Singleton and Factory Method**/
public class CourseRegistrationSystem {

	/**Data**/
	private static CourseRegistrationSystem instance;
	private List<User> activeUsers;
	private List<Course> courses;


	/**Singleton Pattern methods**/
	private CourseRegistrationSystem() {
		activeUsers = new ArrayList<>();
		courses = new ArrayList<>();
	}
	public static CourseRegistrationSystem getInstance() {
		if (instance == null) {
			instance = new CourseRegistrationSystem();
		}
		return instance;
	}




	/**User Management**/
	public void registerUser() throws IllegalArgumentException {
		Scanner scanner = new Scanner(System.in);

		//Prompt
		System.out.println("Registration:");

		System.out.print("Enter name: ");
		String name = scanner.nextLine();

		String role = chooseRole();

		System.out.print("Enter password: ");
		String password = scanner.nextLine();

		System.out.print("Enter additional info: ");
		String additionalInfo = scanner.nextLine();

		UserRegisterFactory urf= new UserRegisterFactory(activeUsers);

		try {
			User user=urf.registerUserInFactory(name, role, password, additionalInfo);

			if(!activeUsers.contains(user)) {activeUsers.add(user);}//have separate list to UserRegisterFactory in order to lower dependency between classes and increase encapsulation

			List<Course> copyCourses = new ArrayList<>(courses);
			MenuFactory menu = new MenuFactory();
			menu.handleLogin(user, copyCourses);//next prompt. most of comlicated code happens behind the scenes.

		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}

	}

	public void login() throws IllegalAccessException {
		Scanner scanner = new Scanner(System.in);
		User loggedInUser = null;

		//Prompt
		System.out.println("Login:");
		System.out.print("Enter ID: ");
		int username = scanner.nextInt();
		scanner.nextLine();// Consume remaining newline (if any)
		System.out.print("Enter password: ");
		String password = scanner.nextLine();

		//Login as client requested 
		password = password.trim();
		for (User user : activeUsers) {
			if ((user.getId()==username) && (password.equalsIgnoreCase(user.getPassword()))) {/**shoul'd prob add another paramater, or make sure no duplicate users (of any type)**/
				loggedInUser = user;

				System.out.println("Login successful! Welcome, " + loggedInUser.getName());

				MenuFactory menu = new MenuFactory();
				menu.handleLogin(loggedInUser, courses);//next prompt

				break;
			}
		}
		// If no user was found
		if (loggedInUser == null) {
			System.out.println("Invalid username or password");
		}


	}


	/**Student Menu**/
	public void registerToCourse(Student student, Course selectedCourse) {
		try {
			selectedCourse.enrollStudent(student);//maybe put also addToWaitList here and addToCart. so to keep all classes seperate
			student.addToMyCourses(selectedCourse);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void cancelRegisteration(Student student, Course selectedCourse) {
		try {
			selectedCourse.cancellEnrolled(student);
			student.removeFromMyCourses(selectedCourse);//is it best if happens here or somewhere alse?
		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	/**Create and delete**/
	public void createCourse(User creator) {
		if (!(creator instanceof Lecturer ||  creator instanceof Tutor)) {
			throw new IllegalArgumentException("Only lecturers can create courses");
		}

		Scanner scanner = new Scanner(System.in);

		System.out.println("Create Course:");
		CourseTypeEnum type = CourseTypeEnum.valueOf(chooseCourseType());
		System.out.print("Enter course name: ");
		String name = scanner.nextLine();
		System.out.print("Enter course capacity: ");
		int capacity = scanner.nextInt();

		User otherStaff = null; // Initialize tutor as null (optional)
		// Optionally, get information to assign a tutor

		Course newCourse = this.createCourse(type, name, creator, otherStaff, capacity);

		System.out.println("Course created successfully! Course number: " + newCourse.getCourseNum());
	}

	public Course createCourse(CourseTypeEnum type, String name, User creator, User otherStaff, int capacity) throws IllegalArgumentException {
		if (!(creator instanceof Lecturer ||  creator instanceof Tutor)) {
			throw new IllegalArgumentException("Only lecturers can create courses");
		}

		Course course;
		switch(creator.getRole().toString()){
		case("LECTURER"):
			course = new Course(getNextCourseNumber(), name, type, (Lecturer) creator, (Tutor)otherStaff, capacity);
		break;
		case("Tutor"):
			course = new Course(getNextCourseNumber(), name, type, (Lecturer)otherStaff , (Tutor)creator, capacity);
		break;
		default:
			throw new IllegalArgumentException("Only lecturers can create courses");
		}

		creator.addToMyCourses(course);//do these actions here so they happen even if called this method directly
		courses.add(course);
		return course;
	}

	public boolean deleteCourse(Course course) throws IllegalAccessException {
		if (!courses.contains(course)) {
			throw new IllegalAccessException("Course not found");
		}

		else if(courses.remove(course)) {
			course=null;
			return true;		
		}
		return false;

	}


	/**Assist Methods**/
	private int getNextCourseNumber() {
		int i=1;
		for (Course course : courses) {
			if (i!=course.getCourseNum()) {
				return i;
			}
			i++;
		}
		return i++;
	}

	private static String chooseCourseType() {
		Scanner scanner = new Scanner(System.in);
		int rChoice=4;
		do {
			System.out.print("Enter course type (1. SEMINAR 2. ELECTIVE 3. COMPULSORY): ");
			rChoice = scanner.nextInt();
			switch (rChoice) {
			case 1:
				return "SEMINAR";
			case 2:
				return "ELECTIVE";
			case 3:
				return "COMPULSORY";
			default:
				System.out.println("Invalid choice! Enter one of these num 1/2/3 according to choice.");
			}
		}while (rChoice>3);
		return "Invalid";
	}

	private static String chooseRole() {
		Scanner scanner = new Scanner(System.in);
		int rChoice=4;
		do {
			System.out.print("Enter role num (1.LECTURER 2.TUTOR 3.STUDENT): ");
			rChoice = scanner.nextInt();
			switch (rChoice) {
			case 1:
				return "LECTURER";
			case 2:
				return "TUTOR";
			case 3:
				return "STUDENT";
			default:
				System.out.println("Invalid choice! Enter one of these num 1/2/3 according to choice.");
			}
		}while (rChoice>3);
		return "Invalid";
	}

	//supports complex classes (as part of facade pattern
	public List<Course> getCopyCourses(){
		List<Course> copyCourses = new ArrayList<>(courses);//!!!!!!צריך רשימה עם רפרנס אחר
		return copyCourses;
	}
}

