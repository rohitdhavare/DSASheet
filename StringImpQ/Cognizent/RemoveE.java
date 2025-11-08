package Cognizent;
public class RemoveE
{

public static String remove(String str){

String temp = "";
for(int i=0;i<str.length();i++){
char ch = str.charAt(i);

if(temp.indexOf(ch)==-1)
{
temp+=ch;

}
}
return temp;
}

public static void main(String[] argss){
String str = "Rohit D Dhavare";
//String s = "i";
System.out.println(remove(str));
}

}