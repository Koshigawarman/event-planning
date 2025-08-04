package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//import Model.ServiceModel;
import model.Staff;
import utils.DbConnection;


public class StaffDA {
	
	private static Connection conn;
	
    private static PreparedStatement preparedStatement;
    
    public void addStaff(Staff staff) throws SQLException, ClassNotFoundException {
    	
        try {
            conn = DbConnection.getConnection();
          
            String sql = "INSERT INTO staff (staffName, staffRole, staffEmail, staffPhone) VALUES (?, ?, ?, ?)";
            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1, staff.getStaffName());
            preparedStatement.setString(2, staff.getStaffRole());
            preparedStatement.setString(3, staff.getStaffEmail());
            preparedStatement.setString(4, staff.getStaffPhone());
            
            preparedStatement.execute();
            System.out.println("Data Inserted Successfully!");

        } catch (ClassNotFoundException e) {
        	
            e.printStackTrace();
        } catch (SQLException throwables) {
        	
            throwables.printStackTrace();
        }
    }
    
    public List<Staff> ViewStaff() throws SQLException {
    	
        List<Staff> list = new ArrayList<>();
        
        try {
        	
            conn = DbConnection.getConnection();
            String sql = "SELECT staffId, staffName, staffRole, staffEmail, staffPhone FROM event_planning.staff";
            preparedStatement = conn.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
            	
                int staffId = resultSet.getInt("staffId");
                String staffName = resultSet.getString("staffName");
                String staffRole = resultSet.getString("staffRole");
                String staffEmail = resultSet.getString("staffEmail");
                String staffPhone = resultSet.getString("staffPhone");

                Staff staff = new Staff();
                staff.setStaffId(staffId);
                staff.setStaffName(staffName);
                staff.setStaffRole(staffRole);
                staff.setStaffEmail(staffEmail);
                staff.setStaffPhone(staffPhone);

                list.add(staff);
            }
        } catch (ClassNotFoundException e) {
        	
            e.printStackTrace();
        } finally {
        	
            if (preparedStatement != null) {
            	
                preparedStatement.close();
            }
            if (conn != null) {
            	
                conn.close();
            }
        }
        
        return list;
    }
	  
	  
	
	
    public boolean deleteStaff(int staffId) throws SQLException {
    	
    	Staff staff = null;
    	boolean rowDeleted = false;
    	
        try {
        	
            conn = DbConnection.getConnection();
            PreparedStatement statement = conn.prepareStatement("DELETE FROM event_planning.staff WHERE staffId = ?");
            
            System.out.println(statement);
            
            statement.setInt(1, staffId);
            rowDeleted = statement.executeUpdate() > 0; // return number of rows deleted
        }
        catch (SQLException | ClassNotFoundException e) {
        	
            printSQLException((SQLException) e);
        }
        return rowDeleted;
    }

    private void printSQLException(SQLException e) {
       
    }
	
    
    
    public Staff selectRecord(int staffId) {
    	
        Staff staff = null;
        try {
        	
            conn = DbConnection.getConnection();
            PreparedStatement preparedStatement = conn.prepareStatement("SELECT staffId, staffName, staffRole, staffEmail, staffPhone FROM event_planning.staff WHERE staffId = ?");
            preparedStatement.setInt(1, staffId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
            	
            	String staffName = resultSet.getString("staffName");
                String staffRole = resultSet.getString("staffRole");
                String staffEmail = resultSet.getString("staffEmail");
                String staffPhone = resultSet.getString("staffPhone");

                staff = new Staff();
                staff.setStaffId(staffId);
                staff.setStaffName(staffName);
                staff.setStaffRole(staffRole);
                staff.setStaffEmail(staffEmail);
                staff.setStaffPhone(staffPhone);
            }

        } catch (SQLException | ClassNotFoundException e) {
        	
            e.printStackTrace();
        }
        
        return staff;
    }
    
    public boolean updateStaff(Staff staffModel) throws SQLException {
        boolean rowUpdated = false;
        Connection conn = null;
        PreparedStatement statement = null;
        
        try {
            conn = DbConnection.getConnection();
            statement = conn.prepareStatement("UPDATE event_planning.staff SET staffName = ?, staffRole = ?, staffEmail = ?, staffPhone = ? WHERE staffId = ?");

            statement.setString(1, staffModel.getStaffName());
            statement.setString(2, staffModel.getStaffRole());
            statement.setString(3, staffModel.getStaffEmail());
            statement.setString(4, staffModel.getStaffPhone());
            statement.setInt(5, staffModel.getStaffId()); // Assuming staffId is an integer

            rowUpdated = statement.executeUpdate() > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            // Close PreparedStatement and Connection in a finally block
            if (statement != null) {
                statement.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return rowUpdated;
    }


    /*public boolean updateStaff(Staff staffModel) throws SQLException {
        boolean rowUpdated = false;
        try {
            conn = DbConnection.getConnection();
            PreparedStatement statement = conn.prepareStatement("UPDATE event_planning.staff SET staffName = ?, staffRole = ?, staffEmail = ?, staffPhone = ? WHERE staffId = ?");

            statement.setString(1, staffModel.getStaffName());
            statement.setString(2, staffModel.getStaffRole());
            statement.setString(3, staffModel.getStaffEmail());
            statement.setString(4, staffModel.getStaffPhone()); // Assuming this is the subtitleId

            rowUpdated = statement.executeUpdate() > 0; // return number of rows updated
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return rowUpdated;
    }*/
    
    /*public boolean updateStaff(Staff staffModel) throws SQLException {
    	
        boolean rowUpdated = false;
        
        try {
        	
            conn = DbConnection.getConnection();
            PreparedStatement statement = conn.prepareStatement("UPDATE event_planning.staff SET staffName = ?, staffRole = ?, staffEmail = ?, staffPhone = ? WHERE staffId = ?");

            statement.setString(1, staffModel.getStaffName());
            statement.setString(2, staffModel.getStaffRole());
            statement.setString(3, staffModel.getStaffEmail());
            statement.setString(4, staffModel.getStaffPhone());

            rowUpdated = statement.executeUpdate() > 0; // return number of rows updated
            
        }
        catch (SQLException | ClassNotFoundException e) {
        	
            e.printStackTrace();
        }
        
        return rowUpdated;
    }*/
}
