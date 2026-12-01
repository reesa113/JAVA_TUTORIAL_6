/*
 	AREESA NABEELA BINTI BAMBANG SETIAWAN
 	A223381
 	2DipIT
*/
import java.util.*;

public class BalanceHtmlTags 
{

    private static final Set<String> SUPPORTED_TAGS = Set.of("p", "b", "i", "u");

    public static boolean isBalanced(String html) 
    {
        Deque<String> stack = new ArrayDeque<>();
        int i = 0;
        int n = html.length();

        while (i < n) 
        {
            if (html.charAt(i) == '<') 
            {
                int closeBracket = html.indexOf('>', i + 1);
                if (closeBracket == -1) 
                {
                    return false;
                }

                String rawTag = html.substring(i + 1, closeBracket).trim().toLowerCase();
                boolean isClosing = false;

                if (rawTag.startsWith("/")) 
                {
                    isClosing = true;
                    rawTag = rawTag.substring(1).trim();
                }

                String tagName = rawTag.split("\\s+")[0];

                if (SUPPORTED_TAGS.contains(tagName)) 
                {
                    if (!isClosing) 
                    {
                        stack.push(tagName);
                    } 
                    else 
                    {
                        if (stack.isEmpty() || !stack.peek().equals(tagName)) 
                        {
                            return false;
                        }
                        stack.pop();
                    }
                }

                i = closeBracket + 1;
            } 
            else 
            {
                i++;
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input HTML text: ");

        if (sc.hasNextLine()) 
        {
            String line = sc.nextLine();
            System.out.print("\nOutput: ");
            System.out.println(isBalanced(line) ? "Balance" : "Not balance");
        }
        sc.close();
    }
}
