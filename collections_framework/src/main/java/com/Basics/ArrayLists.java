/**
 * 
 */
package com.Basics;

import java.util.ArrayList;

/**
 * 
 */
public class ArrayLists {
	
	//creating and checking the overridden object class methods
	public static void executionArrayList() {
		ArrayList<Integer> al1=new ArrayList<Integer>();
		al1.add(-2);
		al1.add(4);
		al1.add(-5);
		al1.add(43);
		System.out.println(al1);
		
		ArrayList<Integer> al3=new ArrayList<Integer>();
		al3.add(-2);
		al3.add(4);
		al3.add(-5);
		al3.add(43);
		
		System.out.println(al3);
		System.out.println(al1.equals(al3));
		System.out.println(al1.hashCode());
		System.out.println(al3.hashCode());
	}
	
	//creating generic object to check data of different type of data
	public static void executioHeterogeneousList() {
		ArrayList al=new ArrayList();
		al.add(3);
		al.add(5.5);
		al.add('c');
		al.add("Devansh");
		
		System.out.println(al);
	}
	
	//checking if this ds can keep null and duplicates
	public static void executioNullAndDuplicateCheck() {
		ArrayList<Integer> al3=new ArrayList<Integer>();
		al3.add(2);
		al3.add(2);
		al3.add(null);
		System.out.println("ArrayList: "+al3);
	}
	
	
}	
