 import java.util.ArrayList;
import java.util.List; 
 
 public class 第22_03_sample_program { 
	 public static void main(String[] args) { 
		 List<String> sampleList = new ArrayList<>(); 
		 
		 sampleList.add("田中"); 
		 sampleList.add("鈴木"); 
		 sampleList.add("田中"); 
		 
		 for (String name : sampleList) { 
			 System.out.println(name); 
		 } 
		 
		 for(String name : sampleList) {
			 if(name.equals("田中")) {
				 System.out.println("見つかりました");
			 }
		 }
		 
		sampleList.remove("田中");
		 
		 int count = 0; 
		 
		 for (String name : sampleList) { 
			 if (name.equals("田中")) { 
		  count++; 
		  	} 
		 } 
		 System.out.println(count); 
	 } 
 } 