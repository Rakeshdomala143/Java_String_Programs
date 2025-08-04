import java.util.Scanner;
class mixingNumbersAndAlphabetesInAstringCount 
{
	public static void noOfDigit(String s)//j s p 1 2  3
	{                                   //   0 1 2 3 4 5
		int digitCount=0;
		for(int i=0; i<=s.length()-1; i++)//0<=5,1<=5,2<=5,3<=5,4<=5,
		{
			char ch = s.charAt(i);//j
			if(Character.isDigit(s.charAt(i)))//
			{
				digitCount++;//3
			}
		}
		System.out.println("the digit count:"+digitCount);
	}
	public static void noOfAlphabetic(String s)
	{
		int alphaCount=0;
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch = s.charAt(i);
			if(Character.isAlphabetic(s.charAt(i)))
			{
				alphaCount++;
			}
		}
		System.out.println("the alphabet count:"+alphaCount);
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

