/*
 	AREESA NABEELA BINTI BAMBANG SETIAWAN
 	A223381
 	2DipIT
*/
import java.util.*;

public class InfixPostfixConverter 
{

    private static int precedence(char op) 
    {
        switch (op) 
        {
            case '+':
            case '-':
                return 1;
                
            case '*':
            case '/':
                return 2;
                
            default:
                return 0;
        }
    }

    public static String toPostfix(String infix) 
    {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder output = new StringBuilder();
        int n = infix.length();

        for (int i = 0; i < n; i++) 
        {
            char ch = infix.charAt(i);

            if (Character.isWhitespace(ch)) 
            {
                continue;
            }

            if (Character.isDigit(ch)) 
            {
                while (i < n && Character.isDigit(infix.charAt(i))) 
                {
                    output.append(infix.charAt(i));
                    i++;
                }
                output.append(' ');
                i--; 
            } 
            
            else if (ch == '(') 
            {
                stack.push(ch);
            } 
            else if (ch == ')') 
            {
                while (!stack.isEmpty() && stack.peek() != '(') 
                {
                    output.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty() && stack.peek() == '(') 
                {
                    stack.pop();
                }
            } 
            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') 
            {
                while (!stack.isEmpty() && stack.peek() != '(' &&
                       precedence(stack.peek()) >= precedence(ch)) 
                {
                    output.append(stack.pop()).append(' ');
                }
                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) 
        {
            output.append(stack.pop()).append(' ');
        }

        return output.toString().trim();
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Input an expression: ");
        
        if (sc.hasNextLine()) 
        {
            String line = sc.nextLine();   
            System.out.print("\nOutput: ");
            System.out.println(toPostfix(line));
        }
        sc.close();
    }
}
