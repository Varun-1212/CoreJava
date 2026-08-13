package using_list;

import java.util.Stack;

public class Using_Stack {
	public static void main(String[] args) {
		Stack<Integer> s=new Stack<Integer>();
		s.push(160);
		s.push(170);
		s.push(135);
		s.push(150);
		s.push(190);
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s.pop());
		System.out.println(s);
	}

}
