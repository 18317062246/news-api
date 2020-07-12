package com.centanet.news.helpper.jsoup;

import com.centanet.news.handler.NewsException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;

/**
 * @author 邓天天
 * @date 2020/7/12 15:21
 * 工具类，不允许实例化
 */
public class JsoupHelper {
    private JsoupHelper(){}
    public static Document getDocumentByUrl(String url) {
        try {
            return Jsoup.connect(url).get();
        } catch (IOException e) {
            e.printStackTrace();
            throw new NewsException(410,"JsoupHelper类出现了异常，可能是url指定的地址无法爬取。请检查URL");
        }
    }

}
