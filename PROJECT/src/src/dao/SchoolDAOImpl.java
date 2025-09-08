package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;

import utils.ConnectionManager;
import dto.Address;
import dto.School;

public class SchoolDAOImpl implements SchoolDAO{

	public boolean insertSchool(School school) {
		PreparedStatement pst = null;
		Address address = null;
		
		if(school==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : School passed is null.");
			return false;
		}//if
		
		address= school.getSchoolAddress();
		if(address==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : Address received is null.");
			return false;
		}//if		
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : Unable to get a connection.");
			return false;
		}//if
		
		String iSql = "insert into SCHOOL(RegdNo, SchoolName, Status, Hno, Street," 
			+ " Area, City, Pincode, PhoneNo, Email, Logo)" 
			+ " values(? ,? , ?, ?, ?, ?, ?, ?, ?, ?, ?)"; 
		
		pst = ConnectionManager.getPreparedStatment(iSql);
		if(pst==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : Unable to get a prepared statement.");
			return false;
		}//if
		
		try{
			pst.setString(1, school.getRegdNo());
			pst.setString(2, school.getSchoolName());
			pst.setString(3, school.getStatus());
			pst.setString(4, address.getHno());
			pst.setString(5, address.getStreet());
			pst.setString(6, address.getArea());
			pst.setString(7, address.getCity());
			pst.setString(8, address.getPincode());
			pst.setString(9, address.getPhoneNo());
			pst.setString(10, address.getEmail());
			pst.setNull(11, Types.NULL);
			
			pst.executeUpdate();
			p("\nSchoolDAOImpl : insertSchool() : INFO : Insertion successful!!");
			return true;
		}catch(SQLException sqle){
			p("\nSchoolDAOImpl : insertSchool() : DEBUG : Insertion failed!!");
			p("SchoolDAOImpl : insertSchool() : DEBUG : " + sqle.toString());
			return false;
		}finally{
			ConnectionManager.closeStatement(pst);
		}//finally
	}//insetSchool()

	public boolean updateSchool(School school) {
		PreparedStatement pst = null;
		Address address = null;
		
		if(school==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : School passed is null.");
			return false;
		}//if
		
		address= school.getSchoolAddress();
		if(address==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : Address received is null.");
			return false;
		}//if		
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : insertSchool() : ERROR : Unable to get a connection.");
			return false;
		}//if
		
		String uSql = "update School set SchoolName = ?, Status = ?, Hno = ?," 
			+ " Street = ? , Area = ? , City = ?, Pincode = ?, PhoneNo = ? , " 
			+"Email = ? , Logo = ? where regdno = ?"; 
		
		pst = ConnectionManager.getPreparedStatment(uSql);
		if(pst==null){
			p("\nSchoolDAOImpl : updateSchool() : ERROR : Unable to get a prepared statement.");
			return false;
		}//if
		
		try{
			pst.setString(1, school.getSchoolName());
			pst.setString(2, school.getStatus());
			pst.setString(3, address.getHno());
			pst.setString(4, address.getStreet());
			pst.setString(5, address.getArea());
			pst.setString(6, address.getCity());
			pst.setString(7, address.getPincode());
			pst.setString(8, address.getPhoneNo());
			pst.setString(9, address.getEmail());
			pst.setNull(10, Types.NULL);
			pst.setString(11, school.getRegdNo());
			
			pst.executeUpdate();
			p("\nSchoolDAOImpl : updateSchool() : INFO : Update successful!!");
			return true;
		}catch(SQLException sqle){
			p("\nSchoolDAOImpl : updateSchool() : INFO : Update failed!!");
			return false;
		}finally{
			ConnectionManager.closeStatement(pst);
		}//finally
		
	}//updateSchool()

	public boolean deleteSchool(String regdNo) {
		PreparedStatement pst = null;
		
		if(regdNo==null){
			p("\nSchoolDAOImpl : deleteSchool() : ERROR : Registered Number passed is null.");
			return false;
		}//if
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : deleteSchool() : ERROR : Unable to get a connection.");
			return false;
		}//if
		
		String dSql = "delete from school where regdno = ?"; 
		
		pst = ConnectionManager.getPreparedStatment(dSql);
		if(pst==null){
			p("\nSchoolDAOImpl : deleteSchool() : ERROR : Unable to get a prepared statement.");
			return false;
		}//if
		
		try{
			pst.setString(1, regdNo);
			pst.executeUpdate();
			p("\nSchoolDAOImpl : deleteSchool() : INFO : Delete successful!!");
			return true;
		}catch(SQLException sqle){
			p("\nSchoolDAOImpl : deleteSchool() : INFO : Delete failed!!");
			return false;
		}finally{
			ConnectionManager.closeStatement(pst);
		}//finally
	}//deletSchool()

	/**
	 * This method tries to retrieve a school record for the given
	 * regdNo and return that as a School object. If no such school is 
	 * found then returns null.
	 */
	public School findSchool(String regdNo) {
		PreparedStatement pst = null;
		ResultSet rs = null;
		School school = null;
		Address address = null;
		
		if(regdNo==null){
			p("\nSchoolDAOImpl : findSchool() : ERROR : Registered Number passed is null.");
			return null;
		}//if
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : findSchool() : ERROR : Unable to get a connection.");
			return null;
		}//if
		
		String sSql = "select SchoolName, Status, Hno, Street, Area, " 
			+ "City, Pincode, PhoneNo, Email, Logo from school where regdno = ?";
		
		
		pst = ConnectionManager.getPreparedStatment(sSql);
		if(pst==null){
			p("\nSchoolDAOImpl : findSchool() : ERROR : Unable to get a prepared statement.");
			return null;
		}//if
		
		try{
			pst.setString(1, regdNo);
			rs = pst.executeQuery();
			if(rs.next()){
				school = new School();
				address = new Address();
				school.setRegdNo(regdNo);
				school.setSchoolName(rs.getString(1));
				school.setStatus(rs.getString(2));
				address.setHno(rs.getString(3));
				address.setStreet(rs.getString(4));
				address.setArea(rs.getString(5));
				address.setCity(rs.getString(6));
				address.setPincode(rs.getString(7));
				address.setPhoneNo(rs.getString(8));
				address.setEmail(rs.getString(9));
				//address.setLogo(null);
				
				school.setSchoolAddress(address);
								
			}//if
			return school;
		}catch(SQLException sqle){
			sqle.printStackTrace();
			p("\nSchoolDAOImpl : findSchool() : ERROR : Unable to retrieve teh school.");
			return null;
		}finally{
			ConnectionManager.closeResultSet(rs);
			ConnectionManager.closeStatement(pst);
		}//finally
	}//findSchool()
	
	
	public String getMaximumRegdNo() {
		Statement st = null;
		ResultSet rs = null;
		String regdNo = null;
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : getMaximumRegdNo() : ERROR : Unable to get a connection.");
			return null;
		}//if
		
		String sSql = "select max(regdno) from school";		
		
		st = ConnectionManager.getStatment();
		if(st==null){
			p("\nSchoolDAOImpl : getMaximumRegdNo() : ERROR : Unable to get a statement.");
			return null;
		}//if
		
		try{
			rs = st.executeQuery(sSql);
			if(rs.next()){
				regdNo = rs.getString(1);				
			}else{
				regdNo = "REGD0001";
			}
			return regdNo;
		}catch(SQLException sqle){
			p("\nSchoolDAOImpl : getMaximumRegdNo() : ERROR : Unable to retrieve maximum registed number.");
			return null;
		}finally{
			ConnectionManager.closeResultSet(rs);
			ConnectionManager.closeStatement(st);
		}//finally
	}//getMaximumRegdNo()
	
	public ArrayList getAllRegdNos(){
		Statement st = null;
		ResultSet rs = null;
		String regdNo = null;
		ArrayList listRegdNos = new ArrayList();
		
		Connection con = ConnectionManager.getConnection();
		if(con==null){
			p("\nSchoolDAOImpl : getAllRegdNos() : ERROR : Unable to get a connection.");
			return null;
		}//if
		
		String sSql = "select regdno from school";		
		
		st = ConnectionManager.getStatment();
		if(st==null){
			p("\nSchoolDAOImpl : getAllRegdNos() : ERROR : Unable to get a statement.");
			return null;
		}//if
		
		try{
			rs = st.executeQuery(sSql);
			while(rs.next()){
				regdNo = rs.getString(1);
				listRegdNos.add(regdNo);
			}//while()
			if(listRegdNos.size()>0){
				return listRegdNos;
			}else{
				return null;
			}//else
		}catch(SQLException sqle){
			p("\nSchoolDAOImpl : getAllRegdNos() : ERROR : Unable to retrieve registed numbers.");
			return null;
		}finally{
			ConnectionManager.closeResultSet(rs);
			ConnectionManager.closeStatement(st);
		}//finally
	}//getAllRegdNos()
	
	private static void p(String s){
		System.out.println(s);
	}
	
}//class
