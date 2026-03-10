package sun;

public class Gpttest13 {
	public static void main(String[] args) {
		int[] num = new int[]{34,12,67,9,45,23};
		for(int i=0;i<num.length-1;i++) {//i 0 1 2 3 4 5
			for(int k=0;k<num.length-1-i;k++){//k 0 1 2 
				if(num[k+1]<num[k]) {//12 < 34
					int backup = num[k];
					num[k] = num[k+1];
					num[k+1] = backup;
				}
			}
		}
		for(int i=0;i<num.length;i++) {
		System.out.println(num[i]);
		}
	}
}