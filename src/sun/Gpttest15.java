package sun;

public class Gpttest15 {
	public static void main(String[] args) {
		int[] num = new int[]{1,2,2,2,3};
		
		for(int i=0;i<num.length;i++) {
			int count = 0;
			for(int k=0;k<num.length;k++) {
				if(num[i]==num[k]) {
					count++;
				}
			}
			if(count>1) {
				System.out.println(num[i]);
			}
		}
	}
}