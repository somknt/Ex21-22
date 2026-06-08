import java.util.ArrayList;
import java.util.List;

public class ListLoop1 {

	public static void main(String[] args) {
		
		List<String> sampleList = new ArrayList<>();
		
		sampleList.add("田中");
		sampleList.add("鈴木");
		sampleList.add("山本");
		
		for(int i = 0; i < sampleList.size(); i++) {
			System.out.println(sampleList.get(i));
		}
		
		 for (String name : sampleList) { 
			 System.out.println(name); 
		 } 
		 
		 for (String name : sampleList) { 
			 if (name.equals("田中")) { 
			 System.out.println("見つかりました"); 
			 } 
		 } 
	}

}
