import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Grabs the example input from the puzzle page: the first code block after the word "example".
 * Usage: java tools/FetchExample.java <year> <day> <outFile> <userAgent>
 * Reads the session cookie from AOC_SESSION (optional, the puzzle page is public).
 */
public class FetchExample {
    private static final Pattern CODE_BLOCK = Pattern.compile("<pre><code>(.*?)</code></pre>", Pattern.DOTALL);

    public static void main(String[] args) throws Exception {
        String year = args[0], day = args[1];
        Path out = Path.of(args[2]);

        var request = HttpRequest.newBuilder(URI.create("https://adventofcode.com/" + year + "/day/" + day))
                .header("User-Agent", args[3]);
        String session = System.getenv("AOC_SESSION");
        if (session != null && !session.isBlank()) {
            request.header("Cookie", "session=" + session);
        }

        HttpResponse<String> response = HttpClient.newHttpClient().send(request.build(), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            System.out.println("Could not load the puzzle page (HTTP " + response.statusCode() + "), paste the example into " + out + " manually.");
            return;
        }

        String html = response.body();
        int exampleAt = html.toLowerCase().indexOf("example");
        Matcher m = CODE_BLOCK.matcher(html);
        if (!(exampleAt >= 0 && m.find(exampleAt)) && !m.find(0)) {
            System.out.println("No example found on the page, paste it into " + out + " manually.");
            return;
        }

        String example = unescape(m.group(1).replaceAll("<[^>]+>", "")).replaceAll("\\n+$", "");
        Files.writeString(out, example + "\n");

        var lines = example.lines().toList();
        System.out.println("Saved example -> " + out + " (" + lines.size() + " lines). Double-check it's the right one:");
        lines.stream().limit(5).forEach(l -> System.out.println("  | " + l));
        if (lines.size() > 5) System.out.println("  | ...");
    }

    private static String unescape(String s) {
        return s.replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"")
                .replace("&#39;", "'").replace("&apos;", "'").replace("&amp;", "&");
    }
}
