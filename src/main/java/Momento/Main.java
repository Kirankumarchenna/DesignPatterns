package Momento;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.setContent("1");
        history.push(editor.createState());

        editor.setContent("2");
        history.push(editor.createState());
        editor.restore(history.pop());

        editor.setContent("3");
        history.push(editor.createState());
        //editor.restore(history.pop());

        System.out.println(editor.getContent());
    }
}
