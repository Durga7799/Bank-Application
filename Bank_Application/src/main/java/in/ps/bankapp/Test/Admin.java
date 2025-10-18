package in.ps.bankapp.Test;

import java.util.ArrayList;
import java.util.Scanner;

import in.ps.bankapp.dao.AccountDAO;
import in.ps.bankapp.dao.AccountDAOImp;
import in.ps.bankapp.dao.CustomerDAO;
import in.ps.bankapp.dao.CustomerDAOImp;
import in.ps.bankapp.dao.TransactionDAO;
import in.ps.bankapp.dao.TransactionDAOImp;
import in.ps.bankapp.dto.Customer;

public class Admin {
	 static AccountDAO adao=new AccountDAOImp(); 
	 static CustomerDAO cdao=new CustomerDAOImp(); 
	 static TransactionDAO tdao=new TransactionDAOImp();
	 static Scanner sc=new Scanner(System.in);
	public static void admin(Customer c) {
		
		int choice=0;
		do {
			System.out.println("1. Approve Customer");
			System.out.println("2. Approve Account");
			System.out.println("3. View all Customers ");
			System.out.println("4. View all Accounts");
			System.out.println("5. View all Transactions");
			System.out.println("6. Block User/Delete Customer");
			System.out.println("7. Block Account");
			System.out.println("8. Delete Account");
			System.out.println("9. My Account");
			System.out.println("10. Back to main menu");
			
			choice=sc.nextInt();
			switch(choice) {
			
			case 1: Customer cu=Admin.customerInfo();
					System.out.println("1. Approve the account");
			        System.out.println("2. Reject the Account");
			        int i=0;
			        i=sc.nextInt();
			        String status=Admin.statusUpdate(i);
			        cu.setStatus(status);
			        boolean res=cdao.updateCustomer(cu);
			        if(res) {
			        	System.out.println("Status Update successful");
			        }
			        else {
			        	System.out.println("Failed to update status");
			        }
			break;
			
			case 2: 
			break;
			}
			
			
		}while(choice!=10);
	}
	
	
	public static Customer customerInfo() {
		ArrayList<Customer> customers=cdao.getCustomer();
		for(Customer c:customers) {
			System.out.println("Customer ID:"+c.getCid());
			System.out.println("Customer First Name:"+c.getFirst_name());
			System.out.println("Status : "+c.getStatus());
		}
		
		System.out.println("Enter the ID:");
		int cid=sc.nextInt();
		Customer c=cdao.getCustomer(cid);
		return c;
	}
	
	public static String statusUpdate(int choice) {
		String status=null;
		if(choice==1) {
			status="Active";
			System.out.println("Status approved");
		}
		else if(choice==2) {
			status="Inactive";
			System.out.println("Status rejected");
		}
		else {
			System.out.println("Invalid choice!");
			status="Pending";
		}
		return status;
	}
}
