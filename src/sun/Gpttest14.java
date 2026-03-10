package sun;

public class Gpttest14 {
	public static void main(String[] args) {
		int[] num = new int[]{1,2,3,2,4,3,5};
		int count = 0;
		for(int i=0;i<num.length;i++) {
			if(num[i]%2==1){
				count++;
				System.out.println("홀수는 : "+num[i]);
			}
		}
		System.out.println("홀수개수 : "+count);
	}
}