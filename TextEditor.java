public class TextEditor {
    private char[] text;
    private char[] undoStack;
    private int textSize;
    private int undoStackSize;

    public TextEditor(int maxTextSize) {
        text = new char[maxTextSize];
        undoStack = new char[maxTextSize];
        textSize = 0;
        undoStackSize = 0;
    }

    public void type(String newText) {
        for (int i = 0; i < newText.length(); i++) {
            if (textSize < text.length) {
                text[textSize++] = newText.charAt(i);
            } else {
                System.out.println("Text array is full, can't type more!");
                return;
            }
        }
        saveToUndo();
    }

    private void saveToUndo() {
        for (int i = 0; i < textSize; i++) {
            undoStack[i] = text[i];
        }
        undoStackSize = textSize; 
    }

    public void undo() {
        if (undoStackSize > 0) {
            textSize = undoStackSize;
            System.arraycopy(undoStack, 0, text, 0, undoStackSize);
            undoStackSize = 0; 
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    public String getText() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < textSize; i++) {
            result.append(text[i]);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor(50);

        editor.type("Hello, ");
        editor.type("world!");

        System.out.println("Current text: " + editor.getText());  

        editor.undo();
        System.out.println("After undo: " + editor.getText());    

        editor.type("again!");
        System.out.println("After typing again: " + editor.getText());   

        editor.undo();
        System.out.println("After undo again: " + editor.getText()); 
    }
}