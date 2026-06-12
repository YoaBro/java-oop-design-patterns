package CourseRegSys;

import java.util.List;

public class MenuFactory {

	public MenuFactory() {
		
	}
	
	public void handleLogin(User loggedInUser, List<Course> openCourses) {
		switch (loggedInUser.getRole()) {
		case LECTURER:
			System.out.println("Welcome Lecturer " + loggedInUser.getName());
			Lecturer lecturer = (Lecturer) loggedInUser;
			LecturerMenu lecMen = new LecturerMenu(lecturer, openCourses);
			lecMen.openMenu();
			break;
		case TUTOR:
			System.out.println("Welcome Tutor " + loggedInUser.getName());
			Tutor tutor = (Tutor) loggedInUser;
			TutorMenu tutMen = new TutorMenu(tutor, openCourses);
			tutMen.openMenu();
			break;
		case STUDENT:
			System.out.println("Welcome Student " + loggedInUser.getName());
			Student student= (Student) loggedInUser;
			StudentMenu stuMen = new StudentMenu(student,openCourses);
			stuMen.openMenu();
			break;
		}
	}
}
