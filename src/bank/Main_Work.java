package bank;

import bank_Controller.Bank_Controller;
import bank_Model.BankDAO;
import bank_Views.Bank_Views;

public class Main_Work {

	public static void main(String[] args) {

		BankDAO dao = new BankDAO();
		Bank_Views views = new Bank_Views();
		Bank_Controller controller = new Bank_Controller(dao, views);
		controller.run();
	}
}

