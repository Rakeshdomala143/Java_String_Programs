import java.util.Scanner;
class SubString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
		printSubstring(s);
	}


	public static void printSubstring(String s)
	{
		for(int i=0; i<=s.length()-1; i++)
		{
			String res = "";

			for(int j=i; j<=s.length()-1; j++)
			{
				res = res+s.charAt(j);
				System.out.println(res);
			}
		}
	}

}
