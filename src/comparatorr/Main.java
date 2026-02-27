package comparatorr;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(2);
		list.add(1);
		list.add(33);
		list.add(30);
//		Collections.sort(list) -> sort in ascending order
//		Collections.sort(list, new MyClass());  // list, comparator
//		System.out.println(list);
        
		Collections.sort(list,(a,b)->b-a);  
		System.out.println(list);
		System.out.println();
		
		// TreeSet by default ascending order mai sort krta hai 
		System.out.println("Below in Treeset ");
		
		Set<Integer> s = new TreeSet<>();
		s.add(22);
		s.add(1);
		s.add(13);
		System.out.println("Before Manual Sorting: " + s);
		
		Set<Integer> ss = new TreeSet<>((a,b)->b-a);
		ss.add(22);
		ss.add(1);
		ss.add(13);
		System.out.println("After Manual Sorting: " + ss);
		
		System.out.println();
	
	
		System.out.println("Below in TreeMap ");
        // Default sorting (Ascending order of keys)
        Map<Integer, String> m = new TreeMap<>();
        m.put(2, "z");
        m.put(3, "H");
        m.put(1, "y");

        System.out.println("Before manual sorting: " + m);

        // Manual sorting using custom comparator (Descending order of keys)
        Map<Integer, String> mm = new TreeMap<>((a, b) -> b - a);
        mm.put(2, "z");
        mm.put(3, "H");
        mm.put(1, "y");

        System.out.println("After manual sorting desc: " + mm);
	
        
	
	}
}
