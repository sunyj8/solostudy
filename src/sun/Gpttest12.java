package sun;

public class Gpttest12 {
	public static void main(String[] args) {
		int[] num = new int[]{34,12,67,9,45,23};
		int max = num[0];
		int low = num[0];
		for(int i=1;i<num.length;i++) {
			if(max<num[i]) {
				max = num[i];
			}
			if(low>num[i]) {
				low = num[i];
			}
		}
		System.out.println("최대값 : "+max+"최소값 : "+low);
	}
}