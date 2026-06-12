package CourseRegSys;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		CourseRegistrationSystem system = CourseRegistrationSystem.getInstance();//activate Course Registration System


		/**first prompt
		 * choosing action**/
		Scanner scanner = new Scanner(System.in);
		int choice;

		do {
			System.out.println("Menu:");
			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. Exit");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();

			switch (choice) {
			case 1:
				system.registerUser();//Calling register in system
				break;
			case 2:
				try {
					system.login();
				} catch (IllegalAccessException e) {
					e.printStackTrace();
				}//Calling login in system
				break;
			case 3:
				System.out.println("Exiting...");//by choosing 3, the do-while ends
				break;
			default:
				System.out.println("Invalid choice");
			}
		} while (choice != 3);
		scanner.close();
	}
}
