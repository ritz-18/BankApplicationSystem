package bank_Controller;

import java.util.List;


import bank_Model.BankDAO;
import bank_Model.account;
import bank_Views.Bank_Views;

public class Bank_Controller {

	private BankDAO dao;
	private Bank_Views views;
	
	public Bank_Controller(BankDAO dao, Bank_Views views) {
		super();
		this.dao = dao;
		this.views = views;
	}
	
	public void run() {
		while (true) {
			int choice = views.showMenu();
			switch (choice) {
			case 1: {
				
				String name = views.getname();
				String accountNumber = views.getaccountNumber();
				String pin = views.getpin();
				double balance = views.getbalance();
				account ac = new account(name,accountNumber,pin,balance );
				int i = dao.insert(ac);
				System.out.println(i != 0 ? "success....\n" : "something went wrong...\n");
			}
				break;
			case 2: {
				int id = views.getid();
				String name = views.getname();
				String accountNumber = views.getaccountNumber();
				String pin = views.getpin();
				double balance = views.getbalance();
				account ac = new account(id,name,accountNumber,pin,balance );
				int i = dao.update(ac);
				System.out.println(i != 0 ? "success....\n" : "something went wrong...\n");
			}
				break;
   		case 3: {

				int id = views.getid();
				int i = dao.delete(id);
				System.out.println(i != 0 ? "success....\n" : "something went wrong...\n");
			}
 			break;
			case 4: {
				List<account> list = dao.read();
				for (account a : list)
					System.out.println(a);
				System.out.println();
			}
				break;
			case 5:{
				int debitId = views.getDebitId();
				int creditId = views.getCreditId();
				double balance = views.getbalance();
					
				dao.transfer(balance, debitId, creditId);
			}
				break;
			case 6 : {
				int id = views.getid();
				double amount = views.getbalance();
				dao.debit(amount, id);
				}
			break;
			case 7:{
				int id = views.getid();
				double amount = views.getAmount();
					dao.credit(amount, id);
			}
			break;
			case 8:
				System.out.println("exit...");
				return;
			default:
				System.out.println("invalied choice");
			}
		}
	}

}
