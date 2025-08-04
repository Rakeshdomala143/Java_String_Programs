import java.util.Scanner;
class leftShift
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
		for(int i=1; i<=s.length()-1; i++)
		{
			res =res+ s.charAt(i);
		}
		res = res+s.charAt(0);
		return res;
	}
}