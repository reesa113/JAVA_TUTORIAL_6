package tutorial6;

/*
 	AREESA NABEELA BINTI BAMBANG SETIAWAN
 	A223381
 	2DipIT
*/
import java.util.*;

public class BalanceSymbolChecker 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input an expression (end with ;): ");

        if (!sc.hasNextLine()) 
        {
            System.out.print("\nOutput: ");
            System.out.println("ERROR: no END OF STRING in the expression");
            sc.close();
            return;
        }

        String line = sc.nextLine();
        sc.close();

        System.out.print("\nOutput: ");

        String trimmed = line.trim();
        if (!trimmed.endsWith(";")) 
        {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Deque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;

        for (int i = 0; i < trimmed.length(); i++) 
        {
            char ch = trimmed.charAt(i);
            if (ch == ';') 
            {
                break;
            }

            if (ch == '(' || ch == '[') 
            {
                stack.push(ch);
            } 
            else if (ch == ')' || ch == ']') 
            {
                if (stack.isEmpty()) 
                {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[')) 
                {
                    balanced = false;
                    break;
                }
            }
        }

        if (balanced && stack.isEmpty()) 
        {
            System.out.println("Balance");
        } 
        else 
        {
            System.out.println("Unbalance");
        }
    }
}
