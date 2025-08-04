/* care   race
the both strings lengths can be equal
the strings can be converted into arrays string 
using arrays string method
after sorting strings 
the out put will be ........acer , acer 
*/
import java.util.Scanner;
import java.util.Arrays;
class Anagram 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter thye string1");
		String s1 = sc.nextLine();
		System.out.println("enter the string2");
		String s2 = sc.nextLine();
CheckAnagaram(s1,s2);
	}
	public static void CheckAnagaram(String s1,String s2)
	{
		if(s1.length()==s2.length())
		{
			char[] ch1 = s1.toCharArray();
			Arrays.sort(ch1);
			char[] ch2 = s2.toCharArray();
			Arrays.sort(ch2);
			boolean isAnagram = true;
			for(int i=0; i<=ch1.length-1; i++)
			{
				if(ch1[i]!=ch2[i])
				{
				isAnagram = false;
				break;
				}
			}
		
		if(isAnagram)
		{
			System.out.println("it is an a anagaram string");
		}
		else
		{
			System.out.println("it is not an a anagram string");
		}
		
		}

}
}

