package service;
import java.util.HashMap;
import java.util.Set;

import model.city;

public class MainService {

	public static void main(String[] args) {
		HashMap<String, city> MyHashMap = new HashMap<String, city>();
		
		MyHashMap.put("Ventpils", new city("Ventspils", 55.4f, "LV-3601"));
		MyHashMap.put("Tukums", new city("Tukums",13.35f,"LV-3101"));
		MyHashMap.put("Riga", new city("Rīga",307.2f, "LV-3401"));
		MyHashMap.put("Talsi", new city("Talsi",7.85f, "LV-3201"));
		MyHashMap.put("Saldus", new city("Saldus",10.1f,"LV-3501"));
		MyHashMap.put("Lielpaja", new city("Liepāja",68.02f, "LV-3001"));
		
		Set<String> allKeys = MyHashMap.keySet();
		System.out.println("Visas pilsetas: ");
		for(String tempS:allKeys) {
			System.out.println(tempS+ " - ");
		}
		System.out.println();
		
		System.out.println(MyHashMap.get("Saldus"));
		System.out.println(MyHashMap.get("Saldussss"));
		
		MyHashMap.put("Saldus", new city("adafaegf", 12.31f, "Lv3098"));
		System.out.println(MyHashMap.get("Saldus"));
		if(!MyHashMap.containsKey("Salduss")) {
			MyHashMap.put("Salduss", new city("Saldus", 10.1f,"Lv-3501"));
		}
		System.out.println("Salduss");
		//dabu tikai vertibas
		System.out.println(MyHashMap.values());
		//atslegas kopa ar datiem
		System.out.println(MyHashMap.entrySet());
		
	}

}
