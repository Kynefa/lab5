import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;

public class EncryptionFilterReader extends FilterReader {
    private final char key; // ключ дешифрування
    private boolean keyChecked = false; // прапорець, що ключ перевірено

    public EncryptionFilterReader(Reader in, char userKey) throws IOException {
        super(in);
        
        int fileKey = in.read(); // читаємо перший символ 
        if (fileKey == -1) { // якщо файл порожній— помилка
            throw new IOException("Файл порожній!");
        }

        if ((char) fileKey != userKey) { // Перевіряємо, чи збігається ключ файлу з ключем, введеним користувачем
            throw new IOException("Неправильний ключ! Неможливо дешифрувати.");
        }

        this.key = userKey;  // якщо ключ правильний — зберігаємо 
        keyChecked = true;
    }
    //Читає один символ із файлу та дешифрує його
    @Override
    public int read() throws IOException {
        int c = super.read(); // читаємо зашифрований символ
        if (c == -1) return -1; // якщо кінець файлу
        return c - key;         // повертаємо дешифрований символ
    }

    @Override //Читає кілька символів у масив
    public int read(char[] cbuf, int off, int len) throws IOException {
        int count = 0;
         // читаємо len символів або до кінця файлу
        for (int i = off; i < off + len; i++) {
            int ch = read();  
            if (ch == -1) break; // якщо кінець файлу — припиняємо
            cbuf[i] = (char) ch; // записуємо дешифрований символ у буфер
            count++;
        }
        return (count == 0) ? -1 : count;  // якщо не прочитано жодного символа, повертаємо -1
    }
}
