package com.swati;

import java.util.TreeMap;

public class TreeMap1 {
	public static void main(String[]args) {
		TreeMap<Integer, String> students = new TreeMap <Integer, String>();
		
		students.put(103, "swati");
		students.put(102, "mariya");
		students.put(101, "shrutika");
		students.put(104, "rutika");
		students.put(106, "vaishnavi");
		students.put(105, "mayuri");

		
		System.out.println(students);
		
	}

}
