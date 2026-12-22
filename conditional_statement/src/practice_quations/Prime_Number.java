package practice_quations;

public class Prime_Number {
	public static void main(String[] args) {
		int num=8;
		int count=0;
		
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
				
			}
		}
		if(count==2) {
			System.out.println("Prime Numer");
		}else {
			System.out.println("Not Prime ");
		}
		
		
	}

}
