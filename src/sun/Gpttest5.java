package sun;


public class Gpttest5 {
	public static void main(String[] args) {
		int[] a = new int[]{12,45,7,34,89,23};
		int max = a[0];
		for(int i=0; i<a.length; i++) {
			if(a[i] > max) {
				max = a[i];
			}
		}
		System.out.println("가장 큰 값은 : "+max);
	}
}
