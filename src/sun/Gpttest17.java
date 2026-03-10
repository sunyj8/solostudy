package sun;

public class Gpttest17 {
	public static void main(String[] args) {
		int[] num = new int[]{2,2,4};
		int oddmax = 0;
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==1) {
				if(oddmax==0 || num[i]>oddmax) {
					oddmax = num[i];
				}
			}
		}
		System.out.println("가장 큰 홀수 : "+oddmax);
	}
}