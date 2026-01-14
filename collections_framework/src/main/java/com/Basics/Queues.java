/**
 * 
 */
package com.Basics;

import java.util.PriorityQueue;

/**
 * 
 */
public class Queues {
	//creating and checking the overriden object class methods
	public static void executionQueue() {
		PriorityQueue<Double> pq1=new PriorityQueue<Double>();
		pq1.add(3.3);
		pq1.add(4.3);
		pq1.add(5.5);
		pq1.add(6.6);
		
		PriorityQueue<Double> pq3=new PriorityQueue<Double>();
		pq3.add(3.3);
		pq3.add(4.3);
		pq3.add(5.5);
		pq3.add(6.6);
		
		System.out.println(pq1);
		System.out.println(pq3);
		System.out.println(pq3.equals(pq1));
		System.out.println(pq3.hashCode());
		System.out.println(pq1.hashCode());
	}
	
	//creating generic object to check data of different type of data
	public static void executioHeterogeneousQueue() {
		//only single type allowed;
		PriorityQueue pq3=new PriorityQueue();
		pq3.add(3.3);
		pq3.add(4.3);
		//pq3.add(5);
		pq3.add(6.5);
		System.out.println(pq3);
	}
	
	//checking if this ds can keep null and duplicates
	public static void executioNullAndDuplicateCheck() {
		
		PriorityQueue<Integer> pq1=new PriorityQueue<Integer>();
		pq1.add(3);
		pq1.add(3);
		// Not allowed in priority queue;
		//pq1.add(null);
		System.out.println("Priority Queue: "+pq1);
	}
	
}
