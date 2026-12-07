package two_DA;

public class Array_max {
	public static void main(String[] args) {
		int a[][]= {{30,59,80,67},{90,85,75,99}};
		int max=a[0][0];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i][j]>max) {
					max=a[i][j];
				}
			}
		}
		System.out.println("Maxmum = "+max);
	}

}
