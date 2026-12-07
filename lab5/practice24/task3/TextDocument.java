package practice24.task3;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TextDocument implements IDocument {
    private String name = "Без имени";
    private JTextArea textArea = new JTextArea(20, 60);
    private JScrollPane component = new JScrollPane(textArea);

    @Override
    public String getName() {
        return name;
    }

    @Override
    public JComponent getComponent() {
        return component;
    }

    public String getText() {
        return textArea.getText();
    }

    public void setText(String text) {
        textArea.setText(text);
    }

    @Override
    public void open(File file) throws IOException {
        StringBuilder content = new StringBuilder();
        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            int symbol = reader.read();
            while (symbol != -1) {
                content.append((char) symbol);
                symbol = reader.read();
            }
        }
        textArea.setText(content.toString());
        name = file.getName();
    }

    @Override
    public void save(File file) throws IOException {
        try (FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8)) {
            writer.write(textArea.getText());
        }
        name = file.getName();
    }
}
