package bookregistration.book;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		Bookregistration lib=new Bookregistration();
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("\n 1. Add Book ");
			System.out.println("\n 2.Remove Book ");
			System.out.println("\n 3.Search Book ");
			System.out.println("\n 4.Display Book ");
			System.out.println("\n 5.Exit Book ");
			System.out.println("Enter your Choice ");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:{
				lib.addBook();
				break;
			}
			case 2:{
				System.out.println("Enter isbn number");
				String isbn=sc.next();
				lib.removebook(isbn);
				break;
				}
			case 3:{
				System.out.println("Enter the isbn number to search");
				String str=sc.next();
				Book b=lib.search(str);
				if(b!=null) {
					System.out.println("Present");
				}
				else {
					System.out.println("No");
				}
			}
			case 4:{
				lib.printall();
				break;
				
			}
			case 5:{
				System.exit(0);
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected");
			}
		}
		
	}

}
