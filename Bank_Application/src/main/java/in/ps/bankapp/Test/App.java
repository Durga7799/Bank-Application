package in.ps.bankapp.Test;

import java.util.Scanner;

import in.ps.bankapp.dao.AccountDAO;
import in.ps.bankapp.dao.AccountDAOImp;
import in.ps.bankapp.dao.CustomerDAO;
import in.ps.bankapp.dao.CustomerDAOImp;
import in.ps.bankapp.dao.TransactionDAO;
import in.ps.bankapp.dao.TransactionDAOImp;
import in.ps.bankapp.dto.Customer;

public class App {
	static CustomerDAO cdao=new CustomerDAOImp();
	static AccountDAO adao=new AccountDAOImp();
	static TransactionDAO tdao=new TransactionDAOImp();
	static Scanner sc=new Scanner(System.in);
	public static void options(Customer c) {
		
		int choice=0;
		do {
			System.out.println("1. View Accounts");
			System.out.println("2. Check Balance");
			System.out.println("3. Deposit");
			System.out.println("4. Transfer Amount");
			System.out.println("5. View Passbook");
			System.out.println("6. Add Fund for FD");
			System.out.println("7. Exit");
			choice=sc.nextInt();		
		}while(choice!=7);
	}
}
