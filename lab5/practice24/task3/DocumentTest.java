package practice24.task3;

import java.io.File;
import java.io.IOException;
import javax.swing.SwingUtilities;

public class DocumentTest implements Runnable {
    private static boolean passed;

    @Override
    public void run() {
        try {
            File directory = new File("out/document-tests");
            if (!directory.isDirectory() && !directory.mkdirs()) {
                throw new IOException("Не удалось создать папку для проверки.");
            }
            File file = File.createTempFile("document-", ".txt", directory);
            file.deleteOnExit();
            TextDocument original = new TextDocument();
            String text = "Москва и Минск\nСтрока 2: 123\n";
            original.setText(text);
            original.save(file);

            ICreateDocument factory = new CreateTextDocument();
            IDocument opened = factory.createOpen(file);
            TextDocument restored = (TextDocument) opened;
            if (!restored.getText().equals(text) || !restored.getName().equals(file.getName())) {
                throw new AssertionError("Текст или имя файла изменились после чтения.");
            }
            TextDocument fresh = (TextDocument) factory.createNew();
            if (!fresh.getText().equals("")) {
                throw new AssertionError("Новый документ должен быть пустым.");
            }
            fresh.save(file);
            TextDocument empty = (TextDocument) factory.createOpen(file);
            if (!empty.getText().equals("")) {
                throw new AssertionError("Пустой файл прочитан неверно.");
            }
            boolean error = false;
            try {
                factory.createOpen(new File(directory, "missing-" + file.getName()));
            } catch (IOException e) {
                error = true;
            }
            if (!error) {
                throw new AssertionError("Нет ошибки для отсутствующего файла.");
            }
            passed = true;
            System.out.println("Проверки открытия и сохранения документов пройдены.");
        } catch (IOException e) {
            throw new AssertionError("Не удалось проверить документы: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(new DocumentTest());
        if (!passed) {
            throw new AssertionError("Проверка документов не завершена.");
        }
    }
}
