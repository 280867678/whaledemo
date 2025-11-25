package me.tvspark.analyze19102;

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
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class hn0 {
//    public Element htmlElement;
//
//    /* JADX WARN: Code restructure failed: missing block: B:69:0x0182, code lost:
//        if (r11 != false) goto L92;
//     */
//    /*
//        Code decompiled incorrectly, please refer to instructions dump.
//    */
//    public final Elements getElements11111111111111(Element element, String str) {
////        Log.e("GGGGGGGGGGGGGGGGG:",str);
//        String[] strArr;
//        char c;
//        Elements children = null;
//
//        Object obj = null;
//        int parseInt = 0;
//        int size;
//        Element element2 = null;
//        char c2;
//        Elements elements = new Elements();
//            String[] split3 = str.trim().split("@");
//            if (split3.length > 1) {
//                elements.add(element);
//                for (String str2 : split3) {
//                    Elements elements2 = new Elements();
//                    Iterator it = elements.iterator();
//                    while (it.hasNext()) {
//                        elements2.addAll(getElements22222222222222((Element) it.next(), str2));
//                    }
//                    elements.clear();
//                    elements.addAll(elements2);
//                }
//            } else {
//                String[] split4 = str.contains("~") ? str.split("~") : str.split("!");
//                String[] split5 = split4[0].trim().split(">");
//                String[] split6 = split5[0].trim().split("\\.");
//                boolean z = split5.length > 1 && !TextUtils.isEmpty(split5[1].trim());
//                Log.e("ZZZZZZZZZZZZZZ:", String.valueOf(z));
//                Log.e("ZZZZZZZZZZZZZZ111111split4[0]:", split4[0]);
////                Log.e("ZZZZZZZZZZZZZZ111111split4[1]:", split4[1]);
//                Log.e("ZZZZZZZZZZZZZZ222222split5[0]):", split5[0]);
//                Log.e("ZZZZZZZZZZZZZZ222222split6[0]):", split6[1]);
//
//                Log.e("ZZZZZZZZZZZZZZ333333:", String.valueOf(z));
//                if (z) {
//                    strArr = split5[1].trim().split("\\.");
//                    strArr[0] = strArr[0].trim();
//                    List asList = Arrays.asList("class", "id", "tag", "text");
//                    if (strArr.length >= 2 && asList.contains(strArr[0]) && !TextUtils.isEmpty(strArr[1].trim())) {
//                        c2 = 1;
//                        strArr[c2] = strArr[c2].trim();
//                    }
//                    c2 = 1;
//                    z = false;
//                    strArr[c2] = strArr[c2].trim();
//                } else {
//                    strArr = null;
//                }
//                String str3 = split6[0];
//                switch (str3.hashCode()) {
//                    case 3355:
//                        if (str3.equals("id")) {
//                            c = 3;
//                            break;
//                        }
//                        c = 65535;
//                        break;
//                    case 114586:
//                        if (str3.equals("tag")) {
//                            c = 2;
//                            break;
//                        }
//                        c = 65535;
//                        break;
//                    case 3556653:
//                        if (str3.equals("text")) {
//                            c = 4;
//                            break;
//                        }
//                        c = 65535;
//                        break;
//                    case 94742904:
//                        if (str3.equals("class")) {
//                            c = 1;
//                            break;
//                        }
//                        c = 65535;
//                        break;
//                    case 1659526655:
//                        if (str3.equals("children")) {
//                            c = 0;
//                            break;
//                        }
//                        c = 65535;
//                        break;
//                    default:
//                        c = 65535;
//                        break;
//                }
//                if (c == 0) {
//                    children = element.children();
//                    if (z) {
//
//                        children = getElements33333333333(children, strArr);
//                    }
//                    elements.addAll(children);
//                } else if (c == 1) {
//                    children = element.getElementsByClass(split6[1]);
//                    Log.e("AAAAAAAAAAAAAAAA111111!2:", String.valueOf(parseInt));
//                    Log.e("AAAAAAAAAAAAAAAA1111111!3:", String.valueOf(children.size()));
//                    if (split6.length == 3) {
//                        parseInt = Integer.parseInt(split6[2]);
//                        if (parseInt < 0) {
//                            size = children.size();
//                            element2 = children.get(size + parseInt);
//                            elements.add(element2);
//                        }else if(parseInt == 0){
//                            if(children.size() ==0){
//                                element2 = children.get(parseInt);
//                            }else {
//                                elements.add(element2);
//                            }
//
//
//                        }else {
//                            element2 = children.get(parseInt-1);
//                            elements.add(element2);
//                        }
//
//                    } else {
//                        if (z) {
//                            children = getElements33333333333(children, strArr);
//                        }
//                        elements.addAll(children);
//                    }
//                } else if (c == 2) {
//                    children = element.getElementsByTag(split6[1]);
//                    if (split6.length == 3) {
//                        parseInt = Integer.parseInt(split6[2]);
////                        Log.e("AAAAAAAAAAAAAAAA!1:", String.valueOf(children));
//                        Log.e("AAAAAAAAAAAAAAAA222222!2:", String.valueOf(parseInt));
//                        Log.e("AAAAAAAAAAAAAAAA2222222!3:", String.valueOf(children.size()));
//                        if (parseInt < 0) {
//                            size = children.size();
//                            element2 = children.get(size + parseInt);
//                            elements.add(element2);
//                        }else if(parseInt == 0){
//                            element2 = children.get(parseInt);
//                            elements.add(element2);
//                        }else {
//                            element2 = children.get(parseInt-1);
//                            elements.add(element2);
//                        }
//
//
//
//                    } else {
//                        if (z) {
//                            children = getElements33333333333(children, strArr);
//                        }
//                        elements.addAll(children);
//                    }
//                } else if (c != 3) {
//                    if (c == 4) {
//                        children = element.getElementsContainingOwnText(split6[1]);
//                    } else if (split6.length == 3) {
//                        elements.add(element.select("[" + split6[0] + "=" + split6[1] + "]").get(Integer.parseInt(split6[2])));
//                    } else {
//                        children = element.select("[" + split6[0] + "=" + split6[1] + "]");
//                    }
//                    elements.addAll(children);
//                } else {
//                    children = Collector.collect(new Evaluator.Id(split6[1]), element);
//                    if (split6.length == 3) {
//                        parseInt = Integer.parseInt(split6[2]);
//                        if (parseInt < 0) {
//                            size = children.size();
//                            element2 = children.get(size + parseInt);
//                            elements.add(element2);
//                        }
//                        element2 = children.get(parseInt);
//                        elements.add(element2);
//                    } else {
//                        if (z) {
//                            children = getElements33333333333(children, strArr);
//                        }
//                        elements.addAll(children);
//                    }
//                }
//                if (split4.length > 1) {
//                    if (str.contains("~")) {
//                        Elements elements3 = new Elements();
//                        for (String str4 : split4[1].split(":")) {
//                            int parseInt2 = Integer.parseInt(str4);
//                            if (parseInt2 < 0 && elements.size() + parseInt2 >= 0) {
//                                obj = elements.get(elements.size() + parseInt2);
//                            } else if (Integer.parseInt(str4) < elements.size()) {
//                                obj = elements.get(Integer.parseInt(str4));
//                            }
//                            elements3.add((Element)obj);
//                        }
//                        elements.clear();
//                        elements.addAll(elements3);
//                    } else {
//                        for (String str5 : split4[1].split(":")) {
//                            int parseInt3 = Integer.parseInt(str5);
//                            if (parseInt3 < 0 && elements.size() + parseInt3 >= 0) {
//                                elements.set(elements.size() + parseInt3, null);
//                            } else if (Integer.parseInt(str5) < elements.size()) {
//                                elements.set(Integer.parseInt(str5), null);
//                            }
//                        }
//                        Elements elements4 = new Elements();
//                        elements4.add(null);
//                        elements.removeAll(elements4);
//                    }
//                }
//            }
//
//        return elements;
//    }
//
//    @SuppressLint("LongLogTag")
//    public final Elements getElements22222222222222(Element element, String str) {
//
//        String str2;
//        boolean z;
//        String[] split;
//        Elements elements = new Elements();
//        if (element != null && !TextUtils.isEmpty(str)) {
//            new HashMap();
//            if (sp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, "@CSS:")) {
//                str2 = str.substring(5).trim();
//                z = true;
//            } else {
//                str2 = str.trim().split("#")[0];
//                z = false;
//            }
//            String str3 = "&";
//            if (str2.contains("&")) {
//                split = str2.split("&+");
//            } else if (str2.contains("%")) {
//                split = str2.split("%+");
//                str3 = "%";
//            } else {
//                split = str2.split(z ? "\\|\\|" : "\\|+");
//                str3 = "|";
//            }
//            ArrayList arrayList = new ArrayList();
//            if (!z) {
//                for (String str4 : split) {
//                    Log.e("DFEEEEEEEEEEEEEEEEEEEEE111111111111111:",str4);
//                    Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getElements11111111111111(element, str4);
//                    arrayList.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//                    if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0 && str3.equals("|")) {
//                        break;
//                    }
//                }
//            } else {
//                for (String str5 : split) {
//                    Elements select = element.select(str5);
//                    arrayList.add(select);
//                    if (select.size() > 0 && str3.equals("|")) {
//                        break;
//                    }
//                }
//            }
//            if (arrayList.size() > 0) {
//                if ("%".equals(str3)) {
//                    for (int i = 0; i < ((Elements) arrayList.get(0)).size(); i++) {
//                        Iterator it = arrayList.iterator();
//                        while (it.hasNext()) {
//                            Elements elements2 = (Elements) it.next();
//                            if (i < elements2.size()) {
//                                elements.add(elements2.get(i));
//                            }
//                        }
//                    }
//                } else {
//                    Iterator it2 = arrayList.iterator();
//                    while (it2.hasNext()) {
//                        elements.addAll((Elements) it2.next());
//                    }
//                }
//            }
//        }
//        Log.e("getElements22222222222222elements elements.size()+str:"+elements.size(), String.valueOf(str));
//        for (int i=0;i<elements.size();i++){
//            Log.e("getElements22222222222222elements:"+i, String.valueOf(elements.get(i)));
//        }
//        return elements;
//    }
//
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
//            }
//            if (z) {
//                elements2.add(next);
//            }
//        }
//        return elements2;
//    }
//
//    public final List<String> getListString(Elements elements, String str) {
//        String join;
//        ArrayList arrayList = new ArrayList();
//        ArrayList arrayList2 = new ArrayList();
//        char c = 65535;
//        try {
//            switch (str.hashCode()) {
//                case -1055246893:
//                    if (str.equals("ownText")) {
//                        c = 2;
//                        break;
//                    }
//                    break;
//                case -1053421180:
//                    if (str.equals("textNodes")) {
//                        c = 1;
//                        break;
//                    }
//                    break;
//                case 96673:
//                    if (str.equals("all")) {
//                        c = 4;
//                        break;
//                    }
//                    break;
//                case 3213227:
//                    if (str.equals("html")) {
//                        c = 3;
//                        break;
//                    }
//                    break;
//                case 3556653:
//                    if (str.equals("text")) {
//                        c = 0;
//                        break;
//                    }
//                    break;
//            }
//        } catch (Exception unused) {
//        }
//        if (c == 0) {
//            Iterator<Element> it = elements.iterator();
//            while (it.hasNext()) {
//                arrayList2.add(it.next().text());
//            }
//        } else if (c == 1) {
//            Iterator<Element> it2 = elements.iterator();
//            while (it2.hasNext()) {
//                List<TextNode> textNodes = it2.next().textNodes();
//                for (int i = 0; i < textNodes.size(); i++) {
//                    String trim = textNodes.get(i).text().trim();
//                    if (!TextUtils.isEmpty(trim)) {
//                        arrayList2.add(trim);
//                    }
//                }
//            }
//        } else if (c != 2) {
//            if (c == 3) {
//                elements.select("script, style").remove();
//                join = elements.html();
//            } else if (c != 4) {
//                Iterator<Element> it3 = elements.iterator();
//                while (it3.hasNext()) {
//                    String attr = it3.next().attr(str);
//                    if (!TextUtils.isEmpty(attr) && !arrayList.contains(attr)) {
//                        arrayList.add(attr);
//                    }
//                }
//                return arrayList;
//            } else {
//                join = elements.outerHtml();
//            }
//            arrayList.add(join);
//            return arrayList;
//        } else {
//            Iterator<Element> it4 = elements.iterator();
//            while (it4.hasNext()) {
//                arrayList2.add(it4.next().ownText());
//            }
//        }
//        join = TextUtils.join("\n", arrayList2);
//        arrayList.add(join);
//        return arrayList;
//    }
//
//    public List<String> getListString222222222222222(String str) {
//        String str2;
//        boolean z;
//        String[] split;
//        String[] strArr;
//        List<String> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
//        ArrayList arrayList = new ArrayList();
//        if (TextUtils.isEmpty(str)) {
//            return arrayList;
//        }
//        HashMap hashMap = new HashMap();
//        int i = 1;
//        int i2 = 0;
//        if (sp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, "@CSS:")) {
////            Log.e("","CSSCSSCSSCSSCSSCSSCSSCSSCSSCSSCSS");
//            str2 = str.substring(5).trim();
//            z = true;
//        } else {
//            str2 = str.trim().split("#")[0];
//            z = false;
////            Log.e("######################",str2);
//        }
//        if (TextUtils.isEmpty(str2)) {
//            arrayList.add(this.htmlElement.data());
//        } else {
//            String str3 = "&";
//            if (str2.contains("&")) {
//                split = str2.split("&+");
//            } else if (str2.contains("%%")) {
//                split = str2.split("%%");
//                str3 = "%";
//            } else {
//                split = str2.split(z ? "\\|\\|" : "\\|+");
//                str3 = "|";
//            }
//            ArrayList arrayList2 = new ArrayList();
//            int length = split.length;
//            int i3 = 0;
//            while (i3 < length) {
//                String str4 = split[i3];
//                if (z) {
//                    int lastIndexOf = str4.lastIndexOf(64);
//                    strArr = split;
//                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getListString(this.htmlElement.select(str4.substring(i2, lastIndexOf)), str4.substring(lastIndexOf + i));
//                } else {
//                    strArr = split;
//                    if (!TextUtils.isEmpty(str4)) {
//                        Elements elements = new Elements();
//                        elements.add(this.htmlElement);
//                        String[] split2 = str4.split("@");
//                        int i4 = 0;
//                        while (i4 < split2.length - 1) {
//                            Elements elements2 = new Elements();
//                            Iterator<Element> it = elements.iterator();
//                            while (it.hasNext()) {
//                                elements2.addAll(getElements11111111111111(it.next(), split2[i4]));
//                            }
////                            Log.e("XXXXXXXXXXXX:",elements.toString());
//                            elements.clear();
//                            i4++;
//                            elements = elements2;
//                        }
//                        if (!elements.isEmpty()) {
//                            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getListString(elements, split2[split2.length - 1]);
//                        }
//                    }
////                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;
//                }
//                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null && !Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.isEmpty()) {
//                    arrayList2.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//                    if (!arrayList2.isEmpty() && str3.equals("|")) {
//                        break;
//                    }
//                }
//                i3++;
//                split = strArr;
//                i = 1;
//                i2 = 0;
//            }
//            if (arrayList2.size() > 0) {
//                if ("%".equals(str3)) {
//                    for (int i5 = 0; i5 < ((List) arrayList2.get(0)).size(); i5++) {
//                        Iterator it2 = arrayList2.iterator();
//                        while (it2.hasNext()) {
//                            List list = (List) it2.next();
//                            if (i5 < list.size()) {
//                                arrayList.add(list.get(i5));
//                            }
//                        }
//                    }
//                } else {
//                    Iterator it3 = arrayList2.iterator();
//                    while (it3.hasNext()) {
//                        arrayList.addAll((List) it3.next());
//                    }
//                }
//            }
//        }
//        if (!hashMap.isEmpty()) {
//            ArrayList arrayList3 = new ArrayList(arrayList);
//            arrayList.clear();
//            Iterator it4 = arrayList3.iterator();
//            while (it4.hasNext()) {
//                String str5 = (String) it4.next();
//                Set<Map.Entry<String, String>> entrys = hashMap.entrySet();
//                for (Map.Entry entry : entrys) {
//                    str5 = str5.replaceAll((String) entry.getKey(), (String) entry.getValue());
//                }
//                if (str5.length() > 0) {
//                    arrayList.add(str5);
//                }
//            }
//        }
//        return arrayList;
//    }
//
//
//
//
//
//    public hn0 setHtmlElement(Object obj) {
//        Element parse;
//        if (obj instanceof Element) {
//            parse = (Element) obj;
//        } else {
//            if (obj instanceof r71) {
//                Object obj2 = ((r71) obj).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                if (obj2 instanceof Element) {
//                    parse = (Element) obj2;
//                } else if (obj2 instanceof Element) {
//                    obj = (Element) obj2;
//                } else if (obj2 instanceof Boolean) {
//                    obj = (Boolean) obj2;
//                } else if (obj2 instanceof Number) {
//                    obj = (Double) obj2;
//                } else if (obj2 instanceof Date) {
//                    obj = (Date) obj2;
//                } else {
//                    obj = (String) obj2;
//                }
//            }
//            parse = Jsoup.parse(obj.toString());
//        }
//        this.htmlElement = parse;
//        return this;
//    }
//
//
//
//
//
//
//
//
//
//
//
//
//
//













    public Element htmlElement;

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0182, code lost:
        if (r11 != false) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
            elements.add(element);
            for (String str2 : split3) {
                Elements elements2 = new Elements();
                Iterator it = elements.iterator();
                while (it.hasNext()) {
                    elements2.addAll(getElements22222222222222((Element) it.next(), str2));
                }
                elements.clear();
                elements.addAll(elements2);
            }
        } else {
//                String[] split4 = str.contains("~") ? str.split("~") : str.split("!");
//                String[] split5 = split4[0].trim().split(">");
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
                children = element.getElementsByClass(split6[1]);
                if (split6.length == 3) {
                    parseInt = Integer.parseInt(split6[2]);
                    Log.e("split6[2]:", String.valueOf(split6[2]));
                    if (parseInt < 0) {
                        size = children.size();
                        element2 = children.get(size + parseInt);
                        elements.add(element2);
                    }else {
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

                } else {
                    elements.addAll(children);
                }
            } else if (str3.equals("tag")) {
                children = element.getElementsByTag(split6[1]);
                if (split6.length == 3) {
                    parseInt = Integer.parseInt(split6[2]);
//                        Log.e("AAAAAAAAAAAAAAAA!1:", String.valueOf(children));
//                        Log.e("AAAAAAAAAAAAAAAA!2:", String.valueOf(parseInt));
//                        Log.e("AAAAAAAAAAAAAAAA!3:", String.valueOf(children.size()));
                    if (parseInt < 0) {
                        size = children.size();
                        element2 = children.get(size + parseInt);
                        elements.add(element2);
                    }else {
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
            } else if (!str3.equals("id")) {
                if (str3.equals("text")) {
                    children = element.getElementsContainingOwnText(split6[1]);
                } else if (split6.length == 3) {
                    elements.add(element.select("[" + split6[0] + "=" + split6[1] + "]").get(Integer.parseInt(split6[2])));
                } else {
                    children = element.select("[" + split6[0] + "=" + split6[1] + "]");
                }
                elements.addAll(children);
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

    @SuppressLint("LongLogTag")
    public final Elements getElements22222222222222(Element element, String str) {

        String str2;
        boolean z;
        String[] split;
        Elements elements = new Elements();
        if (element != null && !TextUtils.isEmpty(str)) {

            ArrayList arrayList = new ArrayList();

            Log.e("DFEEEEEEEEEEEEEEEEEEEEE111111111111111:", str);
            Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = getElements11111111111111(element, str);
            arrayList.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);


            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                elements.addAll((Elements) it2.next());
            }
        }
        Log.e("getElements22222222222222elements elements.size()+str:"+elements.size(), String.valueOf(str));
        for (int i=0;i<elements.size();i++){
            Log.e("getElements22222222222222elements:"+i, String.valueOf(elements.get(i)));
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





    public hn0 setHtmlElement(Object obj) {
        this.htmlElement = Jsoup.parse(obj.toString());
        return this;
    }













































}
