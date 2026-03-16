
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;


public class UserDAOImpl implements UserDAO {
	private static final String INSERT_USER="INSERT INTO user(userId,username,password,email,address,phoneNumber,role,lastLoginDate,createdDate)"+
			"values(?,?,?,?,?,?,?,?,?)";

	private static final String GET_USER_BY_ID="SELECT * FROM USER WHERE userId=?";
	private static final String UPDATE_USER_BY_ID="UPDATE user SET username=?,password=?, email=?, address=?, phoneNumber=?"+ "WHERE userId=?";
	private static final String DELETE_USER_BY_ID="DELETE from user WHERE userId=?";
	private static final String GETALL_USER="SELECT * from user";
	@Override
	public int addUser(User user) {

		int res=0;

		try (Connection connection=DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(INSERT_USER);){


			pstmt.setInt(1, user.getUserId());
			pstmt.setString(2, user.getUsername());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, user.getEmail());
			pstmt.setString(5, user.getAddress());
			pstmt.setString(6, user.getPhoneNumber());
			pstmt.setString(7, user.getRole());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));


			res=pstmt.executeUpdate();










		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}


	@Override
	public User getUser(int userId) {
		User user=null;

		try( Connection connection =DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(GET_USER_BY_ID);){

			pstmt.setInt(1, userId);
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int userid=res.getInt("userId");
				String username=res.getString("username");
						String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String phoneNumber =res.getString("phoneNumber");
				String role =res.getString("role");
				Timestamp lastLoginDate=res.getTimestamp("lastLOginDate");
				Timestamp createdDate=res.getTimestamp("createdDate");
				
				 user=new User(userId,username, password, email, address, phoneNumber,
						 role, lastLoginDate, createdDate);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



		return user;


	}

	@Override
	public void updateUser(User user) {
		try( Connection connection =DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(UPDATE_USER_BY_ID);){
			
			pstmt.setString(1, user.getUsername());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setInt(6, user.getUserId());
		 int res=pstmt.executeUpdate();
		 System.out.println(res);
			
			
			
			
			
			

			
			
			

			

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deleteUser(int userId) {
		
		try(Connection connection=DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(DELETE_USER_BY_ID);
				){
			
			pstmt.setInt(1, userId);
			int res=pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				

		
		

	}

	@Override
	public List<User> getAllUsers() {
		List<User> listofusers=new ArrayList<User>();
	
		try(Connection connection=DBConnection.getConnection();
				PreparedStatement pstmt=connection.prepareStatement(GETALL_USER);
				){
			
			
			ResultSet res=pstmt.executeQuery();
			while(res.next()) {
				int userId=res.getInt("userId");
				String username=res.getString("username");
						String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String phoneNumber =res.getString("phoneNumber");
				String role =res.getString("role");
				Timestamp lastLoginDate=res.getTimestamp("lastLOginDate");
				Timestamp createdDate=res.getTimestamp("createdDate");
				
				User user=new User(userId,username, password, email, address, phoneNumber,
						 role, lastLoginDate, createdDate);
				 listofusers.add(user);
				 
				 
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		
		
		return listofusers;
		
		
		
		
		
		
		
		
		
		
		
	
	}

}
