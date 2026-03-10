package sun;


public class Gpttest3 {
	public static void main(String[] args) {
		int[] a = new int[]{80,90,70,60,100};
		int count = 0;
		int count2 = 0;
		for(int i=0; i<a.length;i++) {
			count+=a[i];
			count2++;
		}
		int ave = count/count2;
		System.out.println("총합은 : "+count);
		System.out.println("평균점수는 : "+ave);
	}
}
