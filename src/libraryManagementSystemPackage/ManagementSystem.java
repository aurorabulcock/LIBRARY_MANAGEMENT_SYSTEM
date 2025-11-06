/*Aurora "Ro" Bulcock
 * COSC 1337 001
 * Began: 9/29/2023
 * Last Updated: 9/29/2023
 * Purpose: To encapsulate information about a book within
 * a library management system (Personal Project) 
 */

package libraryManagementSystemPackage;

import java.util.Scanner;

public class ManagementSystem {
	public static void main(String[] args) {
		//Scanner for Inputting Book Information
		Scanner scanner = new Scanner(System.in);
		String bookName = "";

		//Do/While Loop For Inputting Book Information
		do {
			System.out.print("Please enter a book name"+
					" (please enter 'done' when complete): ");
			bookName = scanner.nextLine();
			if (!bookName.equals("done")) {
				System.out.print("Please enter the Author's First Name: ");
				String authorFirstName = scanner.nextLine();

				System.out.print("Please enter the Author's Middle Initial (with a period after): ");
				String authorMiddleInitial = scanner.nextLine();

				System.out.print("Please enter the Author's Last Name: ");
				String authorLastName = scanner.nextLine();

				System.out.print("Please enter the book's ISBN Number: ");
				String isbnNumber = scanner.nextLine();

				System.out.print("Please enter the book's Dewey Decimal Number: ");
				double deweyDecimalNumber = scanner.nextDouble();

				//Throw away whitespace
				scanner.nextLine();
				System.out.println();

				//create and print out the Book
				Book book = new Book(bookName,authorFirstName,authorMiddleInitial,authorLastName,
						isbnNumber, deweyDecimalNumber);
				System.out.println(book.toString());
				
				//Figure out how to get the invalid response to loop back to the original
				//question

				System.out.print("Do you wish to check out this book?"+
						" Please enter yes or no: ");
				switch (scanner.nextLine()) {
				case "Yes":
					System.out.print("Please enter today's date (MM/DD/YYYY): ");
					String checkOutDate = scanner.nextLine();
					System.out.println("Your checkout date is: "+checkOutDate+
							"\nYour book is due in 2 weeks, happy reading!\n");
					break;
				case "yes":
					System.out.print("Please enter today's date (MM/DD/YYYY): ");
					String checkOutDate2 = scanner.nextLine();
					System.out.println("Your checkout date is: "+checkOutDate2+
							"\nYour book is due in 2 weeks, happy reading!\n");
					break;
				case "No":
					System.out.println("You have declined to check out this book.");
					break;
				case "no":
					System.out.println("You have declined to check out this book.");
					break;
				default:
					System.out.println("Sorry, that was not a valid response."+
							" Please try again");
				}

			} 

		}while (!bookName.equals("done"));
		scanner.close();
	}
}