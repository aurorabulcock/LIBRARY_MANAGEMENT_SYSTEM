/*Aurora "Ro" Bulcock
 * COSC 1337 001
 * Began: 9/29/2023
 * Last Updated: 9/29/2023
 * Purpose: To encapsulate information about a book within
 * a library management system (Personal Project) 
 */

package libraryManagementSystemPackage;

import java.text.DecimalFormat;

public class Book {
	//Fields
	private String bookName = "";
	private String authorFirstName = "";
	private String authorMiddleInitial = "";
	private String authorLastName = "";
	private String isbnNumber = "";
	private double deweyDecimalNumber;

	//Static Initializers - none


	//Constructors
	public Book (String bookName, String authorFirstName, 
			String authorMiddleInitial, String authorLastName, 
			String isbnNumber, double deweyDecimalNumber) {

		setBookName(bookName);
		setAuthorFirstName(authorFirstName);
		setAuthorMiddleInitial(authorMiddleInitial);
		setAuthorLastName(authorLastName);
		setISBNNumber(isbnNumber);
		setDeweyDecimalNumber(deweyDecimalNumber);

	}

	//Methods
	//1- Getters & Setters

	//Book Name - Getter & Setter
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	//Author First Name - Getter & Setter
	public String getAuthorFirstName() {
		return authorFirstName;
	}
	public void setAuthorFirstName(String authorFirstName) {
		this.authorFirstName = authorFirstName;
	}

	//Author Middle Initial - Getter & Setter
	public String getAuthorMiddleInitial() {
		return authorMiddleInitial;
	}
	public void setAuthorMiddleInitial
	(String authorMiddleInitial) {
		this.authorMiddleInitial = authorMiddleInitial;
	}

	//Author Last Name - Getter & Setter
	public String getAuthorLastName() {
		return authorLastName;
	}
	public void setAuthorLastName(String authorLastName) {
		this.authorLastName = authorLastName;
	}

	//ISBN Number - Getter & Setter
	public String getISBNNumber() {
		return isbnNumber;
	}
	public void setISBNNumber(String isbnNumber) {
		this.isbnNumber = isbnNumber;
	}

	//Dewey Decimal Number - Getter & Setter
	public double getDeweyDecimalNumber() {
		return deweyDecimalNumber;
	}
	public void setDeweyDecimalNumber
	(double deweyDecimalNumber) {
		if (deweyDecimalNumber>=000.000)
			this.deweyDecimalNumber = deweyDecimalNumber;
		else
			this.deweyDecimalNumber = 000.000;
	}

	//2- Data Manipulation
	//Dewey Decimal Formatter
	DecimalFormat deweyDecimalFormat = new DecimalFormat("#000.000");
	//How do I get it to do ONLY necessary 0's?

	//3- Overridden Methods
	public String toString() {
		return "Book Name: "+getBookName()+
				"\n\tAuthor: "+getAuthorFirstName()+" "
				+(getAuthorMiddleInitial().equals(" ")?"(No Middle Initial)":getAuthorMiddleInitial())+" "
				+getAuthorLastName()+
				"\n\tISBN Number: "+getISBNNumber()+
				"\n\tDewey Decimal Number: "+
				(deweyDecimalFormat.format
						(getDeweyDecimalNumber()<000.000?"Not set":getDeweyDecimalNumber()));
	}
}
