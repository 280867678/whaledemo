package com.example.whaletv.model;

import android.text.TextUtils;

import com.orhanobut.logger.Logger;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class pl0 {
    public v51 SSSww;
    public w51 SSSw;
    public List<w51> SSSww(String str) {
        String[] strArr;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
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
            Logger.e("pl0 37 ","return w51 != null ? w51.SSSww(strArr[0]) : this.SSSww.SSSww(strArr[0]);未写！！！！");
//            w51 w51 = this.SSSw;
//            return w51 != null ? w51.SSSww(strArr[0]) : this.SSSww.SSSww(strArr[0]);
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : strArr) {
            List<w51> SSSww2 = SSSww(str3);
            if (SSSww2 != null && !SSSww2.isEmpty()) {
                arrayList2.add(SSSww2);
                if (SSSww2.size() > 0 && str2.equals("|")) {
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
    }



    public String SSSw(String str) {
        String str2;
        String[] strArr;
        if (str.contains("&&")) {
            strArr = str.split("&&");
            str2 = "&";
        } else {
            strArr = str.split("\\|\\|");
            str2 = "|";
        }
        if (strArr.length == 1) {
            Logger.e("pl0 85 ","ist<w51> SSSww2 = w51 != null ? w51.SSSww(str) : this.SSSww.SSSww(str);未写！！！！");
//            w51 w51 = this.SSSw;
//            List<w51> SSSww2 = w51 != null ? w51.SSSww(str) : this.SSSww.SSSww(str);
//            if (SSSww2 == null) {
//                return null;
//            }
//            return TextUtils.join(" ", SSSww2);
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArr) {
            String SSSw2 = SSSw(str3);
            if (!TextUtils.isEmpty(SSSw2)) {
                arrayList.add(SSSw2);
                if (str2.equals("|")) {
                    break;
                }
            }
        }
        return TextUtils.join(" ", arrayList).trim();
    }



    public List<String> SSS(String str) {
        String str2;
        String[] strArr;
        ArrayList arrayList = new ArrayList();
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
            Logger.e("pl0 123 ","for (w51 w512 : w51 != null ? w51.SSSww(str) : this.SSSww.SSSww(str)) {未写！！！！");
//            w51 w51 = this.SSSw;
//            for (w51 w512 : w51 != null ? w51.SSSww(str) : this.SSSww.SSSww(str)) {
//                arrayList.add(String.valueOf(w512));
//            }
//            return arrayList;
        }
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
    }




}
