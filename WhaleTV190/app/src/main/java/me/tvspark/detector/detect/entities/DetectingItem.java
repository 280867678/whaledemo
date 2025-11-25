package me.tvspark.detector.detect.entities;

import java.util.ArrayList;
import java.util.Iterator;
import me.tvspark.detector.base.utils.Utils;

/* loaded from: classes.dex */
public class DetectingItem {
    public String FR;
    public boolean FS = false;
    ArrayList<DetectingItem> FT = new ArrayList<>(5);

    public DetectingItem(String str) {
        this.FR = str;
    }

    public final void Kkkkkkkkkkkkkkkkkkkkkkk(String str) {
        if (Utils.isEmpty(str) || this.FS) {
            return;
        }
        if (str.equals(this.FR)) {
            if (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.FT)) {
                this.FS = true;
                return;
            }
            return;
        }
        for (int i = 0; i < this.FT.size(); i++) {
            this.FT.get(i).Kkkkkkkkkkkkkkkkkkkkkkk(str);
        }
        if (this.FT.size() > 0) {
            for (int i2 = 0; i2 < this.FT.size(); i2++) {
                if (!this.FT.get(i2).FS) {
                    return;
                }
            }
            this.FS = true;
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (Utils.isEmpty(str) || Utils.isEmpty(str2)) {
            return;
        }
        if (str2.equals(this.FR)) {
            this.FT.add(new DetectingItem(str));
            return;
        }
        for (int i = 0; i < this.FT.size(); i++) {
            this.FT.get(i).Wwwwwwwwwwwwwwwwwwwwwwwwww(str, str2);
        }
    }

    public final boolean contains(String str) {
        if (Utils.isEmpty(str)) {
            return false;
        }
        if (str.equals(this.FR)) {
            return true;
        }
        Iterator<DetectingItem> it = this.FT.iterator();
        while (it.hasNext()) {
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }
}
