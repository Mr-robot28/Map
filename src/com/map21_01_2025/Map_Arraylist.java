package com.map21_01_2025;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Map_Arraylist {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(01);
		list.add(02);
		list.add(03);
		list.add(04);

		ArrayList<String> list1 = new ArrayList<String>();
		list1.add("Java");
		list1.add("Python");
		list1.add("C++");
		list1.add("Golang");

		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		for (int i = 0; i<list.size(); i++) {
			map.put(list.get(i), list1.get(i));
			
		}
		
		for (Map.Entry<Integer, String> s : map.entrySet()) {
			System.out.println(s.getKey()+ "---->" + s.getValue());
			
		}
		
	}
} 