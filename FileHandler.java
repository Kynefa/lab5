import java.io.*;
import java.util.*;

public class FileHandler {

    public static <T extends Serializable> void saveObjects(String path, List<T> list) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) { // ObjectOutputStream — записує об'єкти у файл у вигляді байтів.
            oos.writeObject(list);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Serializable> List<T> loadObjects(String path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {  // ObjectInputStream — читає об'єкти з файлу
            Object obj = ois.readObject();
            if (obj instanceof List) { // Перевіряємо, чи файл справді містить список
                return (List<T>) obj; 
            } else {
                throw new IOException("File does not contain List<T>.");
            }
        }
    }

    // Зчитування текстового файлу построково
    public static List<String> readAllLines(String path) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) { 
            String l;  // змінна для поточного рядка
            while ((l = br.readLine()) != null) lines.add(l); 
        }
        return lines;
    }

    // Запис тексту у файл
    public static void saveText(String path, String content) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) { 
            bw.write(content);  // записуємо весь текст у файл
        }
    }

    // Запис масиву байтів у файл
    public static void saveBytes(String path, byte[] bytes) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(bytes); // записуємо весь масив байтів у файл
        }
    }

    // Зчитування файлу у вигляді байтів
    public static byte[] readBytes(String path) throws IOException {
        try (FileInputStream fis = new FileInputStream(path)) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096]; // буфер для читання шматками
            int r;
            while ((r = fis.read(buf)) != -1) baos.write(buf,0,r); 
            return baos.toByteArray(); // повертаємо всі байти
        }
    }
}
