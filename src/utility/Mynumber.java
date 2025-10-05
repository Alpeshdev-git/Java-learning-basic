package utility;

public class Mynumber implements BasicIntOperation,AdvintOperation {
            public boolean isOdd(int n)
            {
            	return n%2==1;
            }
            
            public boolean isEven(int n)
            {
            	return n%2==0;
            }
            
            public boolean isPrime(int n)
            {
            	if(n<2)
            	{
            		return false;
            	}
            	for(int i=2;i<n/2;i++)
            	{
            		 if(n%i==0)
            		 {
            			 return false;
            		 }
            	}
            	return true;
            }
            public int CalFactorial(int n)
            {
            	int fact=1;
            	for(int i=1;i<=n;i++)
            	{
            		fact=fact*i;
            	}
            	return fact;
            }
}
