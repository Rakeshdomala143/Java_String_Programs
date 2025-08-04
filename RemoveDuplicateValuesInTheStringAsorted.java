/* program
agmopr
*/
import java.util.Scanner;
class RemoveDuplicateValuesInTheStringAsorted 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
System.out.println(removeDuplicateValues(s));
	}
	public static String removeDuplicateValues(String s)
	{
		s = s.toLowerCase();
		String res = "";
		for(char ch='a';ch<='z';ch++)
		{
			for(int i=0; i<=s.length()-1; i++)
			{
			char ch1 = s.charAt(i);
			if(ch==ch1)
			{
				res = res+ch;
				break;
			}
		}
	}
	return res;
}
}
