import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

public class EncryptionFilterWriter extends FilterWriter {
    private final char key;
    private boolean keyWritten = false;

    public EncryptionFilterWriter(Writer out, char key) {
        super(out);
        this.key = key;
    }

    private void writeKeyOnce() throws IOException {
        if (!keyWritten) {
            super.write(key); // записуємо ключ першим символом
            keyWritten = true;
        }
    }

    @Override
    public void write(int c) throws IOException {
        writeKeyOnce();
        super.write(c + key);  // шифруємо символ
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        writeKeyOnce();
        for (int i = off; i < off + len; i++) {
            write(cbuf[i]);
        }
    }
}
