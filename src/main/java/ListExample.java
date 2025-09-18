import java.util.List;
import java.util.ArrayList;

public class ListExample {
	public static void main(String[] args) {
		
		List list = new ArrayList();
		
		list.add(10);
		list.add(0);
		list.add('M');
		list.add("Razik");
		list.add(true);
		list.add(93.33);
		
		for(Object o : list) System.out.println(o);

	}

}
