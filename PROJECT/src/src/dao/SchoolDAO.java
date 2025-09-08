package dao;

import java.util.ArrayList;

import dto.School;

public interface SchoolDAO {
	public abstract boolean insertSchool(School school);
	public abstract boolean updateSchool(School school);
	public abstract boolean deleteSchool(String regdNo);
	public abstract School findSchool(String regdNo);
	public abstract String getMaximumRegdNo();
	public abstract ArrayList getAllRegdNos();
}//interface
