package com.htc.flight.daoimpl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.logging.Logger;

import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.util.DButil;

public class FlightDetailsDaoimpl implements FlightDetailsDao {
	Logger logger = Logger.getLogger(FlightDetailsDaoimpl.class.toString());
	@Override
	public boolean addFlightDetails(FlightDetails flightDetails) {
		Connection conn = null;
        PreparedStatement stmt = null;
        boolean flag=false;
        
        try {
            conn = DButil.getConnection();
            String query = DButil.ADDFLIGHTDETAIL;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, flightDetails.getFlight().getFlightId());
            stmt.setDate(2,Date.valueOf((flightDetails.getFlightDepartureDate())));
            stmt.setDouble(3, flightDetails.getPrice());
            stmt.setInt(4, flightDetails.getAvailableSeats());
          
            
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
	public boolean deleteFlightDetails(String id,LocalDate date) {
		Connection conn = null;
	    PreparedStatement stmt = null;
	    boolean flag=false;

	    try {
	        conn = DButil.getConnection();
	        String query =DButil.DELETEFLIGHTDETAILS;
	        stmt = conn.prepareStatement(query);
	        stmt.setString(1, id);
	        stmt.setDate(2, Date.valueOf(date));

	        int rowsDeleted = stmt.executeUpdate();
	        if (rowsDeleted > 0) {
	        	logger.info("flight deleted successfully!");
	            flag=true;
	            return flag;
	        } else {
	        	logger.info("flight not found.");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
		return flag;
	}

	@Override
	public boolean updateFlightDetails(FlightDetails flightDetails) {
		Connection conn=null;
		PreparedStatement stmt=null;
		boolean flag=false;
		
		conn=DButil.getConnection();
		String query=DButil.UPDATEFLIGHTDETAILS;
		
		try {
		stmt=conn.prepareStatement(query);
        stmt.setInt(1,flightDetails.getAvailableSeats());
        stmt.setString(2, flightDetails.getFlight().getFlightId());
        stmt.setDate(3, Date.valueOf(flightDetails.getFlightDepartureDate()));
        
        
        int rowUpdated=stmt.executeUpdate();
        if(rowUpdated>0)
        {
        	flag=true;
        	return flag;
        } else {
        	logger.info("flight not found.");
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
	public FlightDetails getFlightDetailsId(Flight flight,LocalDate date) {
		
		Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        FlightDetails flightDetails=null;
        try {
            conn = DButil.getConnection();
            String query = DButil.SELECTFLIGHTDETAILBYIDDATE;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, flight.getFlightId());
            stmt.setDate(2, Date.valueOf(date));
            rs = stmt.executeQuery();
        

            while (rs.next()) {
            	System.out.println("we have records to iterate");
            	String flightId= rs.getString("flightId");
                LocalDate flightDepartureDate= rs.getDate("flightDepartureDate").toLocalDate();
                double price= rs.getDouble("price");
                int availableSeats=rs.getInt("availableSeats");
                
				flightDetails=new FlightDetails(flight, flightDepartureDate, price, availableSeats);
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
		return flightDetails;
	}

	@Override
	public List<FlightDetails> getAllFlightDetails() {
		// TODO Auto-generated method stub
		return null;
	}

}
