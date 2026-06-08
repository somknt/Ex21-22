import java.util.ArrayList;
import java.util.List;

public class ListBasic1 {

	public static void main(String[] args) {
		
		List<String> sampleList = new ArrayList<>();
		
		sampleList.add("田中");
		sampleList.add("鈴木");
		sampleList.add("山本");
		
		System.out.println(sampleList);
		System.out.println(sampleList.get(0));
		sampleList.set(1, "高橋");
		sampleList.remove("山本");
	}

}
