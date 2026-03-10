package sun;

public class Gpttest9 {
	public static void main(String[] args) {
		int[] num = new int[]{3,8,15,6,2,9,10};
		int count = 0;
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==0) {
				count++;
			}
		}
		System.out.println("짝수 개수 : "+count);
	}
}