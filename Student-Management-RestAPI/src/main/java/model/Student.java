package model;

public class Student {
	 
	private int id;
	private String name;
	private String course;
	private String department;
	private String college;
	private String city;
	private int fees;
	
	public Student() {
	}
	
	public Student(int id,String name,String course,String department,String college,String city,int fees) {
		this.id=id;
		this.name=name;
		this.course=course;
		this.department=department;
		this.college=college;
		this.city=city;
		this.fees=fees;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
}
