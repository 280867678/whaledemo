package com.example.whaletv.model;

import android.text.TextUtils;

import com.orhanobut.logger.Logger;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class nl0 {
    public static final Pattern SSSw = Pattern.compile("(?<=\\{)\\$\\..+?(?=\\})");
    public Object SSSww(String str) {
        String[] strArr;
        String str2;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        if (str.contains("&&")) {
            strArr = str.split("&&");
            str2 = "&";
        } else if (str.contains("%%")) {
            strArr = str.split("%%");
            str2 = "%";
        } else {
            strArr = str.split("\\|\\|");
            str2 = "|";
        }
        if (strArr.length == 1) {
            Logger.e("nl0 34 ","return ((k30) this.SSSww).SSSww(strArr[0], new g30[0]);未写！！！！");

//            try {
//                return ((k30) this.SSSww).SSSww(strArr[0], new g30[0]);
//            } catch (Exception unused) {
//                return null;
//            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String str3 : strArr) {
                Object SSSww2 = SSSww(str3);
                if (SSSww2 != null && (SSSww2 instanceof List)) {
                    List list = (List) SSSww2;
                    if (!list.isEmpty()) {
                        arrayList2.add(list);
                        if (list.size() > 0 && str2.equals("|")) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (arrayList2.size() > 0) {
                if ("%".equals(str2)) {
                    for (int i = 0; i < ((List) arrayList2.get(0)).size(); i++) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            List list2 = (List) it.next();
                            if (i < list2.size()) {
                                arrayList.add(list2.get(i));
                            }
                        }
                    }
                } else {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList.addAll((List) it2.next());
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }





    public String SSSw(String str) {
        String str2;
        String[] strArr;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("{$.")) {
            Matcher matcher = SSSw.matcher(str);
            while (matcher.find()) {
                str = str.replace(String.format("{%s}", matcher.group()), SSSw(matcher.group().trim()));
            }
            return str;
        }
        if (str.contains("&&")) {
            strArr = str.split("&&");
            str2 = "&";
        } else {
            strArr = str.split("\\|\\|");
            str2 = "|";
        }
        if (strArr.length == 1) {
            Logger.e("nl0 106 ","Object SSSww2 = ((k30) this.SSSww).SSSww(str, new g30[0])未写！！！！");
//            try {
//                Object SSSww2 = ((k30) this.SSSww).SSSww(str, new g30[0]);
//                if (SSSww2 instanceof List) {
//                    StringBuilder sb = new StringBuilder();
//                    for (Object obj : (List) SSSww2) {
//                        sb.append(obj);
//                        sb.append("\n");
//                    }
//                    str3 = sb.toString().replaceAll("\\n$", "");
//                } else {
//                    str3 = String.valueOf(SSSww2);
//                }
//                return str3;
//            } catch (Exception unused) {
//                return !str.startsWith("$.") ? str : "";
//            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str4 : strArr) {
                String SSSw2 = SSSw(str4);
                if (!TextUtils.isEmpty(SSSw2)) {
                    arrayList.add(SSSw2);
                    if (str2.equals("|")) {
                        break;
                    }
                }
            }
            return TextUtils.join(" ", arrayList).trim();
        }
        return "";
    }





    public List<String> SSS(String str) {
        String str2;
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        if (str.contains("&&")) {
            strArr = str.split("&&");
            str2 = "&";
        } else if (str.contains("%%")) {
            strArr = str.split("%%");
            str2 = "%";
        } else {
            strArr = str.split("\\|\\|");
            str2 = "|";
        }
        if (strArr.length != 1) {
            ArrayList arrayList2 = new ArrayList();
            for (String str3 : strArr) {
                List<String> SSS = SSS(str3);
                if (SSS != null && !SSS.isEmpty()) {
                    arrayList2.add(SSS);
                    if (SSS.size() > 0 && str2.equals("|")) {
                        break;
                    }
                }
            }
            if (arrayList2.size() > 0) {
                if ("%".equals(str2)) {
                    for (int i = 0; i < ((List) arrayList2.get(0)).size(); i++) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            List list = (List) it.next();
                            if (i < list.size()) {
                                arrayList.add(list.get(i));
                            }
                        }
                    }
                } else {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList.addAll((List) it2.next());
                    }
                }
            }
            return arrayList;
        } else if (!str.contains("{$.")) {
            Logger.e("nl0 191 ","Object SSSww2 = ((k30) this.SSSww).SSSww(str, new g30[0]);未写！！！！");
//            try {
//                Object SSSww2 = ((k30) this.SSSww).SSSww(str, new g30[0]);
//                if (SSSww2 == null) {
//                    return arrayList;
//                }
//                if (SSSww2 instanceof List) {
//                    for (Object obj : (List) SSSww2) {
//                        arrayList.add(String.valueOf(obj));
//                    }
//                } else {
//                    arrayList.add(String.valueOf(SSSww2));
//                }
//                return arrayList;
//            } catch (Exception unused) {
//            }
        } else {
            Matcher matcher = SSSw.matcher(str);
            while (matcher.find()) {
                for (String str4 : SSS(matcher.group())) {
                    arrayList.add(str.replace(String.format("{%s}", matcher.group()), str4));
                }
            }
            return arrayList;
        }
        return arrayList;
    }




}
