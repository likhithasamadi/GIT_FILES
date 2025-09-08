package utils;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionManager {
	private static Class cls = null;
	private static Driver driver = null;
	private static Connection con = null;
	
	private static String driverClassName = "oracle.jdbc.driver.OracleDriver"; 
	private static String connectionUrl = "jdbc:oracle:thin:@127.0.0.1:1521:XE";
	private static String userName = "scott";
	private static String password = "tiger";
	
	static{
		try{
			//Load the driver class
			cls = Class.forName(driverClassName);
			p("\nDriver class loaded successfully!!");
			
			//Create driver object
			driver = (Driver) cls.newInstance();
			p("Driver object created successfully!!");
			
			//Register the driver object with DriverManager class.
			DriverManager.registerDriver(driver);
			p("Driver registered with DriverManager successfully!!");
		}catch (ClassNotFoundException cnfe) {
			p("ERROR : " + cnfe.toString());
		} catch(IllegalAccessException iae){
			p("ERROR : " + iae.toString());
		} catch(InstantiationException ie){
			p("ERROR : " + ie.toString());
		} catch (SQLException sqle) {
			p("ERROR : " + sqle.toString());
		} //catch
	}//static
	
	//Singleton method : Singleton design pattern
	public static Connection getConnection(){
		p("\nConnectionManager : getConnection() : Begins...");		
		try {				
			if(driver==null){
				return null;
			}//if
			
			if( (driver!=null) && ((con!=null) && (!con.isClosed()))){
				return con;
			}//if
			
			if((driver!=null) && ((con==null) || (con.isClosed()))){
				//Create a connection
				con = DriverManager.getConnection(connectionUrl, userName, password);
				p("Connection established successfully!!");
			}//if			
		} catch (SQLException sqle) {
			p("ERROR : " + sqle.toString());
		} //catch
		
		return con;
	}//getConnection()
		
	public static void closeConnection(){	
		p("\nConnectionManager : closeConnection() : Begins...");
		//Close connection
		try{
			if(con!=null){
				con.close();
				p("Connection closed successfully!!");
			}//if
		} catch (SQLException sqle) {
			p("ERROR : " + sqle.toString());
		} //catch
	}//closeConnection()
	
	
	public static Statement getStatment(){
		Statement st = null;
		p("\nConnectionManager : getStatment() : Begins...");
		try{
			if((con!=null) && (!(con.isClosed()))){
				st = con.createStatement();
			}//if
		}catch(SQLException sqle){
			p("ERROR : " + sqle.toString());
		}//catch
		return st;
	}//getStatment()
	
	public static PreparedStatement getPreparedStatment(String sql){
		PreparedStatement pst = null;
		p("\nConnectionManager : getPreparedStatment() : Begins...");
		try{
			if((con!=null) && (!(con.isClosed()))){
				pst = con.prepareStatement(sql);
			}//if
		}catch(SQLException sqle){
			p("ERROR : " + sqle.toString());
		}//catch
		return pst;
	}//getStatment()
	
	
	public static boolean executeUpdate(Statement st, String sql){
		if(st==null){
			return false;
		}//if
		
		try{
			st.executeUpdate(sql);
			return true;
		}catch(SQLException sqle){
			p("ERROR : " + sqle.toString());
			return false;
		}//catch
	}//executeUpdate()
	
	
	public static void closeStatement(Statement st){	
		p("\nConnectionManager : closeStatement() : Begins...");
		//Close connection
		try{
			if(st!=null){
				st.close();
				p("Statement closed successfully!!");
			}//if
		} catch (SQLException sqle) {
			p("ERROR : " + sqle.toString());
		} //catch
	}//closeStatement()
	
	public static void closeResultSet(ResultSet rs){	
		p("\nConnectionManager : closeResultSet() : Begins...");
		//Close connection
		try{
			if(rs!=null){
				rs.close();
				p("ResultSet closed successfully!!");
			}//if
		} catch (SQLException sqle) {
			p("ERROR : " + sqle.toString());
		} //catch
	}//closeResultSet()
	
	public static void p(String s){
		System.out.println(s);
	}//p()
	

}//class
