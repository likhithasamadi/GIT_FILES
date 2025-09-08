package dao;

import dto.School;

public interface SchoolDAO {
	public abstract boolean insertSchool(School school);
	public abstract boolean updateSchool(School school);
	public abstract boolean deleteSchool(String regdNo);
	public abstract School findSchool(String regdNo);
}//interface
