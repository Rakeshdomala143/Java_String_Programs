import java.util.Scanner;
class printFrequencyOfElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String s = sc.nextLine();
	
	prirntElement(s);
	}

	public static void prirntElement(String s)
	{
		for(char ch ='a'; ch<='z'; ch++)
		{
			int count = 0;
			for(int i=0; i<=s.length()-1; i++)
			{
				char ch1 = s.charAt(i);
			if(ch1==ch)
				{
				count++;
				}
			}
			if(count>0)
			{
				System.out.println(ch+" is present"+count+" times");
			}
		}
	}

}
