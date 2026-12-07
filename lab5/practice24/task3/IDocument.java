package practice24.task3;

import java.io.File;
import java.io.IOException;
import javax.swing.JComponent;

public interface IDocument {
    String getName();
    JComponent getComponent();
    void open(File file) throws IOException;
    void save(File file) throws IOException;
}
