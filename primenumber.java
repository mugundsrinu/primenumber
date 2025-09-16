package day_5_forloop;

public class primenumber {

	public static void main(String[] args) {
		int p=11;
		boolean isprime=true;
		
		for(int i=2;i<p;i++) 
		{
			if(p%i==0)
			{
				isprime=false;
			}
		}
		if(isprime==true)
		{
			System.out.println("primenumber");
		}
		else
		{
			System.out.println("not primenumber");
		}

	}
}
