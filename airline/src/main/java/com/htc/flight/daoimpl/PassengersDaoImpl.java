package com.htc.flight.daoimpl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.List;

import com.htc.flight.dao.PassengersDao;
import com.htc.flight.model.Flight;
import com.htc.flight.model.Passengers;
import com.htc.flight.util.DButil;

public class PassengersDaoImpl implements PassengersDao{

	@Override
	public boolean addPassenger(Passengers passengers) {
		Connection conn = null;
        PreparedStatement stmt = null;
        boolean flag=false;
        
        try {
            conn = DButil.getConnection();
            String query = DButil.REGISTERPASSENGERS;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, passengers.getProfileId());
            stmt.setString(2,passengers.getPassword());
            stmt.setString(3, passengers.getFirstName());
            stmt.setString(4, passengers.getLastName());
            stmt.setString(5,passengers.getAddress());
            stmt.setLong(6, passengers.getPhNo());
            stmt.setString(7, passengers.getEmailId());
          
            
            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
            	
                flag=true;
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
		return false;
	}
		

	@Override
	public boolean deletePassenger(String id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updatePassenger(Passengers passengers) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Passengers getPassengerById(String id) {
		Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Passengers passengers=null;
        try {
            conn = DButil.getConnection();
            String query = DButil.SELECTPASSENGERBYID;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, id);
            rs = stmt.executeQuery();
        

            while (rs.next()) {
            	System.out.println("we have records to iterate");
            	String profileId= rs.getString("profileId");
                String password= rs.getString("password");
                String firstName= rs.getString("firstName");
                String lastName=rs.getString("lastName");
                String address= rs.getString("address");
                long phNo = rs.getLong("phNo");
                String emailId = rs.getString("emailId");
                
				passengers=new Passengers(profileId, password, firstName, lastName, address, phNo, emailId);
            } 
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
		return passengers;
	}

	@Override
	public List<PassengersDao> getAllPassengers() {
		// TODO Auto-generated method stub
		return null;
	}

}
