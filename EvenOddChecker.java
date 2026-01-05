import java.util.Scanner;
class EvenOddChecker
{
	public void evenodd(int a){
	
	if (a%2==0)
	System.out.println("even");
	else
	System.out.println("odd");

	}
	public static void main(String[] args)
	{
	Scanner obj=new Scanner(System.in);
	int i=obj.nextInt();
	evenfinder obj1=new evenfinder();
	obj1.evenodd(i);
	}
}