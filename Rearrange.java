import java.util.Arrays;
class Rearrange{
	static void print(String s){
		s=s.toLowerCase();
		int len=0;
		for(int i=0;i<s.length();i++){
			char c=s.charAt(i);
			if(c==' '){
				len++;
			}
		}
		len++;
		String[] str=new String[len];
		len=0;
		String word="";
		for(int i=0;i<s.length();i++){
			char c=s.charAt(i);
			if(c!=' '){
			    word+=c;
			}
			else{
			    str[len++]=word;
			    word="";
			}
		}
		str[len]=word;
		System.out.println(Arrays.toString(str));
		sort(str);
		System.out.println(Arrays.toString(str));
		String result="";
		for(int i=0;i<str.length;i++){
			if(i==0){
				result+=lower(str[i])+' ';
				continue;
			}
			if(i==str.length-1)
			{
				result+=str[i];
				break;
			}
			result+=str[i]+' ';
		}
		System.out.println(result);
		
	}
	static String lower(String s){
		String res="";
		for(int i=0;i<s.length();i++){
			if(i==0){
				res+=(char)(s.charAt(i)-32);
				continue;
			}
			res+=s.charAt(i);
		}		
		return res;
	}
	static void sort(String[] str){
		for(int i=0;i<str.length;i++){
			for(int j=i+1;j<str.length;j++){
				if(str[i].length()>str[j].length()){
					String temp=str[i];
					str[i]=str[j];
					str[j]=temp;
				}
			}
		}
	}
	public static void main(String[] args){
		String s="Leetcode makes me happy";
		print(s);
	}
	
}