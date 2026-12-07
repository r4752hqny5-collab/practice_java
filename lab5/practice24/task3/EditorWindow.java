package practice24.task3;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

public class EditorWindow extends JFrame implements ActionListener {
    private ICreateDocument factory;
    private IDocument document;
    private File currentFile;

    public EditorWindow(ICreateDocument factory) {
        this.factory = factory;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        String[] commands = {"New", "Open", "Save", "Exit"};
        for (int i = 0; i < commands.length; i++) {
            JMenuItem item = new JMenuItem(commands[i]);
            item.addActionListener(this);
            fileMenu.add(item);
        }
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        setDocument(factory.createNew());
        setSize(720, 480);
        setLocationRelativeTo(null);
    }

    private void setDocument(IDocument nextDocument) {
        if (document != null) {
            remove(document.getComponent());
        }
        document = nextDocument;
        add(document.getComponent(), BorderLayout.CENTER);
        setTitle("Редактор документов — " + document.getName());
        revalidate();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();
        try {
            if (command.equals("New")) {
                setDocument(factory.createNew());
                currentFile = null;
            } else if (command.equals("Open")) {
                openDocument();
            } else if (command.equals("Save")) {
                saveDocument();
            } else if (command.equals("Exit")) {
                dispose();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Не удалось прочитать или сохранить файл.\n"
                    + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openDocument() throws IOException {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selected = chooser.getSelectedFile();
            IDocument opened = factory.createOpen(selected);
            setDocument(opened);
            currentFile = selected;
        }
    }

    private void saveDocument() throws IOException {
        File target = currentFile;
        if (target == null) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            target = chooser.getSelectedFile();
            if (target.exists()) {
                int answer = JOptionPane.showConfirmDialog(this, "Заменить существующий файл?",
                        "Сохранение", JOptionPane.YES_NO_OPTION);
                if (answer != JOptionPane.YES_OPTION) {
                    return;
                }
            }
        }
        document.save(target);
        currentFile = target;
        setTitle("Редактор документов — " + document.getName());
    }
}
