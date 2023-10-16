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
public class JsoupHelper{
    /**
     * 通过URL获取原始网页的DOC
     * @param url 需要抓取的网页
     * @return 返回一个document对象
     */
    public static Document getDocumentByUrl(String url) {
        try {
            return Jsoup.connect(url).get();
        } catch (IllegalArgumentException | IOException e) {
            throw new NewsException(410,"该URL: "+url+" 无法爬取。请检查URL", e);
        }
    }


    public static String getFirstImage(Document document) {
        Elements imgs = document.select("meta[property=\"og:image\"]");
        if (!imgs.isEmpty()) {
            return imgs.get(0).attr("content");
        }
        return null;
    }

    /**
     * 将DOC初步处理
     * 返回的DOC不包含 Script和meta元素
     * 同时将 visibility 的hiden属性换成visible
     * @return 返回一个粗糙的doc文件
     */
    public static Document getDocumentWithoutScriptAndMeta(Document doc) {

        // 移除script元素
        doc.getElementsByTag("script").remove();
        // 移除meta元素
        doc.getElementsByTag("meta").remove();
        //移除标题
        doc.getElementsByTag("h2").remove();
        doc.getElementsByTag("h1").remove();
        doc.getElementsByTag("h3").remove();
        // 将visibility 为隐藏的找出来，并且将其设置成visible
        Elements elements = doc.select("[style=\"visibility: hidden;\"]");
        elements.attr("style","visibility: visible;");

        return doc;

    }

}
