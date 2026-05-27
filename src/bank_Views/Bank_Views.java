package bank_Views;

import java.util.Scanner;

public class Bank_Views {

	private Scanner sc = new Scanner(System.in);

	public int showMenu() {
		System.out.println("Enter 1 for insert : ");
		System.out.println("Enter 2 for update: ");
		System.out.println("Enter 3 for delete : ");
		System.out.println("Enter 4 for read : ");
		System.out.println("Enter 5 for transfer :");
		System.out.println("Enter 6 for debit : ");
		System.out.println("Enter 7 for credit : ");
		System.out.println("Enter 8 for exit........ : ");
		System.out.println("------------------------- ");
		return sc.nextInt();

	}
	
	public int getCreditId() {
		System.out.println("Enter credit Id : ");
		return sc.nextInt();
	}
	
	public int getDebitId() {
		System.out.println("Enter debit Id : ");
		return sc.nextInt();
	}

	public int getid() {
		System.out.println("Enter id");
		return sc.nextInt();
	}

	public String getname() {
		sc.nextLine();
		System.out.println("Enter name");
		return sc.nextLine();
	}

	public String getaccountNumber() {
		System.out.println("Enter account number :");
		return sc.nextLine();
	}

	public String getpin() {
		
		System.out.println("Enter pin : ");
		return sc.nextLine();
	}
	
	public double getAmount() {
		System.out.println("Enter amount : ");
		return sc.nextDouble();
	}

	public double getbalance() {
		
		System.out.println("Enter balance : ");
		return sc.nextDouble();
	}

}
