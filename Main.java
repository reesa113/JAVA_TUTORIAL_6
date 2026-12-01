/*
 	AREESA NABEELA BINTI BAMBANG SETIAWAN
 	A223381
 	2DipIT
*/
import java.util.*;

class UndoEditor 
{
    private Deque<String> textStack;
    private Deque<String> undoStack;

    public UndoEditor() 
    {
        this.textStack = new ArrayDeque<>();
        this.undoStack = new ArrayDeque<>();
    }

    public void addText(String word) 
    {
        textStack.push(word);
    }

    public String undo() 
    {
        if (textStack.isEmpty()) 
        {
            System.out.println("Nothing to undo.");
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayFinalSentence() 
    {
        List<String> words = new ArrayList<>();
        Iterator<String> it = textStack.descendingIterator();
        while (it.hasNext()) 
        {
            words.add(it.next());
        }
        System.out.println("Final sentence: " + String.join(" ", words));
    }

    public void displayUndoHistory() 
    {
        List<String> undone = new ArrayList<>();
        Iterator<String> it = undoStack.descendingIterator();
        while (it.hasNext()) 
        {
            undone.add(it.next());
        }
        System.out.println("Undo history: " + String.join(" ", undone));
    }
}

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        System.out.println("Input words one by one (type EXIT to finish):");

        while (sc.hasNextLine()) 
        {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) 
            {
                continue;
            }
            if (line.equals("EXIT")) 
            {
                break;
            }
            if (line.equalsIgnoreCase("UNDO")) 
            {
                editor.undo();
            } 
            else 
            {
                editor.addText(line);
            }
        }

        System.out.print("\nOutput:\n");
        editor.displayFinalSentence();
        editor.displayUndoHistory();
        sc.close();
    }
}
