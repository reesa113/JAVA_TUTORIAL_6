/*
 	AREESA NABEELA BINTI BAMBANG SETIAWAN
 	A223381
 	2DipIT
*/
import java.util.*;

public class PostfixMachine 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a postfix expression (end with ;): ");

        if (!sc.hasNextLine()) 
        {
            System.out.print("\nOutput: ");
            System.out.println("ERROR: no END OF STRING in the expression");
            sc.close();
            return;
        }

        String input = sc.nextLine().trim();
        sc.close();

        System.out.print("\nOutput: ");

        if (!input.endsWith(";")) 
        {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        String withoutSemi = input.substring(0, input.length() - 1).trim();
        if (withoutSemi.isEmpty()) 
        {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        String[] tokens = withoutSemi.split("\\s+");

        for (String token : tokens) 
        {
            if (isOperator(token)) 
            {
                if (stack.size() < 2) 
                {
                    System.out.println("Invalid postfix expression");
                    return;
                }
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result;

                switch (token) 
                {
                    case "+":
                        result = operand1 + operand2;
                        break;

                    case "-":
                        result = operand1 - operand2;
                        break;

                    case "*":
                        result = operand1 * operand2;
                        break;

                    case "/":
                        if (operand2 == 0) 
                        {
                            System.out.println("Division by zero");
                            return;
                        }
                        result = operand1 / operand2;
                        break;

                    default:
                        System.out.println("Invalid operator: " + token);
                        return;
                }
                stack.push(result);
            } 
            else 
            {
                try 
                {
                    int value = Integer.parseInt(token);
                    stack.push(value);
                } 
                catch (NumberFormatException e) 
                {
                    System.out.println("Invalid token: " + token);
                    return;
                }
            }
        }

        if (stack.size() != 1) 
        {
            System.out.println("Invalid postfix expression");
        } 
        else 
        {
            System.out.println(stack.pop());
        }
    }

    private static boolean isOperator(String token) 
    {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
}
