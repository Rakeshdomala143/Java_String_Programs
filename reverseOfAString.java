import java.util.Scanner;
class reverseOfAString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
		System.out.println(reverseEachWord(s));
	}
	public static String reverseEachWord(String s)
	{
		String res = "";
		String[] str = s.split(" ");
		for(int i=0; i<=str.length-1; i++)
		{
			res=res+reverse(str[i])+" ";
		}
		return res.trim();
	}
	public static String reverse(String s)
	{
		String res="";
		for(int i=s.length()-1; i>=0; i--)
		{
			char ch = s.charAt(i);
			res=res+ch;
		}

return res;
	}
}
