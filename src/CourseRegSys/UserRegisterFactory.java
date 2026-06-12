package CourseRegSys;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRegisterFactory{

	private List<User> activeUsers;
	private static Map<String, User> users = new HashMap<>();

	//Constructor
	public UserRegisterFactory(List<User> recievedActiveUsers) {
		activeUsers = recievedActiveUsers;
	}


	public User registerUserInFactory(String name, String role, String password, String additionalInfo) throws IllegalArgumentException {
		if(activeUsers.size()<100) {
			int id = generateUserId();

			String key = id + "," + name + "," + password + "," + additionalInfo;
			if (!users.containsKey(key)) { // if user doesn't exist in the map

				//User user;
				switch (role) {

				case "LECTURER":
					users.put(key, new Lecturer(id, name, password, parseDepartments(additionalInfo)));
					break;
				case "TUTOR":
					Lecturer supervisor = findLecturer(additionalInfo); // Implement logic to find lecturer
					users.put(key, new Tutor(id, name, password, supervisor));
					break;
				case "STUDENT":
					users.put(key, new Student(id, name, password, additionalInfo));
					break;
				default:
					throw new IllegalArgumentException("Invalid role");
				}
			}
			else {System.out.println(users.get(key).getName() + ", You are already registered.");}
			
			System.out.println("Registration successful!");
			return users.get(key);
		}
		throw new IllegalAccessError("You have reached max active users (100 users).");
	}


	/**Assist methods**/
	//id is the num of users+1
	//unless certain user was removed, then new user gets that id
	private int generateUserId() {
		int i=1;
		for (User user : activeUsers) {
			if (i!=user.getId()) {
				return i;
			}
			i++;
		}
		return i++;
	}

	private List<String> parseDepartments(String departmentString) throws IllegalArgumentException {
		if (departmentString == null || departmentString.isEmpty()) {
			throw new IllegalArgumentException("Department information cannot be empty");
		}
		String[] departments = departmentString.split(",");
		List<String> departmentList = new ArrayList<>();
		for (String department : departments) {
			departmentList.add(department.trim()); // Remove leading/trailing whitespaces
		}
		return departmentList;
	}

	private Lecturer findLecturer(String lecturerName) throws IllegalArgumentException {
		if (lecturerName == null || lecturerName.isEmpty()) {
			throw new IllegalArgumentException("Lecturer name cannot be empty");
		}
		for (User user : activeUsers) {
			if (user instanceof Lecturer && user.getName().equals(lecturerName)) {
				return (Lecturer) user; // Cast to Lecturer type
			}
		}
		return null;
	}

}
