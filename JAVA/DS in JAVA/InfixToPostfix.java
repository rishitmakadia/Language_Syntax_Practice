import java.util.*;
import java.util.Stack;

public class InfixToPostfix {

    private static int precedence(char ch){
        switch (ch){
            case '+': case'-': return 1;
            case '*': case'/': return 2;
            default: return -1;
        }
    }

    static String inToPost(String infix){
        // We use StringBuilder instead of a String for better performance when modifying strings.
        StringBuilder postfix = new StringBuilder();
        Stack<Character> stk = new Stack<>();
        for (char ch: infix.toCharArray()){ //(int i = 0; i < infix.length(); i++)
            //char ch = infix.charAt(i);
            if (Character.isLetterOrDigit(ch)){
                postfix.append(ch);
            }
            else if(ch == '('){
                stk.push(ch);
            }
            else if(ch == ')'){
                while (!stk.isEmpty() && stk.peek() != '('){
                    postfix.append(stk.pop());
                }
                stk.pop(); // to remove '('
            }
            else{
                while(!stk.isEmpty() && precedence(stk.peek())>=precedence(ch)){
                    postfix.append(stk.pop());
                }
                stk.push(ch);
            }
        }
        while(!stk.isEmpty()){
            postfix.append(stk.pop());
        }
        return postfix.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Infix Expression : ");
        String input=sc.next();
        String output = inToPost(input);
        System.out.println("Postfix Expression : "+output);
    }
}
