import java.util.Scanner;
class Most
{
	public static void noOfDigit(String s)
	{                                   
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch = s.charAt(i);
			if(Character.isAlphabetic(s.charAt(i)))
			{
				System.out.println("it is in valid");
			}
		}
		//System.out.println("the digit count:"+ch);
	}
	public static void noOfAlphabetic(String s)
	{
		//int alphaCount=0;
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch = s.charAt(i);
			if(Character.isDigit(s.charAt(i)))
			{
			System.out.println("positive");	
			}
			if(Character.isDigit(s.charAt(i)))
			{
			System.out.println("negative");	
			}
			if(Character.isDigit(s.charAt(i)))
			{
			System.out.println("zero");	
			}
		}
		//System.out.println("the alphabet count:"+alphaCount);
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String s = sc.nextLine();
		noOfDigit(s);
		noOfAlphabetic(s);


	}
}
