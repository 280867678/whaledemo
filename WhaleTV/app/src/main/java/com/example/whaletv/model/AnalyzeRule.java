package com.example.whaletv.model;



import android.annotation.SuppressLint;
import android.text.TextUtils;

import com.orhanobut.logger.Logger;

import org.jsoup.nodes.Entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;


//@Keep
public class AnalyzeRule {
    public nl0 analyzeByJSonPath = null;
    public ol0 analyzeByJSoup = null;
    public pl0 analyzeByXPath = null;
    public Boolean isJSON = false;
    public Object object;
    public boolean objectChangedJP = false;
    public boolean objectChangedJS = false;
    public boolean objectChangedXP = false;

    public enum Mode {
        XPath,
        JSon,
        Default,
        Js
    }

    public class SSSww {
        public HashMap<String, String> SSS = new HashMap<>();
        public String SSSw;
        public Mode SSSww;


        public SSSww(AnalyzeRule analyzeRule, String str, Mode mode) {
            String[] split;
            ArrayList arrayList;
            Mode mode2 = null;
            int i = 0;
            this.SSSww = mode;
            if (mode == Mode.Js) {
                this.SSSw = str.startsWith("<js>") ? str.substring(4, str.lastIndexOf("<")) : str.substring(4);
                return;
            }
            if (ao0.SSSw(str, "@XPath:")) {
                this.SSSww = Mode.XPath;
                i = 7;
            } else {
                if (ao0.SSSw(str, "//")) {
                    mode2 = Mode.XPath;
                } else if (ao0.SSSw(str, "@JSon:")) {
                    this.SSSww = Mode.JSon;
                    i = 6;
                } else {
                    mode2 = str.startsWith("$.") ? Mode.JSon : mode2;
                    this.SSSw = str;
                    split = str.trim().split("#");
                    this.SSSw = split[0];
                    arrayList = new ArrayList();
                    if (split.length > 1) {
                        for (int i2 = 1; i2 < split.length; i2++) {
                            arrayList.add(split[i2]);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String[] split2 = ((String) it.next()).trim().split("\\^");
                            if (split2.length > 1) {
                                this.SSS.put(split2[0], split2[1]);
                            } else {
                                this.SSS.put(split2[0], "");
                            }
                        }
                        return;
                    }
                    return;
                }
                this.SSSww = mode2;
                this.SSSw = str;
                split = str.trim().split("#");
                this.SSSw = split[0];
//                arrayList = new ArrayList();
                
            }
            this.SSSw = str.substring(i);
            split = str.trim().split("#");
            this.SSSw = split[0];
//            arrayList = new ArrayList();
            
        }
    }

    private Object evalJS(String str, Object obj) {
        try {
            C.RRR2.put("result", obj);
            return C.RRR2.eval(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private nl0 getAnalyzeByJSonPath() {
        if (this.analyzeByJSonPath == null || this.objectChangedJP) {
            nl0 nl0 = new nl0();
            this.analyzeByJSonPath = nl0;
//            nl0.SSSww(this.object);
            this.objectChangedJP = false;
        }
        return this.analyzeByJSonPath;
    }

    private nl0 getAnalyzeByJSonPath(Object obj) {
        if (obj == this.object) {
            return getAnalyzeByJSonPath();
        }
        nl0 nl0 = new nl0();
//        nl0.SSSww(obj);
        return nl0;
    }

    private ol0 getAnalyzeByJSoup() {
        if (this.analyzeByJSoup == null || this.objectChangedJS) {
            ol0 ol0 = new ol0();
            this.analyzeByJSoup = ol0;
            ol0.SSSww(this.object);
            this.objectChangedJS = false;
        }
        return this.analyzeByJSoup;
    }

    private ol0 getAnalyzeByJSoup(Object obj) {
        if (obj == this.object) {
            return getAnalyzeByJSoup();
        }
        ol0 ol0 = new ol0();
        ol0.SSSww(obj);
        return ol0;
    }

    private pl0 getAnalyzeByXPath() {
        if (this.analyzeByXPath == null || this.objectChangedXP) {
            pl0 pl0 = new pl0();
            this.analyzeByXPath = pl0;
//            pl0.SSSww(this.object);
            this.objectChangedXP = false;
        }
        return this.analyzeByXPath;
    }

    private pl0 getAnalyzeByXPath(Object obj) {
        if (obj == this.object) {
            return getAnalyzeByXPath();
        }
        pl0 pl0 = new pl0();
//        pl0.SSSww(obj);
        return pl0;
    }

    @SuppressLint({"DefaultLocale"})
    private String replaceJs(String str) {
        String valueOf;
        try {
            if (!str.contains("{{") || !str.contains("}}")) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer(str.length());
            Matcher matcher = C.RRR1.matcher(str);
            while (matcher.find()) {
                Object evalJS = evalJS(matcher.group(1), this.object);
                if (evalJS instanceof String) {
                    matcher.appendReplacement(stringBuffer, (String) evalJS);
                } else {
                    if (!(evalJS instanceof Double) || ((Double) evalJS).doubleValue() % 1.0d != Math.cos(Math.toRadians(45.0d))) {
                        valueOf = String.valueOf(evalJS);
                    } else {
                        valueOf = String.format("%.0f", (Double) evalJS);
                    }
                    matcher.appendReplacement(stringBuffer, valueOf);
                }
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    private String replaceRegex(String str, SSSww SSSww) {
        if (!SSSww.SSS.isEmpty()) {
            for (Map.Entry<String, String> entry : SSSww.SSS.entrySet()) {
                str = String.valueOf(str).replaceAll(entry.getKey(), entry.getValue());
            }
        }
        return str;
    }


    private List<SSSww> splitSourceRule(String str) {
        Mode mode;
        String replaceJs;
        int i;
        Matcher matcher;
        int i2;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        if (ao0.SSSw(str, "@XPath:")) {
            mode = Mode.XPath;
            i2 = 7;
        } else if (ao0.SSSw(str, "@JSon:")) {
            mode = Mode.JSon;
            i2 = 6;
        } else {
            mode = this.isJSON.booleanValue() ? Mode.JSon : Mode.Default;
            replaceJs = replaceJs(str);
            i = 0;
            matcher = C.RRR.matcher(replaceJs);
            while (matcher.find()) {
                if (matcher.start() > i) {
                    String trim = replaceJs.substring(i, matcher.start()).replaceAll("\n", "").trim();
                    if (!TextUtils.isEmpty(trim)) {
                        arrayList.add(new SSSww(this, trim, mode));
                    }
                }
                arrayList.add(new SSSww(this, matcher.group(), Mode.Js));
                i = matcher.end();
            }
            if (replaceJs.length() > i) {
                String trim2 = replaceJs.substring(i).replaceAll("\n", "").trim();
                if (!TextUtils.isEmpty(trim2)) {
                    arrayList.add(new SSSww(this, trim2, mode));
                }
            }
            return arrayList;
        }
        str = str.substring(i2);
        replaceJs = replaceJs(str);
        i = 0;
        matcher = C.RRR.matcher(replaceJs);
        while (matcher.find()) {
        }
        if (replaceJs.length() > i) {
        }
        return arrayList;
    }

    public Object getContent() {
        return this.object;
    }

    public Object getElement(String str) {
        List<SSSww> splitSourceRule = splitSourceRule(str);
        Object obj = this.object;
        for (SSSww SSSww : splitSourceRule) {
            int ordinal = SSSww.SSSww.ordinal();
            if (ordinal == 0) {
                obj = getAnalyzeByXPath(obj).SSSww(SSSww.SSSw);
            } else if (ordinal == 1) {
                nl0 analyzeByJSonPath2 = getAnalyzeByJSonPath(obj);
                String str2 = SSSww.SSSw;
                Logger.e("AnalyzeRule 280 ","obj = ((k30) analyzeByJSonPath2.SSSww).SSSww(str2, new g30[0]);未写！！！！");
//                obj = ((k30) analyzeByJSonPath2.SSSww).SSSww(str2, new g30[0]);
            } else if (ordinal != 3) {
                ol0 analyzeByJSoup2 = getAnalyzeByJSoup(obj);
                obj = analyzeByJSoup2.SSSww(analyzeByJSoup2.SSSww, SSSww.SSSw);
            } else {
                obj = evalJS(SSSww.SSSw, obj);
            }
            if (!SSSww.SSS.isEmpty() && (obj instanceof String)) {
                obj = replaceRegex(String.valueOf(obj), SSSww);
            }
        }
        return obj;
    }


    public List<Object> getElements(String str) {
        List<SSSww> splitSourceRule = splitSourceRule(str);
        Object obj = !splitSourceRule.isEmpty() ? this.object : 0;
        for (SSSww SSSww : splitSourceRule) {
            int ordinal = SSSww.SSSww.ordinal();
            if (ordinal == 0) {
                obj = getAnalyzeByXPath(obj).SSSww(SSSww.SSSw);
            } else if (ordinal == 1) {
                obj = getAnalyzeByJSonPath(obj).SSSww(SSSww.SSSw);
            } else if (ordinal != 3) {
                ol0 analyzeByJSoup2 = getAnalyzeByJSoup(obj);
                obj = analyzeByJSoup2.SSSww(analyzeByJSoup2.SSSww, SSSww.SSSw);
            } else {
                obj = evalJS(SSSww.SSSw, obj);
            }
            if (!SSSww.SSS.isEmpty() && (obj instanceof String)) {
                obj = replaceRegex(String.valueOf((Object) obj), SSSww);
            }
        }
        if (obj instanceof HashMap) {
            HashMap hashMap = (HashMap) obj;
            if (!hashMap.isEmpty()) {
                ArrayList objs = new ArrayList();
                Set<Map.Entry<String, String>> entrys = hashMap.entrySet();
                for (Map.Entry entry : entrys) {
                    objs.add(((String) entry.getKey()) + "$" + ((String) entry.getValue()));
                }
                obj = objs;
            }
        }
        if (obj == null) {
            return new ArrayList();
        }
        try {
            return (List) obj;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList();
        }
    }

    public String getString(String str) {
        List<SSSww> splitSourceRule = splitSourceRule(str);
//        Logger.e("AnalyzeRule.getString 339：", String.valueOf(splitSourceRule.size()));
        Object obj = !splitSourceRule.isEmpty() ? this.object : null;
        for (SSSww SSSww : splitSourceRule) {
            if (!ao0.XXX(SSSww.SSSw)) {
                int ordinal = SSSww.SSSww.ordinal();
//                Logger.e("AnalyzeRule.getString 344：", String.valueOf(ordinal));
                if (ordinal == 0) {
                    obj = getAnalyzeByXPath(obj).SSSw(SSSww.SSSw);
                } else if (ordinal == 1) {
                    obj = getAnalyzeByJSonPath(obj).SSSw(SSSww.SSSw);
                    Logger.e("AnalyzeRule.getString 349:",obj.toString());
                } else if (ordinal == 2) {
                    ol0 analyzeByJSoup2 = getAnalyzeByJSoup(obj);
                    String str2 = SSSww.SSSw;
                    if (analyzeByJSoup2 != null) {
                        if (!TextUtils.isEmpty(str2)) {
                            List<String> SSSww2 = analyzeByJSoup2.SSSww(str2);
                            if (((ArrayList) SSSww2).size() != 0) {
                                obj = TextUtils.join(" ", SSSww2).trim();
                            }
                        }

                    } else {
                        Logger.e("AnalyzeRule.getString 355：", "obj = null");
//                        Log.e("AnalyzeRule.getString 355：", "obj = null");
                    }
                } else if (ordinal == 3) {
                    obj = evalJS(SSSww.SSSw, obj);
                }
            }
            if (!SSSww.SSS.isEmpty()) {
                obj = replaceRegex(String.valueOf(obj), SSSww);
            }
        }
        if (obj == null) {
            return "";
        }
        try {
            return Entities.unescape(String.valueOf(obj));
        } catch (Exception unused) {
            return String.valueOf(obj);
        }
    }

    public List<String> getStringList(List<SSSww> list) {
        Object obj = !list.isEmpty() ? this.object : null;
        for (SSSww SSSww : list) {
            if (!TextUtils.isEmpty(SSSww.SSSw)) {
                int ordinal = SSSww.SSSww.ordinal();
                obj = ordinal != 0 ? ordinal != 1 ? ordinal != 3 ? getAnalyzeByJSoup(obj).SSSww(SSSww.SSSw) : evalJS(SSSww.SSSw, obj) : getAnalyzeByJSonPath(obj).SSS(SSSww.SSSw) : getAnalyzeByXPath(obj).SSS(SSSww.SSSw);
            }
            if (!SSSww.SSS.isEmpty() && (obj instanceof List)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    arrayList.add(replaceRegex(String.valueOf(obj2), SSSww));
                }
                obj = arrayList;
            } else if (!SSSww.SSS.isEmpty()) {
                obj = replaceRegex(String.valueOf(obj), SSSww);
            }
        }
        if (obj == null) {
            return new ArrayList();
        }
        if (obj instanceof String) {
            obj = Arrays.asList(ao0.SSSww((String) obj).split("\n"));
        }
        return (List) obj;
    }

    public AnalyzeRule setContent(Object obj) {
        if (obj != null) {
            this.isJSON = Boolean.valueOf(ao0.ZZZ(String.valueOf(obj)));
            this.object = obj;
            this.objectChangedXP = true;
            this.objectChangedJS = true;
            this.objectChangedJP = true;
            return this;
        }
        throw new AssertionError("Content cannot be null");
    }
}
