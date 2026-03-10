package sun;

public class Gpttest10 {
	public static void main(String[] args) {
		int[] num = new int[]{34,12,67,9,45,23};
		int low = num[0];
		for(int i=1;i<num.length;i++) {
			if(num[i] < low) {
				low = num[i];
			}
		}
		System.out.println(low);
	}
}