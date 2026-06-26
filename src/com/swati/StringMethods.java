package com.swati;

public class StringMethods 
{
	
	private static String String2;
	private static String String1;
	private static Object s2;
	private static Object s1;

	public static void main(String[] args) {
		
		String text= "Hello java world";
		
		System.out.println("Original String : " + text );
		System.out.println("length : " + text.length());
		System.out.println("Uppercase:" + text.toUpperCase());
		System.out.println("Lowercase:" + text.toLowerCase());
		System.out.println("Chracter at index 4:"+ text.charAt(4));
		System.out.println("Contains java:" + text.contains("Java"));
		System.out.println("Starts with hello:" + text.startsWith("Hell0"));
		System.out.println("Ends with world:" + text.endsWith("world"));
		System.out.println("Index of java:" + text.indexOf("java"));
		System.out.println("Last index of 'o':" + text.indexOf("o"));
		System.out.println("Subsrting(6):" + text.substring(6));
		System.out.println("Subsrting(6,10):" + text.substring(6,10));

		 String1 = "java";
		 String2 = "java";
				
		
		System.out.println("equals:" +s1.equals(s2));
		
		System.out.println("Replace:" + text.replace("java", "python"));
		System.out.println("Is Empty:" + text.isEmpty());
		
		String spaces = "  Java  ";
		System.out.println("Trim:" + spaces.trim() + "'");
		
		String fruits = "Apple.Mango,Banana";
		String[]arr = fruits.split(",");
		
		System.out.println("Split Result:");
		for(String fruit : arr)
		{
			System.out.println(fruit);
		}
		
	   String joined = String.join("_", "Java", "Python", "C++");
	   System.out.println("Join:" + joined);
	   System.out.println("Repeat:" + "Hi".repeat(3));
		
	
	}

	}


