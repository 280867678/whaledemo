package me.tvspark.rule;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;

import org.jsoup.Jsoup;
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

import me.tvspark.analyze19102.hn0;

public class Rule {










    public Element htmlElement;

    public final Elements getElements11111111111111(Element element, String str) {
//        Log.e("GGGGGGGGGGGGGGGGG:",str);
        String[] strArr;
        char c;
        Elements children = null;

        Object obj = null;
        int parseInt;
        int size;
        Element element2;
        char c2;
        Elements elements = new Elements();
        String[] split3 = str.trim().split("@");
        if (split3.length > 1) {
//            "class.stui-vodlist clearfix.0@class.stui-vodlist__box"
            for (String str2 : split3) {
                elements.addAll(getElements22222222222222(element, str2));
            }
        } else {
//                String[] split4 = str.contains("~") ? str.split("~") : str.split("!");
//                String[] split5 = split4[0].trim().split(">");
//            "class.stui-vodlist clearfix.0" +
//                    "@" +
//                    "class.stui-vodlist__box"
            String[] split6 = str.split("\\.");
//                boolean z = split5.length > 1 && !TextUtils.isEmpty(split5[1].trim());
//                Log.e("ZZZZZZZZZZZZZZ:", String.valueOf(z));
//                Log.e("ZZZZZZZZZZZZZZ111111split4[0]:", split4[0]);
////                Log.e("ZZZZZZZZZZZZZZ111111split4[1]:", split4[1]);
//                Log.e("ZZZZZZZZZZZZZZ222222split5[0]):", split5[0]);
//                Log.e("ZZZZZZZZZZZZZZ222222split6[0]):", split6[0]);
//
//                Log.e("ZZZZZZZZZZZZZZ333333:", String.valueOf(z));

            String str3 = split6[0];
            if (str3.equals("children")) {
                children = element.children();
                elements.addAll(children);
            } else if (str3.equals("class")) {


//                children = element.getElementsByClass(split6[1]);
                if (split6.length == 3) {
                    elements.add(element.getElementsByClass(split6[1]).get(Integer.parseInt(split6[2])));

                } else {
                    elements.addAll(element.getElementsByClass(split6[1]));
                }
            } else if (str3.equals("tag")) {
                children = element.getElementsByTag(split6[1]);
                if (split6.length == 3) {
                    elements.add(element.getElementsByTag(split6[1]).get(Integer.parseInt(split6[2])));

                } else {
                    elements.addAll(element.getElementsByTag(split6[1]));
                }
            } else if (!str3.equals("id")) {
                if (str3.equals("text")) {
//                    children = element.getElementsContainingOwnText(split6[1]);
                    elements.addAll(element.getElementsContainingOwnText(split6[1]));

                } else if (split6.length == 3) {
                    elements.add(element.select("[" + split6[0] + "=" + split6[1] + "]").get(Integer.parseInt(split6[2])));
                } else {
                    elements.addAll(element.select("[" + split6[0] + "=" + split6[1] + "]"));
                }

            } else {
                children = Collector.collect(new Evaluator.Id(split6[1]), element);
                if (split6.length == 3) {
                    parseInt = Integer.parseInt(split6[2]);
                    if (parseInt < 0) {
                        size = children.size();
                        element2 = children.get(size + parseInt);
                        elements.add(element2);
                    }
                    else {
                        Log.e("parseInt:", String.valueOf(parseInt));
                        Log.e("children:", String.valueOf(children.size()));
                        if(children.size() != 0){
                            if(parseInt == 0){



                                element2 = children.get(parseInt);
                            }else {
                                element2 = children.get(parseInt-1);
                            }

                            elements.add(element2);
                        }
                    }
//                    element2 = children.get(parseInt);
//                    elements.add(element2);
                } else {
                    elements.addAll(children);
                }
            }

        }

        return elements;
    }


    public final Elements getElements22222222222222(Element element, String str) {
        Elements elements = new Elements();
        if (element != null && !TextUtils.isEmpty(str)) {
            Elements elements1 = getElements11111111111111(element, str);
                elements.addAll(elements1);
        }
        return elements;

    }

//    int iii=100;
//    public final Elements getElements33333333333(Elements elements, String[] strArr) {
//        if (strArr == null || strArr.length < 2) {
//            return elements;
//        }
//        Elements elements2 = new Elements();
//        Iterator<Element> it = elements.iterator();
//        while (it.hasNext()) {
//            Element next = it.next();
//            boolean z = false;
//            String str = strArr[0];
//            char c = 65535;
//            int hashCode = str.hashCode();
//            if (hashCode != 3355) {
//                if (hashCode != 114586) {
//                    if (hashCode != 3556653) {
//                        if (hashCode == 94742904 && str.equals("class")) {
//                            c = 0;
//                        }
//                    } else if (str.equals("text")) {
//                        c = 3;
//                    }
//                } else if (str.equals("tag")) {
//                    c = 2;
//                }
//            } else if (str.equals("id")) {
//                c = 1;
//            }
//            if (c == 0 ? next.getElementsByClass(strArr[1]).size() > 0 : !(c == 1 ? next.getElementById(strArr[1]) == null : c == 2 ? next.getElementsByTag(strArr[1]).size() <= 0 : c != 3 || next.getElementsContainingOwnText(strArr[1]).size() <= 0)) {
//                z = true;
//                Log.e("iiiiIIIIIIIIIIIIIII:", String.valueOf(iii));
//            }
//            if (z) {
//                elements2.add(next);
//            }
//        }
//        iii++;
//        return elements2;
//    }

    public final List<String> getListString(Elements elements, String str) {
        String join;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        char c = 65535;
        try {
            switch (str.hashCode()) {
                case -1055246893:
                    if (str.equals("ownText")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1053421180:
                    if (str.equals("textNodes")) {
                        c = 1;
                        break;
                    }
                    break;
                case 96673:
                    if (str.equals("all")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3213227:
                    if (str.equals("html")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3556653:
                    if (str.equals("text")) {
                        c = 0;
                        break;
                    }
                    break;
            }
        } catch (Exception unused) {
        }
        if (c == 0) {
            Iterator<Element> it = elements.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().text());
            }
        } else if (c == 1) {
            Iterator<Element> it2 = elements.iterator();
            while (it2.hasNext()) {
                List<TextNode> textNodes = it2.next().textNodes();
                for (int i = 0; i < textNodes.size(); i++) {
                    String trim = textNodes.get(i).text().trim();
                    if (!TextUtils.isEmpty(trim)) {
                        arrayList2.add(trim);
                    }
                }
            }
        } else if (c != 2) {
            if (c == 3) {
                elements.select("script, style").remove();
                join = elements.html();
            } else if (c != 4) {
                Iterator<Element> it3 = elements.iterator();
                while (it3.hasNext()) {
                    String attr = it3.next().attr(str);
                    if (!TextUtils.isEmpty(attr) && !arrayList.contains(attr)) {
                        arrayList.add(attr);
                    }
                }
                return arrayList;
            } else {
                join = elements.outerHtml();
            }
            arrayList.add(join);
            return arrayList;
        } else {
            Iterator<Element> it4 = elements.iterator();
            while (it4.hasNext()) {
                arrayList2.add(it4.next().ownText());
            }
        }
        join = TextUtils.join("\n", arrayList2);
        arrayList.add(join);
        return arrayList;
    }

    public List<String> getListString222222222222222(String str) {
        String str2;
        boolean z;
        String[] split;
        String[] strArr;
        List<String> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        int i = 1;
        int i2 = 0;
//        if (sp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, "@CSS:")) {
////            Log.e("","CSSCSSCSSCSSCSSCSSCSSCSSCSSCSSCSS");
//            str2 = str.substring(5).trim();
//            z = true;
//        } else {
        str2 = str.trim().split("#")[0];
        z = false;
//            Log.e("######################",str2);
//        }
        if (TextUtils.isEmpty(str2)) {
            arrayList.add(this.htmlElement.data());
        } else {
            String str3 = "&";
            if (str2.contains("&")) {
                split = str2.split("&+");
            } else if (str2.contains("%%")) {
                split = str2.split("%%");
                str3 = "%";
            } else {
                split = str2.split(z ? "\\|\\|" : "\\|+");
                str3 = "|";
            }
            ArrayList arrayList2 = new ArrayList();
            int length = split.length;
            int i3 = 0;
            while (i3 < length) {
                String str4 = split[i3];
                if (z) {
                    int lastIndexOf = str4.lastIndexOf(64);
                    strArr = split;
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getListString(this.htmlElement.select(str4.substring(i2, lastIndexOf)), str4.substring(lastIndexOf + i));
                } else {
                    strArr = split;
                    if (!TextUtils.isEmpty(str4)) {
                        Elements elements = new Elements();
                        elements.add(this.htmlElement);
                        String[] split2 = str4.split("@");
                        int i4 = 0;
                        while (i4 < split2.length - 1) {
                            Elements elements2 = new Elements();
                            Iterator<Element> it = elements.iterator();
                            while (it.hasNext()) {
                                elements2.addAll(getElements11111111111111(it.next(), split2[i4]));
                            }
//                            Log.e("XXXXXXXXXXXX:",elements.toString());
                            elements.clear();
                            i4++;
                            elements = elements2;
                        }
                        if (!elements.isEmpty()) {
                            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getListString(elements, split2[split2.length - 1]);
                        }
                    }
//                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
                }
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null && !Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.isEmpty()) {
                    arrayList2.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                    if (!arrayList2.isEmpty() && str3.equals("|")) {
                        break;
                    }
                }
                i3++;
                split = strArr;
                i = 1;
                i2 = 0;
            }
            if (arrayList2.size() > 0) {
                if ("%".equals(str3)) {
                    for (int i5 = 0; i5 < ((List) arrayList2.get(0)).size(); i5++) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            List list = (List) it2.next();
                            if (i5 < list.size()) {
                                arrayList.add(list.get(i5));
                            }
                        }
                    }
                } else {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList.addAll((List) it3.next());
                    }
                }
            }
        }
        if (!hashMap.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList);
            arrayList.clear();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                String str5 = (String) it4.next();
                Set<Map.Entry<String, String>> entrys = hashMap.entrySet();
                for (Map.Entry entry : entrys) {
                    str5 = str5.replaceAll((String) entry.getKey(), (String) entry.getValue());
                }
                if (str5.length() > 0) {
                    arrayList.add(str5);
                }
            }
        }
        return arrayList;
    }





    public Rule setHtmlElement(Object obj) {
        this.htmlElement = Jsoup.parse(obj.toString());
        return this;
    }



































}
