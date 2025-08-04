import java.util.Scanner;
class MatrixMultiplication{
	      public static void main(String args[])
		  {
			  Scanner sc = new Scanner(System.in);
			  int arr1[][]=new  int[100][100];
			  int arr2[][]=new  int[100][100];
			  int arr3[][]=new  int[100][100];
			  
		
			  System.out.println("Enter the number of rows and colums of first matrix");
			  int r1=sc.nextInt();
			  int c1=sc.nextInt();
              System.out.println("Enter the number of rows and colums of second matrix");
			  int r2=sc.nextInt();
			  int c2=sc.nextInt();
	
		if(c1!=r2){
                           	System.out.println("Invalid number of rows and colums\n");
			                System.out.println("No.of colums of first matrix should be same as No.of rows of second matrix");
		        }
			   else{
			
			             System.out.println("Enter the elements of first matrix");
			             for(int i=0;i<r1;i++){
				            for(int j=0;j<c1;j++){
					           arr1[i][j]=sc.nextInt();
				            }
			             }
			            System.out.println("Enter the elements of second matrix");
			           for(int i=0;i<r2;i++){
				            for(int j=0;j<c2;j++){
				    	        arr2[i][j]=sc.nextInt();
				           }
			           }
					   
					   
					   System.out.println("Elements of first matrix:");
			             for(int i=0;i<r1;i++){
				            for(int j=0;j<c1;j++){
					           System.out.print(arr1[i][j]+"       ");
				            }
							System.out.println();
			             }
			            System.out.println("Elements of second matrix:");
			           for(int i=0;i<r2;i++){
				            for(int j=0;j<c2;j++){
				    	        System.out.print(arr2[i][j]+"       ");
				           }
						   System.out.println();
			           }
					   
					   

					  if(c1==r2){
						     
							 for(int i=0;i<r1;i++){
								 for(int j=0;j<c2;j++){
									 for(int k=0;k<r2;k++){
										 arr3[i][j]=arr3[i][j]+arr1[i][k]*arr2[k][j];
									 }
								 }
							 }
							 
							 System.out.println("Matrix after multiplication:");
							 for(int i=0;i<r1;i++){
				            for(int j=0;j<c2;j++){
				    	        System.out.print(arr3[i][j]+"       ");
				           }
						   System.out.println();
			           }
					   
					  }
		        }					  
		  }
}
			  