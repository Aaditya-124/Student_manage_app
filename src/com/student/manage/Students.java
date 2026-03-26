package com.student.manage;

public class Students {
	
	private int studentsId;
	private String studentsName;
	private String studentsPhone;
	private String studentsCity;
	public Students(int studentsId, String studentsName, String studentsPhone, String studentsCity) {
		super();
		this.studentsId = studentsId;
		this.studentsName = studentsName;
		this.studentsPhone = studentsPhone;
		this.studentsCity = studentsCity;
	}
	public Students(String studentsName, String studentsPhone, String studentsCity) {
		super();
		this.studentsName = studentsName;
		this.studentsPhone = studentsPhone;
		this.studentsCity = studentsCity;
	}
	public Students() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getStudentsId() {
		return studentsId;
	}
	public void setStudentsId(int studentsId) {
		this.studentsId = studentsId;
	}
	public String getStudentsName() {
		return studentsName;
	}
	public void setStudentsName(String studentsName) {
		this.studentsName = studentsName;
	}
	public String getStudentsPhone() {
		return studentsPhone;
	}
	public void setStudentsPhone(String studentsPhone) {
		this.studentsPhone = studentsPhone;
	}
	public String getStudentsCity() {
		return studentsCity;
	}
	public void setStudentsCity(String studentsCity) {
		this.studentsCity = studentsCity;
	}
	@Override
	public String toString() {
		return "Students [studentsId=" + studentsId + ", studentsName=" + studentsName + ", studentsPhone="
				+ studentsPhone + ", studentsCity=" + studentsCity + "]";
	}
	
	
	

}
