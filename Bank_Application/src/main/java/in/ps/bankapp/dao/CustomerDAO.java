package in.ps.bankapp.dao;

import java.util.ArrayList;

import in.ps.bankapp.dto.Customer;

public interface CustomerDAO {
	
	public boolean insertCustomer(Customer c);
	public boolean updateCustomer(Customer c);
	public boolean deleteCustomer(int cid);
	public ArrayList<Customer> getCustomer();
	public Customer getCustomer(String mail);
	public Customer getCustomer(int cid);
	Customer getCustomer(String mail, int Password);

}
