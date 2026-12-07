package two_DA;

public class Arraydemo {
	public static void main(String[] args) {
		int marks[][]= {
				{45,67,84},
				{75,60,55},
				{98,85,99}
				};
		for(int i=0;i<marks.length;i++) {
		//	System.out.println(marks[i]);
			for(int j=0;j<marks.length;j++) {
				System.out.print(marks[i][j]+ " ");
			}
			
		
		System.out.println();
		}
	}

}
