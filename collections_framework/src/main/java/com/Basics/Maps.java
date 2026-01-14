/**
 * 
 */
package com.Basics;

import java.util.HashMap;

/**
 * 
 */
public class Maps {
	//creating and checking the overridden object class methods
	public static void executionHashMap() {
		HashMap<String,Integer> hm=new HashMap<String,Integer>();
		hm.put("Devansh", 1);
		hm.put("Tanu", 2);
		hm.put("Sooraj", 6);
		hm.put("Manu",4);
		
		HashMap<String,Integer> hm1=new HashMap<String,Integer>();
		hm1.put("Devansh", 1);
		hm1.put("Tanu", 2);
		hm1.put("Sooraj", 6);
		hm1.put("Manu",4);
		
		System.out.println(hm);
		System.out.println(hm1);
		
		System.out.println(hm.equals(hm1));
		System.out.println(hm.hashCode());
		System.out.println(hm1.hashCode());
	}
	
	//creating generic object to check data of different type of data
	public static void executioHeterogeneousHashMap() {
		HashMap hm=new HashMap();
		hm.put("Devansh", 76);
		hm.put("Tanu", 'c');
		hm.put("Sooraj", 6.5);
		hm.put("Manu","Devansh");
		System.out.println(hm);
	}
	
	//checking if this ds can keep null and duplicates
	public static void executioNullAndDuplicateCheck() {
		
		HashMap hm=new HashMap();
		hm.put(null, null);
		hm.put("Tanu", 5);
		hm.put("Devansh", 5);
		System.out.println("HashMap: "+hm);
	}
}
