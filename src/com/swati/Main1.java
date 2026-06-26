package com.swati;

//run time polymorphism
//method overrididng
class Employee2
{
	public void work() 
	{
		System.out.println("Employee2 is working");
	}
}
class Developer extends Employee2{
public void work() 
   {
	System.out.println("Developer is writing code.");
   }

}
public class Main1 
{
	public static void main (String[]args)
	{
		Employee2 e =  new Developer();
	    e.work();
	}
}

