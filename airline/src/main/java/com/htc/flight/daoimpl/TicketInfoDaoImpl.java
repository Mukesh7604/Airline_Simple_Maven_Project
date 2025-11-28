package com.htc.flight.daoimpl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.htc.flight.dao.FlightDao;
import com.htc.flight.dao.FlightDetailsDao;
import com.htc.flight.dao.PassengersDao;
import com.htc.flight.dao.TicketInfoDao;
import com.htc.flight.model.Flight;
import com.htc.flight.model.FlightDetails;
import com.htc.flight.model.Passengers;
import com.htc.flight.model.TicketInfo;
import com.htc.flight.util.DButil;
import com.htc.flight.util.Status;

public class TicketInfoDaoImpl implements TicketInfoDao {
	Logger logger = Logger.getLogger(TicketInfoDaoImpl.class.toString());

	FlightDao flightDao=new FlightDaoImpl();
	FlightDetailsDao flightDetailsDao=new FlightDetailsDaoimpl();
	PassengersDao passengersDao=new PassengersDaoImpl();
	@Override
	public boolean addTicketInfo(TicketInfo ticketInfo) {
		Connection conn = null;
        PreparedStatement stmt = null;
        boolean flag=false;
        
        try {
            conn = DButil.getConnection();
            String query = DButil.BOOKTICKET;
            stmt = conn.prepareStatement(query);
            stmt.setString(1, ticketInfo.getPassengers().getProfileId());
            stmt.setString(2,ticketInfo.getFlight().getFlightId());
            stmt.setDate(3, Date.valueOf(ticketInfo.getFlightDetails().getFlightDepartureDate()) );
            stmt.setString(4, ticketInfo.getStatus().toString());
           
            
            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
            	
                flag=true;
                return flag;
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
		return flag;
	}

	@Override
	public boolean deleteTicket(String id) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateTicket(TicketInfo ticketInfo) {
		Connection conn=null;
		PreparedStatement stmt=null;
		boolean flag=false;
		
		conn=DButil.getConnection();
		String query=DButil.UPDATETICKETSBYID;	
		try {
		stmt=conn.prepareStatement(query);
        stmt.setString(1,ticketInfo.getStatus().toString());
        stmt.setInt(2, ticketInfo.getTicketId());
        
        
        int rowUpdated=stmt.executeUpdate();
        if(rowUpdated>0)
        {
        	flag=true;
        	return flag;
        } else {
        	logger.info("Not found");
        	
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
		return flag;
	}

	@Override
	public TicketInfo getTicket(int id) {
		Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        TicketInfo ticketInfo=null;
        try {
            conn = DButil.getConnection();
            String query = DButil.FINDTICKETBYTICKETID;
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
        

            while (rs.next()) {
            	System.out.println("we have records to iterate");
            	int ticketId= rs.getInt("ticketId");
            	String profileId=rs.getString("profileId");
            	Passengers profile= passengersDao.getPassengerById(profileId);
            	String flightid=rs.getString("flightId");
            	Flight flight= flightDao.getFlightById(flightid);
            	LocalDate flightDepartureDate= rs.getDate("flightDepartureDate").toLocalDate();
            	FlightDetails flightDetails= flightDetailsDao.getFlightDetailsId(flight, flightDepartureDate);
            	String status=rs.getString("status");
                
				ticketInfo=new TicketInfo(ticketId, profile, flight, flightDetails, Status.valueOf(status));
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
		return ticketInfo;
	}

	@Override
	public List<TicketInfo> getAllTicketInfo() {
		logger.info("getting All TicketInfo");
		List<TicketInfo> ticketList=new ArrayList<TicketInfo>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {
			conn = DButil.getConnection();			
			stmt = conn.prepareStatement(DButil.GETALLTICKET);			
			rs = stmt.executeQuery();

			while (rs.next()) {
				int ticketid= rs.getInt("ticketId");
                String profileid= rs.getString("profileId");
                Passengers pt=passengersDao.getPassengerById(profileid);
                String flightid= rs.getString("flightId");
                Flight ft=flightDao.getFlightById(flightid);
                LocalDate flightDepartureDate=rs.getDate("flightDepartureDate").toLocalDate();
                FlightDetails tfd =flightDetailsDao.getFlightDetailsId(ft, flightDepartureDate);
                String status= rs.getString("status");
                ticketList.add(new TicketInfo(ticketid,pt,ft,tfd,Status.valueOf(status)));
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
				return ticketList;
	}

	@Override
	public List<TicketInfo> getAllTicketInfo(String passengersid) {
		List<TicketInfo> ticketList=new ArrayList<TicketInfo>();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		

		try {
			conn = DButil.getConnection();			
			stmt = conn.prepareStatement(DButil.FINDTICKETBYPASSENGERSID);		
			stmt.setString(1, passengersid);
			rs = stmt.executeQuery();

			//ticketId, profileId, flightId, flightDepartureDate, status
			while (rs.next()) {
				int ticketid= rs.getInt("ticketId");
                String profileid= rs.getString("profileId");
                Passengers pt=passengersDao.getPassengerById(profileid);
                String flightid= rs.getString("flightId");
                Flight ft=flightDao.getFlightById(flightid);
                LocalDate flightDepartureDate=rs.getDate("flightDepartureDate").toLocalDate();
                FlightDetails tfd =flightDetailsDao.getFlightDetailsId(ft, flightDepartureDate);
                String status= rs.getString("status");
                ticketList.add(new TicketInfo(ticketid,pt,ft,tfd,Status.valueOf(status)));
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
				return ticketList;
	}

}
