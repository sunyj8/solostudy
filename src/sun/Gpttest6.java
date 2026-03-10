package sun;


public class Gpttest6 {
	public static void main(String[] args) {
		int[] num = new int[]{12,45,7,34,89,23};
		
		for(int i=0; i<num.length;i++) {
			
			for(int k=i+1; k<num.length;k++) {
				
				if(num[i]>num[k]) {
					
					int backup = num[i];
					num[i] = num[k];
					num[k] = backup;
					}
				}
			}
			System.out.println("두번째 작은 숫자는 : "+num[1]);
	}
}
