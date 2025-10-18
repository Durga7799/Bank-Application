package in.ps.bankapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.ps.bankapp.Connection.Connect;
import in.ps.bankapp.dto.Account;


public class AccountDAOImp implements AccountDAO{
	
	private Connection con;
	
	public AccountDAOImp() {
		this.con = Connect.getCon();
	}

	@Override
	public boolean insertAccount(Account a) {
		String query = "insert into account values(0,?,?,?,?,sysdate(),?)";
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setLong(1, a.getAccount_number());
			ps.setInt(2, a.getCustomer_id());
			ps.setString(3, a.getAccount_type());
			ps.setDouble(4, a.getBalance());
			ps.setString(5, a.getStatus());
			i = ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean updateAccount(Account a) {
		String query = "update account set ACC_NO=?,CID=?,ACC_TYPE=?,BALANCE=?,status=?,where ACC_ID=?";
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setLong(1, a.getAccount_number());
			ps.setInt(2, a.getCustomer_id());
			ps.setString(3, a.getAccount_type());
			ps.setDouble(4, a.getBalance());
			ps.setString(5, a.getStatus());
			ps.setInt(6, a.getAccount_id());
			
			i = ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean deleteAccount(int acc_id) {
	
		String query = "delete from account acc_id=?";
		int i = 0;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, acc_id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}
		else {
			return false;
		}
	}

	@Override
	public Account getAccount(int acc_id) {
		String query = "select * from account where acc_id=?";
		Account a = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, acc_id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				a = new Account();
				a.setAccount_id(rs.getInt("ACC_ID"));
				a.setAccount_number(rs.getLong("ACC_NO"));
				a.setCustomer_id(rs.getInt("CID"));
				a.setAccount_type(rs.getString("ACC_TYPE"));
				a.setBalance(rs.getDouble("BALANCE"));
				a.setDate(rs.getString("DATE"));
				a.setStatus(rs.getString("status"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return a;
	}

	@Override
	public ArrayList<Account> getAccountByCustomerId(int cid) {
		String query = "select * from account where cid=?";
		ArrayList<Account> list = new ArrayList<>();
		Account a = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, cid);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				a = new Account();
				a.setAccount_id(rs.getInt("ACC_ID"));
				a.setAccount_number(rs.getLong("ACC_NO"));
				a.setCustomer_id(rs.getInt("CID"));
				a.setAccount_type(rs.getString("ACC_TYPE"));
				a.setBalance(rs.getDouble("BALANCE"));
				a.setDate(rs.getString("DATE"));
				a.setStatus(rs.getString("status"));
				list.add(a);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public ArrayList<Account> getAccount() {
		String query = "select * from account";
		ArrayList<Account> list = new ArrayList<>();
		Account a = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				a = new Account();
				a.setAccount_id(rs.getInt("ACC_ID"));
				a.setAccount_number(rs.getLong("ACC_NO"));
				a.setCustomer_id(rs.getInt("CID"));
				a.setAccount_type(rs.getString("ACC_TYPE"));
				a.setBalance(rs.getDouble("BALANCE"));
				a.setDate(rs.getString("DATE"));
				a.setStatus(rs.getString("status"));
				list.add(a);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
}
