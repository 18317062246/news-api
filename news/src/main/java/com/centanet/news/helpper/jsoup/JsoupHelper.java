package com.centanet.news.helpper.jsoup;

import com.centanet.news.handler.NewsException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.IOException;

/**
 * @author 邓天天
 * @date 2020/7/12 15:21
 * 工具类，不允许实例化
 */
public class JsoupHelper {
    private JsoupHelper(){}

    /**
     * 通过URL获取原始网页的DOC
     * @param url
     * @return
     */
    public static Document getDocumentByUrl(String url) {
        try {
            return Jsoup.connect(url).get();
        } catch (IOException e) {
            e.printStackTrace();
            throw new NewsException(410,"JsoupHelper类出现了异常，可能是url指定的地址无法爬取。请检查URL");
        }
    }

    /**
     * 将DOC初步处理
     * 返回的DOC不包含 Script和meta元素
     * 同时将 visibility 的hiden属性换成visible
     * @return 返回一个粗糙的doc文件
     */
    public static Document getDocumentWithoutScriptAndMeta(String url) {
        Document doc = JsoupHelper.getDocumentByUrl(url);
        // 移除script元素
        doc.getElementsByTag("script").remove();
        // 移除meta元素
        doc.getElementsByTag("meta").remove();

        // 将visibility 为隐藏的找出来，并且将其设置成visible
        Elements elements = doc.select("[style=\"visibility: hidden;\"]");
        elements.attr("style","visibility: visible;");
        
        return doc;

    }

}
