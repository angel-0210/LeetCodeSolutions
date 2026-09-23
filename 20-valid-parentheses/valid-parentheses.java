import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch : s.toCharArray()){
            if(ch=='(' || ch=='['|| ch=='{'){
                stack.push(ch);
            }
            else if (ch == ')' || ch == ']' || ch == '}') {

            if (stack.empty()) {
                return false;
            }

            char top = stack.pop();

            if ((ch == ')' && top == '(') ||
                (ch == ']' && top == '[') ||
                (ch == '}' && top == '{')) {

            }
            else {
                return false;
            }
        }
    }

    return stack.isEmpty();
    }
}
    