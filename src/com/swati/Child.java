package com.swati;
//single inheritance
class Dad
   {
	public void House()
	{
		System.out.println("1CR");
	}
	public void car() {
	System.out.println("Skoda Octavia");
	}

   }

public class Child extends Dad {
	
	public static void main(String[] args) 
	{
		Child Akshay = new Child();
		Akshay.House();
		Akshay.car();
	}
}
