package comparatorr;

import java.util.Comparator;

public class MyClass implements Comparator<Integer> {
	@Override
	public int compare(Integer a, Integer b) {
		return b-a;   // for desending order
		              // return a-b --> ascending order
	}
}
