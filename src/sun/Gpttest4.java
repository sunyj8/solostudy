package sun;


public class Gpttest4 {
	public static void main(String[] args) {
		int three = 0;
		for(int i=1; i<=100; i++) {
			if(i%3==0) {
				three+=i;
			}
		}
		System.out.println("3의 배수의 합은 : "+three);
	}
}
