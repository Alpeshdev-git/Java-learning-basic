package math;

import java.util.Scanner;

import utility.BasicIntOperation;
import utility.AdvintOperation;
import utility.Mynumber;

public class MathOperation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number :");
		int n=sc.nextInt();
		BasicIntOperation b=new Mynumber();
		if(b.isOdd(n))
		{
			System.out.println(n+" The Number is odd");
		}
		else
		{
			System.out.println(n+" The Number is even");
		}
		
		int i=sc.nextInt();
		if(b.isEven(i))
		{
			System.out.println(i+" The Number is Even");
		}
		else
		{
			System.out.println(i+" The Number is odd");
		}
		
		
		AdvintOperation a=new Mynumber();
		
		if(a.isPrime(i))
		{
			
			System.out.println(i+" The Number is prime");
		}
		else
		{
			System.out.println(i+" The Number is not prime");
		}
		
		System.out.println("the factorial of "+i+" is "+a.CalFactorial(i));

	}

}
