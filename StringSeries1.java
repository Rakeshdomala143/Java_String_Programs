import java.util.Scanner;
class StringSeries1
{ 
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
		System.out.println(seriesString(s));
	}
	public static String seriesString(String s)
	{
		String res="";
		char ch = ' ';
		for(int i=0; i<=s.length()-1; i++)
		{
			if(Character.isAlphabetic(s.charAt(i)))
			{
				ch = s.charAt(i);
			}
			else if(Character.isDigit(s.charAt(i)))
			{
				int n = s.charAt(i)-48;
				for(int j=1; j<=n; j++)
				{
					res = res+ch;
				}
			}
		}
		return res;
	}
}
