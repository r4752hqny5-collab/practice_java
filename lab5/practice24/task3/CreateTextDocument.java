package practice24.task3;

import java.io.File;
import java.io.IOException;

public class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument();
    }

    @Override
    public IDocument createOpen(File file) throws IOException {
        IDocument document = new TextDocument();
        document.open(file);
        return document;
    }
}
