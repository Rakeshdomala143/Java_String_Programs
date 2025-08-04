import java.util.Scanner;
class mostRepatedCharacterCount 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the strin");
		String s = sc.nextLine();
		System.out.println( mostRepated(s));
	}
	public static char mostRepated(String s)
	{
		int mostRepeatedCharCount=0;
		char ch=' ';
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch1=s.charAt(i);
			int count = 0;
			for(int j=i; j<=s.length()-1; j++)
			{
				char ch2 = s.charAt(j);
				if(ch1==ch2)
				{
					count++;
					if(count>mostRepeatedCharCount)
					{
						mostRepeatedCharCount=count;
						ch = ch1;
					}
				}
			}
		}
		return ch;

}
}
