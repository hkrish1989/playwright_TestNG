package report;



import com.microsoft.playwright.Page;

public class DomExtractor {

    public static String getTrimmedBody(Page page, int maxChars) {
        try {
            String cleanHtml = (String) page.evaluate(
                "() => {" +
                "  const clone = document.body.cloneNode(true);" +
                "  clone.querySelectorAll('script, style, svg, noscript').forEach(el => el.remove());" +
                "  return clone.innerHTML.replace(/\\s+/g, ' ').trim();" +
                "}"
            );
            return cleanHtml.length() > maxChars ? cleanHtml.substring(0, maxChars) + "...[TRUNCATED]" : cleanHtml;
        } catch (Exception e) {
            return "Could not capture DOM: " + e.getMessage();
        }
    }
}
