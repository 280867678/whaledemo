package com.example.whale.rule;

import android.text.TextUtils;
import android.util.Log;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class MyRule {


    public static Elements getElements(String html, String jsoup) {
//      "class.index-banner.0"
//      "@class.swiper-slide"
//		"ruleIndexOtherLink":"tag.a.0@href",

//        "ruleIndexOtherTitle":"tag.a.0@title",

//        "ruleIndexOtherCover":"tag.a.0@data-original",
        Element e = Jsoup.parse(html);
        String[] split3 = jsoup.split("@");
        if (split3.length == 3) {
//            "ruleIndex1List":"class.cbox_list.3@class.vodlist vodlist_wi list_v6 clearfix.0@tag.li",
            Elements elements = getElements(html, split3[0]);
            Elements elements2 = new Elements();
            String[] split2 = split3[1].split("\\.");
            for (Element element : elements) {
                if (split2.length == 3) {
                    if (split2[0].equals("class")) {
                        Elements element1 = element.getElementsByClass(split2[1]);
                        if (element1.size() > 0) {
                            elements2.add(element1.get(Integer.parseInt(split2[2])));
                        }

                    } else if (split2[0].equals("tag")) {
                        Elements element1 = element.getElementsByTag(split2[1]);
                        if (element1.size() > 0) {
                            elements2.add(element1.get(Integer.parseInt(split2[2])));
                        }

                    }
                } else {
                    if (split2[0].equals("class")) {
                        elements2.addAll(element.getElementsByClass(split2[1]));
                    } else if (split2[0].equals("tag")) {
                        elements2.addAll(element.getElementsByTag(split2[1]));
                    }
                }

            }
            Elements elements3 = new Elements();
            String[] split = split3[2].split("\\.");
            for (Element el : elements2) {
                if (split.length == 3) {
                    if (split[0].equals("class")) {
                        Elements element1 = el.getElementsByClass(split[1]);
                        if (element1.size() > 0) {
                            elements3.add(element1.get(Integer.parseInt(split[2])));
                        }

                    } else if (split[0].equals("tag")) {
                        Elements element1 = el.getElementsByTag(split[1]);
                        if (element1.size() > 0) {
                            elements3.add(element1.get(Integer.parseInt(split[2])));
                        }

                    }
                } else {
                    if (split[0].equals("class")) {
                        elements3.addAll(el.getElementsByClass(split[1]));
                    } else if (split[0].equals("tag")) {
                        elements3.addAll(el.getElementsByTag(split[1]));
                    }
                }
            }
            return elements3;
        } else if (split3.length == 2) {
            Elements elements = getElements(html, split3[0]);
            Elements elements2 = new Elements();
            String[] split2 = split3[1].split("\\.");
            for (Element element : elements) {

                if (split2[0].equals("class")) {
                    elements2.addAll(element.getElementsByClass(split2[1]));
                } else if (split2[0].equals("tag")) {
                    elements2.addAll(element.getElementsByTag(split2[1]));
                }
            }
            return elements2;
        } else {
//            "class.cbox_list.6@class.vodlist vodlist_wi list_v6 clearfix.0@tag.li"
            String[] split2 = jsoup.split("\\.");
            if (split2.length == 3) {
                Elements elements = new Elements();
                if (split2[0].equals("class")) {
                    Elements els = e.getElementsByClass(split2[1]);
                    if (els.size() > 0) {
                        if (els.size() == Integer.valueOf(split2[2])) {
                            elements.add(els.get(Integer.valueOf(split2[2]) - 1));
                        } else {
                            elements.add(els.get(Integer.valueOf(split2[2])));
                        }

                    }

                } else if (split2[0].equals("tag")) {
                    Elements els = e.getElementsByTag(split2[1]);
                    if (els.size() > 0) {
                        elements.add(els.get(Integer.valueOf(split2[2])));
                    }

                }
                return elements;
            } else {
                Elements elements = new Elements();
                if (split2[0].equals("class")) {
                    elements.addAll(e.getElementsByClass(split2[1]));
                } else if (split2[0].equals("tag")) {
                    elements.addAll(e.getElementsByTag(split2[1]));
                }
                return elements;
            }
        }

    }

    public static String getString(String html, String jsoup) {
//      "class.index-banner.0"
//      "@class.swiper-slide"
//		"ruleIndexOtherLink":"tag.a.0@href",

//        "ruleIndexOtherTitle":"tag.a.0@title",

//        "ruleIndexOtherCover":"tag.a.0@data-original",
        String[] split3 = jsoup.split("@");
        Elements elements = new Elements();
        List<String> list = new ArrayList<>();
        if (split3.length == 3) {
            elements.addAll(getElements(html, split3[0]));
            Elements elements1 = new Elements();
            for (Element e : elements) {
                elements1.addAll(getElements(e.toString(), split3[1]));
            }
            for (Element e : elements1) {
                list.add(e.attr(split3[2]));
            }
            return TextUtils.join(" ", list).trim();
        } else if (split3.length == 2) {
            elements.addAll(getElements(html, split3[0]));
        } else {
            if (jsoup.equals("ownText")) {
//                Log.e("XXXXXXXXXXXXXXXXXX1:", jsoup);
//                Log.e("XXXXXXXXXXXXXXXXXX2:", html);
                Element htmlElement = Jsoup.parse(html);
//                Log.e("XXXXXXXXXXXXXXXXXX3:", htmlElement.attr(jsoup));
                list.add(htmlElement.ownText());
            } else {
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                Log.e("", "GGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFDGGGGGGFFFFFFFFFD");
                if (!jsoup.isEmpty()) {
                    Log.e("XXXXXXXXXXXXXXXXXX1:", jsoup);
                    Log.e("XXXXXXXXXXXXXXXXXX2:", html);
                    Element htmlElement = Jsoup.parse(html);
                    if(html.contains("a")){
                        htmlElement = htmlElement.selectFirst("a");
                    }

                    Log.e("XXXXXXXXXXXXXXXXXX4:", jsoup);
                    Log.e("XXXXXXXXXXXXXXXXXX3:", htmlElement.attr(jsoup));
                    list.add(htmlElement.attr(jsoup));
                }

            }
        }

        for (Element element : elements) {
            if (split3[1].equals("text")) {
                list.add(element.text());
            } else {
                list.add(element.attr(split3[1]));
            }
        }
        return TextUtils.join(" ", list).trim();
    }

}
