package Test;

import java.util.Arrays;

public class Sample {
	
public static void main(String[] args) {
	int a[]= {1,2,3,4,5};
	
//	System.out.println(Arrays.toString(left(a,2)));
	System.out.println(Arrays.toString(right(a,2)));

}
	
	
public static int[] left(int a[],int target)
{
	
	for(int i=0;i<target;i++)
	{
    int 	ele=a[0];
	for(int j=0;j<a.length-1;j++)
	{
		a[j]=a[j+1];
	}
	a[a.length-1]=ele;
	}
	return a;
}

public static int[] right(int a[],int target)
{
	for(int i=0;i<target;i++)
	{
		int ele=a[a.length-1];
		for(int j=a.length-1;j>0;j--)
		{
			a[j]=a[j-1];
		}
		a[0]=ele;
	}
	return a;
}
	
}

