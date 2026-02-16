import java.util.*;
class Palindrome{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int j;
		for(j=str.length()-1;j>0;j--){
			if(check(str,0,j)) break;
		}
		String result=str.substring(j+1);
		for(int i=0;i<result.length();i++){
			str=result.charAt(i)+str;
		}
		System.out.println(str);
	}
	static boolean check(String s,int i,int j){
		while(i<j){
			if(s.charAt(i)!=s.charAt(j)) return false;
			j--;
			i++;
		}
		return true;
	}
}