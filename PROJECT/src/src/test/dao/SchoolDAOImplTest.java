package test.dao;

import dao.SchoolDAO;
import dao.SchoolDAOImpl;
import dto.Address;
import dto.School;

public class SchoolDAOImplTest {

	//Test with correct data
	public static void insertSchoolTest1(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"admin@vits.com");
		School school = new School("REGD0001", "VITS", "RUNNING", address);
	
		flag = schoolDao.insertSchool(school);
		
		if(flag){
			p("Insert School : Test1 passed!!");
		}else{
			p("Insert School : Test1 failed!!");
		}//else
	}//insertSchoolTest1()
	
	//Test with duplicated primary key
	public static void insertSchoolTest2(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"admin@vits.com");
		School school = new School("REGD0001", "VITS", "RUNNING", address);
	
		flag = schoolDao.insertSchool(school);
		
		if(flag){
			p("Insert School : Test2 failed!!");
		}else{
			p("Insert School : Test2 passed!!");
		}//else
	}//insertSchoolTest2()
	
	//Test with bad data for School Registered number
	public static void insertSchoolTest3(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"admin@vits.com");
		School school = new School("REGD02", "VITS", "RUNNING", address);
	
		flag = schoolDao.insertSchool(school);
		
		if(!flag){
			p("Insert School : Test3 passed!!");
		}else{
			p("Insert School : Test3 failed!!");
		}//else
	}//insertSchoolTest3()
	
	//Test with non-duplicated record
	public static void insertSchoolTest4(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"admin@vits.com");
		School school = new School("REGD0002", "VITS", "RUNNING", address);
	
		flag = schoolDao.insertSchool(school);
		
		if(flag){
			p("Insert School : Test4 passed!!");
		}else{
			p("Insert School : Test4 failed!!");
		}//else
	}//insertSchoolTest4()
	
	
	//Test for record update with good data
	public static void updateSchoolTest1(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"administrator@vits.com");
		School school = new School("REGD0002", "VITS", "CLOSED", address);
	
		flag = schoolDao.updateSchool(school);
		
		if(flag){
			p("Update School : Test5 passed!!");
		}else{
			p("Update School : Test5 failed!!");
		}//else
	}//updateSchoolTest1()
	
	//Test for record update with bad data
	public static void updateSchoolTest2(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		boolean flag = false;
		
		Address address = new Address("HNO1",
				"STREET1", "AREA1", "CITY1", "111111", "+911111111111",
				"administrator@vits.com");
		School school = new School("REGD0002", "VITS", "UNKNOWN", address);
	
		flag = schoolDao.updateSchool(school);
		
		if(flag){
			p("Update School : Test6 passed!!");
		}else{
			p("Update School : Test6 failed!!");
		}//else
	}//updateSchoolTest2()
	
	//Test for record delete with good data
	public static void deleteSchoolTest1(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		String regdNo = "REGD0002";
		
		boolean flag = false;
		flag = schoolDao.deleteSchool(regdNo);
		
		if(flag){
			p("Delete School : Test7 passed!!");
		}else{
			p("Delete School : Test7 failed!!");
		}//else
	}//deleteSchoolTest1()
	
	//Test for record delete with non-existing school : good data
	public static void deleteSchoolTest2(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		String regdNo = "REGD0004";
		
		boolean flag = false;
		flag = schoolDao.deleteSchool(regdNo);
		
		if(flag){
			p("Delete School : Test8 passed!!");
		}else{
			p("Delete School : Test8 failed!!");
		}//else
	}//deleteSchoolTest2()
	
	//Test for record delete with bad data
	public static void deleteSchoolTest3(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		String regdNo = null;
		
		boolean flag = false;
		flag = schoolDao.deleteSchool(regdNo);
		
		if(!flag){
			p("Delete School : Test9 passed!!");
		}else{
			p("Delete School : Test9 failed!!");
		}//else
	}//deleteSchoolTest3()
	
	
	public static void getMaximumRegdNoTest(){
		SchoolDAO schoolDao = new SchoolDAOImpl();
		String regdNo = schoolDao.getMaximumRegdNo();
		if(regdNo==null){
			p("Get Maximum Registered Number : Falied" );
		}else{
			p("Get Maximum Registered Number : Passed : " + regdNo );
		}//else
	}//getMaximumRegdNoTest()
	
	
	public static void main(String[] args) {
		
		/*
		p("\n\nRunning test case 1.....");
		SchoolDAOImplTest.insertSchoolTest1();
		
		p("\n\nRunning test case 2.....");
		SchoolDAOImplTest.insertSchoolTest2();
		
		p("\n\nRunning test case 3.....");
		SchoolDAOImplTest.insertSchoolTest3();
		
		p("\n\nRunning test case 4.....");
		SchoolDAOImplTest.insertSchoolTest4();
		
		p("\n\nRunning test case 5.....");
		SchoolDAOImplTest.updateSchoolTest1();
		
		p("\n\nRunning test case 6.....");
		SchoolDAOImplTest.updateSchoolTest2();
		
		p("\n\nRunning test case 7.....");
		SchoolDAOImplTest.deleteSchoolTest1();
		
		p("\n\nRunning test case 8.....");
		SchoolDAOImplTest.deleteSchoolTest2();
		
		p("\n\nRunning test case 9.....");
		SchoolDAOImplTest.deleteSchoolTest3();		
		*/
		
		SchoolDAOImplTest.getMaximumRegdNoTest();
		
		p("\n\nDone!!");
	}//main()
	
	private static void p(String s){
		System.out.println(s);
	}//p()
}//class
