package me.tvspark.detector.jsdetector;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import me.tvspark.detector.base.utils.FileUtils;

/* loaded from: classes.dex */
public class JSResourceDetector {
    private static String Gk;

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(Gk)) {
            String Wwwwwwwwwwwwwwwwwwwwwwwwwww = FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(context, "frame_resources_detector.js");
            ArrayList arrayList = new ArrayList();
            arrayList.add("iframe_detector.js");
            Gk = "javascript:".concat(String.valueOf(Wwwwwwwwwwwwwwwwwwwwwwwwwww.replace("//##%s##", Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, arrayList)).replaceAll("[^:]//[\\s\\S]*?\\n", "\n")));
        }
        return Gk.replace("$$$@@@", str);
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, ArrayList<String> arrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(FileUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(context, it.next()));
            sb.append("\n");
        }
        return sb.toString();
    }
}
