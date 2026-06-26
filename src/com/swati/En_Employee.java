package com.swati;

class Employee1
{
    private String name;
	private int sal;
	private int id;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getsal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
}

public class En_Employee {
	public static void main(String[]args) {

		Employee1 e = new Employee1();
	e.setName("swati");
	e.setSal(10000000);
	e.setId(32);
	
	System.out.println(e.getName());
	System.out.println(e.getsal());
	System.out.println(e.getId());
  }
}