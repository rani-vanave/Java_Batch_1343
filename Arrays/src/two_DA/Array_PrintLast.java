package two_DA;

public class Array_PrintLast {
	public static void main(String[] args) {
		int a[][]= {{30,40,50},{20,60,70},{80,90,10}};
		
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i][a[i].length-1]);
		}
	}

}
