/**
 * 
 */
package com.Basics;

import java.util.HashSet;

/**
 * 
 */
public class Sets {
	
	//creating and checking the overriden object class methods
	public static void executionSet() {
		HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(3);
		hs.add(5);
		hs.add(1);
		hs.add(5);
		hs.add(-3);
		
		HashSet<Integer> hs1=new HashSet<Integer>();
		hs1.add(3);
		hs1.add(5);
		hs1.add(1);
		hs1.add(5);
		hs1.add(-3);
		
		System.out.println(hs1);
		System.out.println(hs);
		
		System.out.println(hs1.equals(hs));
		System.out.println(hs1.hashCode());
		System.out.println(hs.hashCode());
	}
	
	//creating generic object to check data of different type of data
	public static void executioHeterogeneousSet() {
		HashSet hs1=new HashSet();
		hs1.add(3);
		hs1.add(5);
		hs1.add(1);
		hs1.add(5);
		hs1.add(3.55);
		
		System.out.println(hs1);
	}
	
	//checking if this ds can keep null and duplicates
	public static void executioNullAndDuplicateCheck() {

		HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(3);
		hs.add(3);
		hs.add(1);
		hs.add(null);
		//no duplicates
		System.out.println("Set: "+hs);
	}
}
