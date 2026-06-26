package com.swati;
import java.util.LinkedList;
import java.util.Queue;

public class Queue1 
{
	public static void main(String[]args)
	{
		
		Queue<String> names = new LinkedList<String>();
		names.add("swati");
		names.add("rutika");
		names.add("vaishnavi");
		
		System.out.println(names.peek());
		System.out.println(names);	
		
	}

}
