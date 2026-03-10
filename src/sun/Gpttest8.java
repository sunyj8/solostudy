package sun;

public class Gpttest8 {
	public static void main(String[] args) {
		int[] num = new int[]{80,90,75,60,100};
		int sum = 0;
		for(int i=0; i<num.length;i++){
			sum+=num[i];
		}
		int ave = sum/num.length;
		System.out.println("총합 : "+sum);
		System.out.println("평균 : "+ave);
	}
}