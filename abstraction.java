package FileHandling;

import java.util.Stack;

public class abstraction {
	public static void main(String[] args) {
		String str = "abbaca";
		Stack<Character> stack= new Stack <Character>();
		//for(int i = 0;i<str.length();i++) {
			//ch.push(str.charAt(i));
		//}
		//System.out.println(ch);
		for(char ch:str.toCharArray()) {
			if(!stack.isEmpty()&& stack.peek()==ch)
				stack.pop();
			
		
			else {
				stack.push(ch);
		}
		StringBuilder sb = new StringBuilder();
		for(char ch1 : stack)
			sb.append(ch1);
		System.out.println(sb);
			
		
	}

	}
}
