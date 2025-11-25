package me.tvspark.model.analyzeRule;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.tvspark.utils.FormatWebText;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.Elements;

/* loaded from: classes.dex */
public class AnalyzeElement {
    private Element Ht;

    public AnalyzeElement(Element element) {
        this.Ht = element;
    }

    public static Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element, String str) {
        String[] split;
        boolean z;
        Elements elements = new Elements();
        if (element == null || TextUtils.isEmpty(str)) {
            return elements;
        }
        if (str.contains("&")) {
            split = str.split("&");
            z = true;
        } else {
            split = str.split("\\|");
            z = false;
        }
        for (String str2 : split) {
            elements.addAll(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element, str2));
            if (elements.size() > 0 && !z) {
                break;
            }
        }
        return elements;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015c A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0166 A[Catch: Exception -> 0x01ac, TryCatch #0 {Exception -> 0x01ac, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0016, B:8:0x0021, B:10:0x0027, B:11:0x0035, B:12:0x003e, B:39:0x00a1, B:55:0x0163, B:57:0x0166, B:59:0x0176, B:62:0x017a, B:64:0x0184, B:68:0x019e, B:65:0x018d, B:67:0x0197, B:69:0x01a1, B:41:0x00a6, B:42:0x00b6, B:44:0x00b9, B:45:0x00dc, B:46:0x00f4, B:48:0x00f7, B:49:0x010b, B:50:0x0115, B:52:0x0118, B:53:0x013f, B:54:0x015c, B:23:0x006e, B:26:0x0078, B:29:0x0082, B:32:0x008c, B:35:0x0096), top: B:72:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.jsoup.select.Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(org.jsoup.nodes.Element r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: me.tvspark.model.analyzeRule.AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(org.jsoup.nodes.Element, java.lang.String):org.jsoup.select.Elements");
    }

    public final String Kkkkkkkkkkkkkk(String str) {
        String[] split;
        boolean z;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList();
        String str3 = "";
        String[] split2 = str.trim().split("#");
        if (split2.length > 1) {
            for (int i = 1; i < split2.length; i++) {
                arrayList.add(split2[i]);
            }
        }
        if (TextUtils.isEmpty(split2[0])) {
            str2 = this.Ht.fQ();
        } else {
            if (split2[0].contains("&")) {
                split = split2[0].split("&");
                z = true;
            } else {
                split = split2[0].split("\\|");
                z = false;
            }
            ArrayList<String> arrayList2 = new ArrayList();
            for (String str4 : split) {
                List<String> Kkkkkkkkkkkkk = Kkkkkkkkkkkkk(str4);
                if (Kkkkkkkkkkkkk != null) {
                    arrayList2.addAll(Kkkkkkkkkkkkk);
                }
                if (arrayList2.size() > 0 && !z) {
                    break;
                }
            }
            if (arrayList2.size() == 0) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (String str5 : arrayList2) {
                String Kkkkkk = FormatWebText.Kkkkkk(str5);
                if (arrayList2.size() > 1) {
                    if (Kkkkkk.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append("\r\n");
                        }
                        sb.append(Kkkkkk);
                    }
                } else {
                    sb.append(Kkkkkk);
                }
                str3 = sb.toString();
            }
            str2 = str3;
        }
        if (!arrayList.isEmpty()) {
            for (String str6 : arrayList) {
                str2 = str2.replaceAll(str6, "");
            }
        }
        return str2;
    }

    private List<String> Kkkkkkkkkkkkk(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        Elements elements = new Elements();
        elements.add(this.Ht);
        String[] split = str.split("@");
        int i = 0;
        while (i < split.length - 1) {
            Elements elements2 = new Elements();
            Iterator<Element> it = elements.iterator();
            while (it.hasNext()) {
                elements2.addAll(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(it.next(), split[i]));
            }
            elements.clear();
            i++;
            elements = elements2;
        }
        if (elements.isEmpty()) {
            return new ArrayList();
        }
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(elements, split[split.length - 1]);
    }

    private static List<String> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Elements elements, String str) {
        ArrayList arrayList = new ArrayList();
        char c = 65535;
        try {
            int hashCode = str.hashCode();
            if (hashCode != -1053421180) {
                if (hashCode != 3213227) {
                    if (hashCode == 3556653 && str.equals("text")) {
                        c = 0;
                    }
                } else if (str.equals("html")) {
                    c = 2;
                }
            } else if (str.equals("textNodes")) {
                c = 1;
            }
            switch (c) {
                case 0:
                    Iterator<Element> it = elements.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().text().trim());
                    }
                    break;
                case 1:
                    Iterator<Element> it2 = elements.iterator();
                    while (it2.hasNext()) {
                        List<TextNode> fL = it2.next().fL();
                        for (int i = 0; i < fL.size(); i++) {
                            String Kkkkkk = FormatWebText.Kkkkkk(TextNode.IIllllll(fL.get(i).fU()).trim());
                            if (!TextUtils.isEmpty(Kkkkkk)) {
                                arrayList.add(Kkkkkk);
                            }
                        }
                    }
                    break;
                case 2:
                    arrayList.add(elements.html());
                    break;
                default:
                    arrayList.add(elements.get(0).attr(str));
                    break;
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            e.getMessage();
            return arrayList;
        }
    }
}
