package Hashmap.Assignment1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Tester {
    
    public static List<String> sortSales(Map<String, Integer> sales) {
        // Create a list from the entries of the map
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(sales.entrySet());

        // Sort the list in descending order based on sales value
        entryList.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

        // Create a new list to store the sorted employee names
        List<String> sortedEmployees = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedEmployees.add(entry.getKey());
        }

        return sortedEmployees;
    }

    public static void main(String args[]) {
	    Map<String, Integer> sales = new HashMap<String, Integer>();
		sales.put("Mathew", 50);
		sales.put("Lisa", 76);
		sales.put("Courtney", 45);
		sales.put("David", 49);
		sales.put("Paul", 49);
		
		List<String> employees = sortSales(sales);
		
		System.out.println("Employees in the decreasing order of their sales\n=====================================");
		for (String employeeName : employees) {
			System.out.println(employeeName);
		}
	}

}