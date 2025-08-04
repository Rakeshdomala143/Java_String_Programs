import java.util.Scanner;
class RightShift 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string");
		String s = sc.nextLine();
		System.out.println(toPrintRightShift(s));
	}
	public static String toPrintRightShift(String s)
	{
		String res = "";
		for(int i=0; i<=s.length()-2; i++)
		{
			res = res+s.charAt(i);
		}
		res = s.charAt(s.length()-1)+res;
		return res;
	}
}
