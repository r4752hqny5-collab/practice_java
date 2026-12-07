package practice24.task3;

import javax.swing.SwingUtilities;

public class EditorApp implements Runnable {
    @Override
    public void run() {
        ICreateDocument factory = new CreateTextDocument();
        EditorWindow window = new EditorWindow(factory);
        window.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new EditorApp());
    }
}
