package sun;

public class Gpttest16 {
	public static void main(String[] args) {
		int[] num = new int[]{1,2,3,2,4,3,5,6,8};
		int even = 0;
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0) {
				even+=num[i];
			}
		}
		System.out.println("짝수 합 : "+even);
	}
}