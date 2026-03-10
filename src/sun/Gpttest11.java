package sun;

public class Gpttest11 {
	public static void main(String[] args) {
		int[] num = new int[]{1,2,3,4,5};
		int right = num.length-1;
		for(int i=0;i<num.length/2;i++){
			int temp = num[i];
			num[i] = num[right-i];
			num[right-i] = temp;
		}
		for(int i=0;i<num.length;i++) {
			System.out.println(num[i]);
		}
	}
}