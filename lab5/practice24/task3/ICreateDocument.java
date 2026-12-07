package practice24.task3;

import java.io.File;
import java.io.IOException;

public interface ICreateDocument {
    IDocument createNew();
    IDocument createOpen(File file) throws IOException;
}
