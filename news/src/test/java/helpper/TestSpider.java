package helpper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/**
 * @Author: wbdengtt
 * @Date: 2020/7/10 10:40
 */
public class TestSpider {

    public void run() throws IOException {
        // File input = new File("D:\\workproject\\demo\\education\\src\\test\\java\\helpper\\input.html");
        String url = "https://mp.weixin.qq.com/s/TklYL6FlLUkmFq2s_LwyEA";
        Document doc = Jsoup.connect(url).get();
        doc.getElementsByTag("script").remove();
        doc.getElementsByTag("meta").remove();
        //
        //doc.getElementsByAttributeValueContaining("style","visibility: hidden;");
       // Elements e = doc.getElementsByAttributeValue("style","visibility: hidden;");
        //Element e2 = doc.attr("style","visibility: hidden;");

        Elements elements = doc.select("[style=\"visibility: hidden;\"]");
        elements.attr("style","visibility: visible;");

        //System.out.println(elements);
        //System.out.println();
        //System.out.println(e2);
        //e.remove();
        System.out.println(doc);
        /*Elements ul  = doc.getElementsByClass("weaul");
        String text = ul.text();
        String[] temp = text.split(" ");*/

        //System.out.println(ul.text());

        //System.out.println(ul);
       /*Element head = doc.getElementById("head");
        head.removeAttr("meta");
        head.removeAttr("script");
        System.out.println(doc);*/
        /*doc.title();
        doc.body();
        doc.
        System.out.println(doc.head());*/
    }

}
