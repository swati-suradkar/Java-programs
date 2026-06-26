package com.swati;

//run time polymorphism
//method overrididng
class Women
{
	public void work() 
	{
		System.out.println("Women is working");
	}
}
class Teacher extends Women{
public void work() 
   {
	System.out.println("Teacher is teaching");
   }

}
public class Polymorphism2 
{
	public static void main (String[]args)
	{
			Women w =  new Women();
	     	w.work();
	}
}


