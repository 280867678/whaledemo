package me.tvspark.detector.detect.helper;

import java.util.ArrayList;
import java.util.Iterator;
import me.tvspark.detector.detect.entities.DetectingItem;

/* loaded from: classes.dex */
public class DetectingItemHelper {
    public ArrayList<DetectingItem> FU = new ArrayList<>();

    public final String Kkkkkkkkkkkkkkkkkkkkkk(String str) {
        Iterator<DetectingItem> it = this.FU.iterator();
        while (it.hasNext()) {
            DetectingItem next = it.next();
            if (next.contains(str)) {
                return next.FR;
            }
        }
        return null;
    }

    public final ArrayList<String> dd() {
        ArrayList arrayList = new ArrayList();
        Iterator<DetectingItem> it = this.FU.iterator();
        while (it.hasNext()) {
            DetectingItem next = it.next();
            if (next.FS) {
                arrayList.add(next);
            }
        }
        this.FU.removeAll(arrayList);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((DetectingItem) it2.next()).FR);
        }
        return arrayList2;
    }
}
