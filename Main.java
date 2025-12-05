import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.regex.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Меню ===");
            System.out.println("1. Завдання1 — знайти рядок з максимальною кількістю слів у файлі");
            System.out.println("2. Завдання2 — Task 3");
            System.out.println("3. Завдання3 — шифрування/дешифрування символьного потоку");
            System.out.println("4. Завдання4 — підрахунок тегів на сторінці по URL");
            System.out.println("0. Вийти");
            System.out.print("Вибір: ");
            String choice = scanner.nextLine().trim(); // Зчитуєм вибір користувача
            switch (choice) { 
                case "1":
                    task1FindMaxWordsLine();
                    break;
                case "2":
                    task2ObjectSerialization();
                    break;
                case "3":
                    task3EncryptDecrypt();
                    break;
                case "4":
                    task4CountTags();
                    break;
                case "0":
                    System.out.println("Вихід...");
                    return;
                default:
                    System.out.println("Невірний вибір!");
            }
        }
    }

    //Завдання1
    private static void task1FindMaxWordsLine() { // Пошук рядка з найбільшою кількістю слів у текстовому файлі
        try {
            System.out.print("Введіть шлях до вхідного текстового файлу: ");
            String path = scanner.nextLine().trim();
            List<String> lines = FileHandler.readAllLines(path); // Зчитуєм всі рядки файлу у список
            int maxWords = -1;// максимальна кількість слів
            String bestLine = ""; // найдовший рядок
            int lineNo = -1; // номер рядка у файлі
            for (int i = 0; i < lines.size(); i++) { // Перебираємо всі рядки
                String l = lines.get(i).trim();
                if (l.isEmpty()) continue; // ігноруєм порожні рядки
                String[] parts = l.split("\\s+"); // Розбиваєм по пробілам
                if (parts.length > maxWords) { // Якщо знайдено рядок з більшою кількістю слів
                    maxWords = parts.length;
                    bestLine = l;
                    lineNo = i + 1;
                }
            }
            if (maxWords < 0) { // Виводимо результат
                System.out.println("Файл порожній або немає рядків.");
            } else {
                System.out.println("Рядок з максимальною кількістю слів (рядок №" + lineNo + ", слів = " + maxWords + "):");
                System.out.println(bestLine);
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }

    // Завдання2
    private static void task2ObjectSerialization() {   
        List<Item> items = new ArrayList<>();  
        while (true) {
            System.out.println("\n--- Task2: Меню ---");
            System.out.println("1. Додати об'єкт");
            System.out.println("2. Показати всі об'єкти");
            System.out.println("3. Зберегти об'єкти у файл");
            System.out.println("4. Завантажити об'єкти з файлу");
            System.out.println("0. Вихід з Task2");
            System.out.print("Вибір: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    
                    case "1":
                        System.out.print("Назва об'єкта: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Ціна: ");
                        double price = Double.parseDouble(scanner.nextLine().trim());
                        items.add(new Item(name, price));
                        break;
                    case "2":
                        if (items.isEmpty()) System.out.println("Немає об'єктів.");
                        else for (Item it : items) System.out.println(it);
                        break;
                    case "3":
                        System.out.print("Введіть шлях для збереження файлу: ");
                        String savePath = scanner.nextLine().trim();
                        FileHandler.saveObjects(savePath, items);
                        System.out.println("Збережено.");
                        break;
                    case "4":
                        System.out.print("Введіть шлях для завантаження файлу: ");
                        String loadPath = scanner.nextLine().trim();
                        items = FileHandler.loadObjects(loadPath);
                        System.out.println("Завантажено " + items.size() + " об'єктів.");
                        break;
                    case "0":
                        return;
                    default:
                        System.out.println("Невірний вибір!");
                }
            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    // Завдання3
    private static void task3EncryptDecrypt() { // Шифрування і дешифрування файла 
    while (true) {
        System.out.println("\n--- Завданн3: Шифрування/Дешифрування ---");
        System.out.println("1. Зашифрувати текстовий файл у інший файл");
        System.out.println("2. Дешифрувати файл у текстовий файл");
        System.out.println("0. Назад");
        System.out.print("Вибір: ");
        String choice = scanner.nextLine().trim();

        try {
            switch (choice) {
                case "1": // Шифрування
                    System.out.print("Введіть шлях до вхідного файлу: "); 
                    String inputFile = scanner.nextLine().trim();
                    System.out.print("Введіть шлях до вихідного файлу (зашифрований): ");
                    String outputFile = scanner.nextLine().trim();
                    System.out.print("Введіть ключ (один символ): ");
                    char keyEnc = scanner.nextLine().charAt(0);

                    try (FileReader fr = new FileReader(inputFile); // XOR через EncryptionFilterWriter
                         EncryptionFilterWriter efw = new EncryptionFilterWriter(new FileWriter(outputFile), keyEnc)) { // Автоматично шифрує всі символи під час запису у файл
                        int c; 
                        while ((c = fr.read()) != -1) efw.write(c); // Читаємо файл посимвольно, записуємо символ у efw
                    }

                    System.out.println("Файл зашифровано у " + outputFile);
                    System.out.println("Пам'ятайте ключ: '" + keyEnc + "' для дешифрування!");
                    break;

                case "2": // Дешифрування
                    System.out.print("Введіть шлях до зашифрованого файлу: ");
                    String encryptedFile = scanner.nextLine().trim();
                    System.out.print("Введіть шлях до вихідного текстового файлу: ");
                    String decryptedFile = scanner.nextLine().trim();
                    System.out.print("Введіть ключ (один символ): ");
                    char keyDec = scanner.nextLine().charAt(0);

                    try (EncryptionFilterReader efr = new EncryptionFilterReader( //зчитаний символ буде автоматично дешифровуватися
                            new BufferedReader(new FileReader(encryptedFile)), keyDec); 
                         FileWriter fw = new FileWriter(decryptedFile)) {  //FileWriter відкриває файл у який будемо записувати розшифровані символи
                        int c;
                        while ((c = efr.read()) != -1) fw.write(c); // Зчитуємо шифрований файл посимвольно
                    }

                    System.out.println("Файл дешифровано у " + decryptedFile);
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Невірний вибір!");
            }
        } catch (IOException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}


    // Завдання4
    private static void task4CountTags() {   // Підрахунок HTML-тегів на веб-сторінці
        try {
            System.out.print("Введіть URL: ");
            String urlString = scanner.nextLine().trim();
            URL url = new URL(urlString);  // Відкриваємо веб-сторінку
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));
            Map<String, Integer> tagCounts = new HashMap<>();
            Pattern pattern = Pattern.compile("<\\s*(\\w+)"); 
            String line;
            while ((line = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    String tag = matcher.group(1).toLowerCase(); // тег у нижньому регістрі
                    tagCounts.put(tag, tagCounts.getOrDefault(tag, 0) + 1);  // Збільшуємо лічильник
                }
            }
            br.close();

            List<Map.Entry<String, Integer>> entries = new ArrayList<>(tagCounts.entrySet()); // Перетворюємо у список для сортування

            System.out.println("\n--- Теги у лексикографічному порядку ---");
            entries.sort(Map.Entry.comparingByKey());
            for (Map.Entry<String, Integer> e : entries) System.out.println(e.getKey() + " : " + e.getValue());

           // За кількістю появ
            System.out.println("\n--- Теги за зростанням частоти появи ---");
            entries.sort(Comparator.<Map.Entry<String,Integer>, Integer>comparing(e -> e.getValue())
                    .thenComparing(e -> e.getKey())); // Сортуємо список entries спочатку за значенням за зростанням, якщо значення однакові — тоді додатково сортуємо за ключем (key)
            for (Map.Entry<String, Integer> e : entries) System.out.println(e.getKey() + " : " + e.getValue()); // Виводимо всі елементи після сортування 

        } catch (IOException e) {
            System.out.println("Помилка доступу до URL: " + e.getMessage());
        }
    }
}
