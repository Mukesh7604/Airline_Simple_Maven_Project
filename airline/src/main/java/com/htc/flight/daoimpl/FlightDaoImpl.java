package com.htc.flight.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import com.htc.flight.dao.FlightDao;
import com.htc.flight.model.Flight;
import com.htc.flight.util.DButil;

public class FlightDaoImpl implements FlightDao {
	Logger logger = Logger.getLogger(FlightDaoImpl.class.toString());
	@Override
	public boolean addFlight(Flight flight) {
		logger.info("adding flight");
		Connection conn = null;
        PreparedStatement stmt = null;
        boolean flag=false;
        
        try {
            conn = DButil.getConnection();
            String query = DButil.CREATEFLIGHT;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, flight.getFlightId());
            stmt.setString(2,flight.getAirlineId());
            stmt.setString(3, flight.getAirlineName());
            stmt.setString(4, flight.getFromLocation());
            stmt.setString(5,flight.getToLocation());
            stmt.setTime(6, Time.valueOf(flight.getDepartureTime()));
            stmt.setTime(7, Time.valueOf(flight.getArivalTime()));
            stmt.setDouble(8,flight.getDuration());
            stmt.setInt(9, flight.getTotalSeats());
            
            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
            	
                flag=true;
                logger.info("flight added successfully!");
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
	public boolean deleteFlight(String id) {
		Connection conn = null;
	    PreparedStatement stmt = null;
	    boolean flag=false;

	    try {
	        conn = DButil.getConnection();
	        String query =DButil.DELETEFLIGHT;
	        stmt = conn.prepareStatement(query);
	        stmt.setString(1, id);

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
	public boolean updateFlight(Flight flight) {
		Connection conn=null;
		PreparedStatement stmt=null;
		boolean flag=false;
		
		conn=DButil.getConnection();
		String query=DButil.UPDATEFLIGHT;
		
		try {
		stmt=conn.prepareStatement(query);
        stmt.setString(1,flight.getAirlineId());
        stmt.setString(2, flight.getAirlineName());
        stmt.setString(3, flight.getFromLocation());
        stmt.setString(4,flight.getToLocation());
        stmt.setTime(5, Time.valueOf(flight.getDepartureTime()));
        stmt.setTime(6, Time.valueOf(flight.getArivalTime()));
        stmt.setDouble(7,flight.getDuration());
        stmt.setInt(8, flight.getTotalSeats());
        stmt.setString(9, flight.getFlightId());
        
        int rowUpdated=stmt.executeUpdate();
        if(rowUpdated>0)
        {
        	logger.info("Flight Updated Successfully");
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
	public Flight getFlightById(String id) {
		logger.info("getting flight by id");
		
		Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Flight flight=null;
        try {
            conn = DButil.getConnection();
            String query = DButil.SELECTBYFLIGHTID;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, id);
            rs = stmt.executeQuery();

            while (rs.next()) {
            	System.out.println("we have records to iterate");
            	String flightid= rs.getString("flightId");
                String airlineid= rs.getString("airlineId");
                String airlinename= rs.getString("airlineName");
                String fromlocation=rs.getString("fromLocation");
                String tolocation= rs.getString("toLocation");
                LocalTime departureTime = rs.getTime("departureTime").toLocalTime();
                LocalTime arrivalTime = rs.getTime("arrivalTime").toLocalTime();
                double duration=rs.getDouble("duration");
                int totalseats=rs.getInt("totalSeats");
                
				flight=new Flight(flightid,airlineid,airlinename,fromlocation,tolocation,departureTime,arrivalTime,duration,totalseats);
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
        
        
		return flight;
	}

	@Override
	public List<Flight> getAllFlight() {
		logger.info("getting All Flight");
		List<Flight> flightList=new ArrayList<Flight>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		Flight flight = null;
		//Map<Integer,User> userMap=new HashMap<Integer, User>();

		try {
			conn = DButil.getConnection();			
			stmt = conn.prepareStatement(DButil.SELECTFLIGHT);			
			rs = stmt.executeQuery();

			while (rs.next()) {
				String flightid= rs.getString("flightId");
                String airlineid= rs.getString("airlineId");
                String airlinename= rs.getString("airlineName");
                String fromlocation=rs.getString("fromLocation");
                String tolocation= rs.getString("toLocation");
                LocalTime departureTime = rs.getTime("departureTime").toLocalTime();
                LocalTime arrivalTime = rs.getTime("arrivalTime").toLocalTime();
                double duration=rs.getDouble("duration");
                int totalseats=rs.getInt("totalSeats");
                flightList.add(new Flight(flightid,airlineid,airlinename,fromlocation,tolocation,departureTime,arrivalTime,duration,totalseats));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
				return flightList;
	}
}
