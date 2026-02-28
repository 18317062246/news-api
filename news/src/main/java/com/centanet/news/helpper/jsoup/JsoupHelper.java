package com.centanet.news.helpper.jsoup;

import com.centanet.news.handler.NewsException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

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
        // Elements elements = doc.select("[style=\"visibility: hidden;\"]");
        // elements.attr("style","visibility: visible;");

        // 将可见性被隐藏的节点改为可见：兼容 "visibility: hidden; opacity:0" 等组合写法
        Elements hiddenElements = doc.select("[style*=visibility]");
        for (Element element : hiddenElements) {
            String style = element.attr("style");
            if (style != null && style.toLowerCase().contains("visibility") && style.toLowerCase().contains("hidden")) {
                // 1 把 visibility:hidden 改成 visibility:visible
                String normalized = style.replaceAll("(?i)visibility\\s*:\\s*hidden", "visibility: visible");
                // 2 微信正文容器经常同时带 opacity:0，这里一并改成可见
                normalized = normalized.replaceAll("(?i)opacity\\s*:\\s*0(?:\\.0+)?", "opacity: 1");
                element.attr("style", normalized);
            }
        }
        return doc;

    }

    //正文提取:优先微信js_content 避免将页头以及页尾部分存进去
    public static String getArticleBodyHtml(Document doc, String url) {
        // 微信文章页里，正文通常在 #js_content；先走这个分支可直接去掉头尾推荐区
        if (isWechatArticle(url)) {
            Element mainContent = doc.selectFirst("#js_content");
            if (mainContent != null) {
                // outerHtml: 保留 #js_content 标签本身，前端样式兼容性更好
                return mainContent.outerHtml();
            }
        }

        // 非微信（或微信结构变化）时，优先拿语义化 article
        Element article = doc.selectFirst("article");
        if (article != null) {
            return article.outerHtml();
        }

        // 再兜底拿 body 内部 HTML
        Element body = doc.body();
        if (body != null) {
            return body.html();
        }
        // 极端情况下返回整个文档字符串，保证不返回空
        return doc.toString();
    }

    private static boolean isWechatArticle(String url) {
        // 空 URL 直接按非微信处理
        if (url == null || url.trim().isEmpty()) {
            return false;
        }
        try {
            // 优先用 URI 解析 host，避免纯字符串判断误判
            URI uri = new URI(url);
            String host = uri.getHost();
            return host != null && host.contains("mp.weixin.qq.com");
        } catch (URISyntaxException e) {
            // URL 不规范时，退化成 contains 判断，尽量保持兼容
            return url.contains("mp.weixin.qq.com");
        }
    }

}
