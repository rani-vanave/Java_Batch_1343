package two_DA;

public class Array_Sum {
	public static void main(String[] args) {
		int a[][]= {{60,40,20},{10,30,50}};
		int sum=0;
		for (int i=0;i<a.length;i++ ) {
			for(int j=0;j<a[i].length;j++) {
				sum=sum+a[i][j];
			}
		}
		System.out.println("Sum = " + sum);
	}	

}
