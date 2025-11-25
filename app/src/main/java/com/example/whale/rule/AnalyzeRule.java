package com.example.whale.rule;

import android.text.TextUtils;
import android.util.Log;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AnalyzeRule {
    public Element htmlElement;

    public AnalyzeRule setContent(String content) {
        this.htmlElement = Jsoup.parse(content);
        return this;
    }
//    public Elements Elements(String html,String jsoup){
//
//    }


//    "ruleIndexBannerList":      "class.stui-vodlist clearfix.0@class.stui-vodlist__box",
//            "ruleIndex1List":   "class.stui-vodlist clearfix.2@tag.li",
//            "ruleIndex2List":   "class.stui-vodlist clearfix.1@tag.li",
//            "ruleIndex3List":   "class.stui-vodlist clearfix.4@tag.li",
//            "ruleIndex4List":   "class.stui-vodlist clearfix.3@tag.li",
//        "ruleIndexOtherTitle":              "tag.a.0@title",
//                "ruleIndexOtherCover":      "tag.a.0@data-original",
//                "ruleIndexOtherActor":      "class.pic-text text-right.0@text",
//                "ruleIndexOtherLink":       "tag.a.0@href",
//                Elements elements = new Elements();
    public Elements getElements(String html, String jsoup) {

        String[] split3 = jsoup.trim().split("@");
        if (split3.length > 1) {
            Elements elements = new Elements();
            for (String str2 : split3) {
                elements.addAll(getElements(html, str2));
            }
            return elements;
        } else {
            Elements elements = new Elements();
            Element element = Jsoup.parse(html);
            String[] split6 = jsoup.split("\\.");


            String str3 = split6[0];
            if (str3.equals("class")) {

                if (split6.length == 3) {
                    if(element.getElementsByClass(split6[1]).size() > 0){
                        elements.add(element.getElementsByClass(split6[1]).get(Integer.parseInt(split6[2])));
                    }


                } else {
                    elements.addAll(element.getElementsByClass(split6[1]));
                }
            } else if (str3.equals("tag")) {
                if (split6.length == 3) {
                    for (String str:split6) {
                        Log.e("ASDS:",str);
                    }
                    Log.e("DFSSA",split6.toString());
                    if(element.getElementsByClass(split6[1]).size()>0){
                        elements.add(element.getElementsByClass(split6[1]).get(Integer.parseInt(split6[2])));
                    }else {
                        if(element.select(split6[1]).size() > 0){
                            elements.add(element.select(split6[1]).get(Integer.parseInt(split6[2])));
                        }

                    }


                } else {
                    elements.addAll(element.select(split6[1]));
                }
            }

            return elements;
        }


    }






    public String getString(String html,String jsoup) {
        List<String> strings = new ArrayList<>();
//        Elements elements = getElements(html, jsoup);
//        for (Element e:elements) {
//            strings.add(e.toString());
//        }
//        "ruleIndexOtherTitle":              "tag.a.0@title",
//                "ruleIndexOtherCover":      "tag.a.0@data-original",
//                "ruleIndexOtherActor":      "class.pic-text text-right.0@text",
//                "ruleIndexOtherLink":       "tag.a.0@href",
//                Elements elements = new Elements();
        String[] split3 = jsoup.trim().split("@");
        if (split3.length > 1) {
//            Elements elements1 = new Elements();
            for (String str2 : split3) {
                Element element = Jsoup.parse(html);
                String[] split6 = str2.split("\\.");
                if(split6.length == 3){
                    Elements elements = getElements(html, jsoup);
                    for (Element e:elements) {
                        strings.add(e.toString());
                    }

                }else {
//                    Elements elements = new Elements();
//                    elements.addAll(element.select(split6[0]));
                    List<TextNode> t = element.textNodes();


                    for (TextNode e:t) {
                        strings.add(e.toString());
                    }
                }

            }
        }



        return TextUtils.join(" ", strings).trim();
    }



}
