import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlTagCounter {

    public static Map<String, Integer> countTagsFromUrl(String urlStr) throws Exception {
        StringBuilder sb = new StringBuilder();
        URL url = new URL(urlStr);
        try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line).append("\n");
        }

        String html = sb.toString();
        // знаходимо теги 
        Pattern p = Pattern.compile("<\\s*/?\\s*([a-zA-Z0-9:-]+)");
        Matcher m = p.matcher(html);
        Map<String, Integer> counts = new HashMap<>();
        while (m.find()) {
            String tag = m.group(1).toLowerCase();
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        return counts;
    }

    public static void printLexicographic(Map<String,Integer> map) {
        List<String> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);
        for (String k : keys) {
            System.out.printf("%s : %d%n", k, map.get(k));
        }
    }

    public static void printByFrequency(Map<String,Integer> map) {
        List<Map.Entry<String,Integer>> entries = new ArrayList<>(map.entrySet());
        entries.sort(new Comparator<Map.Entry<String,Integer>>() {
    @Override
    public int compare(Map.Entry<String,Integer> e1, Map.Entry<String,Integer> e2) {
        int cmp = e1.getValue().compareTo(e2.getValue());
        if (cmp != 0) return cmp;
        return e1.getKey().compareTo(e2.getKey());
    }
});
        for (Map.Entry<String,Integer> e : entries) {
            System.out.printf("%s : %d%n", e.getKey(), e.getValue());
        }
    }
}
