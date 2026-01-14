package scarray2;

public class SCArray2 {
	public static void main(String[] args)
	{
	    int A[] = new int[10];
	    A[0]=3; A[1]=9; A[2]=7; A[3]=8; A[4]=12; A[5]=6;

	    int n = 6;

	    // Print original array
	    for(int i=0; i<n; i++)
	        System.out.print(A[i] + ",");
	    System.out.println();

	    int index = 1;   // index to delete

	    // Shift elements to the left
	    for(int i=index; i<n-1; i++)
	        A[i] = A[i+1];

	    n--;   // reduce size after deletion

	    // Print array after deletion
	    for(int i=0; i<n; i++)
	        System.out.print(A[i] + ",");
	}

     
    }


