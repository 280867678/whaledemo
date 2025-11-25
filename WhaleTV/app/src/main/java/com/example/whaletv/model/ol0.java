package com.example.whaletv.model;

import android.text.TextUtils;

import com.orhanobut.logger.Logger;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ol0 {
    public Element SSSww;

    public ol0 SSSww(Object obj) {
        Element parse;
        if (obj instanceof Element) {
            parse = (Element) obj;
        } else {
            if (obj instanceof w51) {
                Object obj2 = ((w51) obj).SSSww;
                if (obj2 instanceof Element) {
                    parse = (Element) obj2;
                } else if (obj2 instanceof Element) {
                    obj = (Element) obj2;
                } else if (obj2 instanceof Boolean) {
                    obj = (Boolean) obj2;
                } else if (obj2 instanceof Number) {
                    obj = (Double) obj2;
                } else if (obj2 instanceof Date) {
                    obj = (Date) obj2;
                } else {
                    obj = (String) obj2;
                }
            }
            parse = Jsoup.parse(obj.toString());
        }
        this.SSSww = parse;
        return this;
    }


    public List<String> SSSww(String str) {
//        Logger.e(str,this);
        boolean z;
        String str2;
        String[] strArr;
        String[] strArr2;
        List<String> list = null;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        int i = 1;
        int i2 = 0;
        if (ao0.SSSw(str, "@CSS:")) {
            str2 = str.substring(5).trim();
            Logger.e("str2"+ str2);
            z = true;
        } else {
            str2 = str.trim().split("#")[0];
//            Logger.e("str2"+str2);
            z = false;
        }
//        Logger.e("this.SSSww.data()"+this.SSSww.data());
        if (TextUtils.isEmpty(str2)) {

            arrayList.add(this.SSSww.data());
        } else {
            String str3 = "&";
            if (str2.contains(str3)) {
                strArr = str2.split("&+");
                Logger.e("strArr"+strArr);
            } else if (str2.contains("%%")) {
                strArr = str2.split("%%");
                Logger.e("strArr"+strArr);
                str3 = "%";
            } else {
                strArr = str2.split(z ? "\\|\\|" : "\\|+");
//                Logger.e("strArr"+strArr[0]);
                str3 = "|";
            }

            ArrayList arrayList2 = new ArrayList();
            int length = strArr.length;
//            Logger.e("z"+z+"  strArr.length "+length);
            int i3 = 0;
            while (i3 < length) {
                String str4 = strArr[i3];
                if (z) {
                    int lastIndexOf = str4.lastIndexOf(64);
                    strArr2 = strArr;
                    list = SSSww(this.SSSww.select(str4.substring(i2, lastIndexOf)), str4.substring(lastIndexOf + i));
                } else {
                    strArr2 = strArr;
                    if (!TextUtils.isEmpty(str4)) {
                        Elements elements = new Elements();
                        elements.add(this.SSSww);
                        String[] split = str4.split("@");
//                        Logger.e(split[0]+" split " +split.length);
                        int i4 = 0;
                        while (i4 < split.length - 1) {
                            Elements elements2 = new Elements();
                            Iterator it = elements.iterator();
//                            int ii=0;
                            while (it.hasNext()) {
                                elements2.addAll(SSSw((Element) it.next(), split[i4]));
//                                Logger.e(" elements2 addAll "+ii+"  " +SSSw((Element) it.next(), split[i4]).toString());
//                                ii++;
                            }
//                            Logger.e(" elements2 " +elements2.toString());
                            elements.clear();
                            i4++;
                            elements = elements2;
                        }
                        if (!elements.isEmpty()) {
                            list = SSSww(elements, split[split.length - 1]);
                        }
                    }
//                    list = null;
                }
                if (list != null && !list.isEmpty()) {
                    arrayList2.add(list);
                    if (!arrayList2.isEmpty() && str3.equals("|")) {
//                        Logger.e(" arrayList2.isEmpty() " +str3.equals("|"));
                        break;
                    }
                }
                i3++;
                strArr = strArr2;
                i = 1;
                i2 = 0;
            }
            if (arrayList2.size() > 0) {
                if ("%".equals(str3)) {
                    for (int i5 = 0; i5 < ((List) arrayList2.get(0)).size(); i5++) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            List list2 = (List) it2.next();
                            if (i5 < list2.size()) {
                                arrayList.add(list2.get(i5));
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


//                for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
//                    System.out.println("Key = " + entry.getKey() + ", Value = " + entry.getValue());
//                }
                Set<Map.Entry<String, String>> entrys = hashMap.entrySet();
                for (Map.Entry entry : entrys) {
//                    Map.Entry entry = (Map.Entry)entrys;
                    str5 = str5.replaceAll((String) entry.getKey(), (String) entry.getValue());
                }
                if (str5.length() > 0) {
                    arrayList.add(str5);
                }
            }
        }else {
//            Logger.e("AnalyzeRule.getString 170：", "arrayList = null");
        }
        return arrayList;
    }


    public final List<String> SSSww(Elements elements, String str) {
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
            if (c != 0) {
                if (c == 1) {
                    Iterator it = elements.iterator();
                    while (it.hasNext()) {
                        List<TextNode> textNodes = ((Element) it.next()).textNodes();
                        for (int i = 0; i < textNodes.size(); i++) {
                            String trim = textNodes.get(i).text().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                arrayList2.add(trim);
                            }
                        }
                    }
                } else if (c == 2) {
                    Iterator it2 = elements.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Element) it2.next()).ownText());
                    }
                } else if (c == 3) {
                    elements.select("script, style").remove();
                    join = elements.html();
                } else if (c != 4) {
                    Iterator it3 = elements.iterator();
                    while (it3.hasNext()) {
                        String attr = ((Element) it3.next()).attr(str);
                        if (!TextUtils.isEmpty(attr) && !arrayList.contains(attr)) {
                            arrayList.add(attr);
                        }
                    }
                    return arrayList;
                } else {
                    join = elements.outerHtml();
                }
                join = TextUtils.join("\n", arrayList2);
            } else {
                Iterator it4 = elements.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((Element) it4.next()).text());
                }
                join = TextUtils.join("\n", arrayList2);
            }
            arrayList.add(join);
        } catch (Exception unused) {
        }
        return arrayList;
    }







    public final Elements SSSw(Element element, String str) {
        String[] strArr;
        char c;
        Object obj = null;
        Elements children = null;
        int parseInt = 0;
        int size = 0;
        Object obj2;
        char c2;
        Elements elements = new Elements();
        try {
            String[] split = str.trim().split("@");
            if (split.length > 1) {
                elements.add(element);
                for (String str2 : split) {
                    Elements elements2 = new Elements();
                    Iterator it = elements.iterator();
                    while (it.hasNext()) {
                        elements2.addAll(SSSww((Element) it.next(), str2));
                    }
                    elements.clear();
                    elements.addAll(elements2);
                }
            } else {
                String[] split2 = str.contains("~") ? str.split("~") : str.split("!");
                String[] split3 = split2[0].trim().split(">");
                String[] split4 = split3[0].trim().split("\\.");
                boolean z = split3.length > 1 && !TextUtils.isEmpty(split3[1].trim());
                if (z) {
                    strArr = split3[1].trim().split("\\.");
                    strArr[0] = strArr[0].trim();
                    List asList = Arrays.asList("class", "id", "tag", "text");
                    if (strArr.length < 2 || !asList.contains(strArr[0]) || TextUtils.isEmpty(strArr[1].trim())) {
                        c2 = 1;
                        z = false;
                    } else {
                        c2 = 1;
                    }
                    strArr[c2] = strArr[c2].trim();
                } else {
                    strArr = null;
                }
                String str3 = split4[0];
                switch (str3.hashCode()) {
                    case 3355:
                        if (str3.equals("id")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 114586:
                        if (str3.equals("tag")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3556653:
                        if (str3.equals("text")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 94742904:
                        if (str3.equals("class")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1659526655:
                        if (str3.equals("children")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c != 0) {
                    if (c == 1) {
                        children = element.getElementsByClass(split4[1]);
                        if (split4.length == 3) {
                            parseInt = Integer.parseInt(split4[2]);
                            if (parseInt < 0) {
                                size = children.size();
                            }
                            obj2 = children.get(parseInt);
                            elements.add((Element) obj2);
                            if (split2.length > 1) {
                            }
                        }
                    } else if (c == 2) {
                        children = element.getElementsByTag(split4[1]);
                        if (split4.length == 3) {
                            parseInt = Integer.parseInt(split4[2]);
                            if (parseInt < 0) {
                                size = children.size();
                            }
                            obj2 = children.get(parseInt);
                            elements.add((Element)obj2);
                            if (split2.length > 1) {
                            }
                        }
                    } else if (c == 3) {
                        children = Collector.collect(new Evaluator.Id(split4[1]), element);
                        if (split4.length == 3) {
                            parseInt = Integer.parseInt(split4[2]);
                            if (parseInt < 0) {
                                size = children.size();
                            }
                            obj2 = children.get(parseInt);
                            elements.add((Element)obj2);
                            if (split2.length > 1) {
                            }
                        }
                    } else if (c == 4) {
                        children = element.getElementsContainingOwnText(split4[1]);
                    } else if (split4.length == 3) {
                        elements.add(element.select("[" + split4[0] + "=" + split4[1] + "]").get(Integer.parseInt(split4[2])));
                        if (split2.length > 1) {
                            if (str.contains("~")) {
                                Elements elements3 = new Elements();
                                String[] split5 = split2[1].split(":");
                                for (String str4 : split5) {
                                    int parseInt2 = Integer.parseInt(str4);
                                    if (parseInt2 < 0 && elements.size() + parseInt2 >= 0) {
                                        obj = elements.get(elements.size() + parseInt2);
                                    } else if (Integer.parseInt(str4) < elements.size()) {
                                        obj = elements.get(Integer.parseInt(str4));
                                    }
                                    elements3.add((Element)obj);
                                }
                                elements.clear();
                                elements.addAll(elements3);
                            } else {
                                String[] split6 = split2[1].split(":");
                                for (String str5 : split6) {
                                    int parseInt3 = Integer.parseInt(str5);
                                    if (parseInt3 < 0 && elements.size() + parseInt3 >= 0) {
                                        elements.set(elements.size() + parseInt3, null);
                                    } else if (Integer.parseInt(str5) < elements.size()) {
                                        elements.set(Integer.parseInt(str5), null);
                                    }
                                }
                                Elements elements4 = new Elements();
                                elements4.add(null);
                                elements.removeAll(elements4);
                            }
                        }
                    } else {
                        children = element.select("[" + split4[0] + "=" + split4[1] + "]");
                    }
                    obj2 = children.get(size + parseInt);
                    elements.add((Element)obj2);
                    if (split2.length > 1) {
                    }
                } else {
                    children = element.children();
                }
                elements.addAll(children);
                if (split2.length > 1) {
                }
            }
        } catch (Exception unused) {
        }
        return elements;
    }




    public final Elements SSSww(Element element, String str) {
        String str2;
        boolean z;
        String[] strArr;
        Elements elements = new Elements();
        if (element != null && !TextUtils.isEmpty(str)) {
            new HashMap();
            if (ao0.SSSw(str, "@CSS:")) {
                str2 = str.substring(5).trim();
                z = true;
            } else {
                str2 = str.trim().split("#")[0];
                z = false;
            }
            String str3 = "&";
            if (str2.contains(str3)) {
                strArr = str2.split("&+");
            } else if (str2.contains("%")) {
                strArr = str2.split("%+");
                str3 = "%";
            } else {
                strArr = str2.split(z ? "\\|\\|" : "\\|+");
                str3 = "|";
            }
            ArrayList arrayList = new ArrayList();
            if (!z) {
                for (String str4 : strArr) {
                    Elements SSSw = SSSw(element, str4);
                    arrayList.add(SSSw);
                    if (SSSw.size() > 0 && str3.equals("|")) {
                        break;
                    }
                }
            } else {
                for (String str5 : strArr) {
                    Elements select = element.select(str5);
                    arrayList.add(select);
                    if (select.size() > 0 && str3.equals("|")) {
                        break;
                    }
                }
            }
            if (arrayList.size() > 0) {
                if ("%".equals(str3)) {
                    for (int i = 0; i < ((Elements) arrayList.get(0)).size(); i++) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Elements elements2 = (Elements) it.next();
                            if (i < elements2.size()) {
                                elements.add(elements2.get(i));
                            }
                        }
                    }
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        elements.addAll((Elements) it2.next());
                    }
                }
            }
        }
        return elements;
    }



}
