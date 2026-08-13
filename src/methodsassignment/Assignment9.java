package methodsassignment;

public class Assignment9 {

	public static void main(String[] args) {
		 
		sum(1126);

	}
	public static void sum(int a) {
		
		int rem;
		int sum=0;
		
		while(a>0)
		{
		rem=a%10;
		sum=sum+rem;
		a=a/10;
		}
		System.out.println(sum);
		mul(sum);
	}
	public static void mul(int b) {
		b=b*2;
		System.out.println(b);
	}

}
