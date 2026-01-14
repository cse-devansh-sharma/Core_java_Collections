/**
 * 
 */
package com.Basics;
import java.util.ArrayList;
import java.util.*;
/*
 */
public interface JavaApplication {
	public static void execution() {
		//ArrayLists
		System.out.println("ArrayList------------");
		ArrayLists.executionArrayList();
		ArrayLists.executioHeterogeneousList();
		ArrayLists.executioNullAndDuplicateCheck();
		System.out.println();
		
		//Queues
		System.out.println("Queues------------");
		Queues.executionQueue();
		Queues.executioHeterogeneousQueue();
		Queues.executioNullAndDuplicateCheck();
		System.out.println();
		
		//Sets
		System.out.println("Sets------------");
		Sets.executionSet();
		Sets.executioHeterogeneousSet();
		Sets.executioNullAndDuplicateCheck();
		System.out.println();
		
		//Maps
		System.out.println("Maps------------");
		Maps.executionHashMap();
		Maps.executioHeterogeneousHashMap();
		Maps.executioNullAndDuplicateCheck();
	}
}
