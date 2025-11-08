package List.Stack.Expresions;

import java.util.Stack;
public class P3
{

public static int priority(char ch){
if(ch=='*' || ch=='/'){
return 2;
}else if(ch=='+' || ch=='-'){
return 1;
}else{
return -1;
}
}

public static void inpos(String str)
{
	Stack<Character> st = new Stack<>();
	StringBuilder result = new StringBuilder();
	for(int i=0;i<str.length();i++)
	{
		char ch = str.charAt(i);
		if(ch==' ')continue;

		if(Character.isLetterOrDigit(ch))
		{
			result.append(ch);
		}
		else if(ch=='(')
		{
			st.push(ch);
		}
		else if(ch==')')
		{
			while(st.peek()!='(')
			{
				result.append(st.pop());
			}
			st.pop();
		}
		else
		{
			while(!st.isEmpty() && priority(ch)<=priority(st.peek()))	
			{
				result.append(st.pop());
			}
			st.push(ch);
		}
	}

	while(!st.isEmpty())
	{
		result.append(st.pop());
	}
	System.out.println(result.toString());
}
	public static void main(String[] args)
	{
		String str = "A+B-C*D/(E*(1+2))";
		inpos(str);
		
	}
}