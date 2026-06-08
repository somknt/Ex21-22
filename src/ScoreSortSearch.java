import java.util.Arrays;
import java.util.Random;

public class ScoreSortSearch {

	public static void main(String[] args) {
		Random random = new Random(200);
		int[] scores = new int[12];
		
		for(int i = 0; i < scores.length; i++) {
			scores[i] = random.nextInt(41) + 60;
		}
		
		System.out.println("生成直後: " + Arrays.toString(scores));
		
		Arrays.sort(scores);
		System.out.println("ソート後:" + Arrays.toString(scores));
		
		int target = 80;
		int index = Arrays.binarySearch(scores, target);
		
		if(index >= 0) {
			System.out.println(target + "点は存在します。位置:" + index);
		}else {
			System.out.println(target + "点は存在しません。戻り値:" + index);
		}
	}

}
