import java.util.Scanner;
class InstringFindingNumbersAndSum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
System.out.println(sumOfDigits(s));
	}
	public static int sumOfDigits(String s)
	{
		int sum = 0;
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch = s.charAt(i);
			if(Character.isDigit(ch))
			{
				sum = sum+ch-48;
			}
		}
		return sum;
	}
}
