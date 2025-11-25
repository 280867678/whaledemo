package me.tvspark.utils.wrapper.autoScrollPager.adapter;

import android.util.SparseArray;
import android.view.View;

/* loaded from: classes.dex */
public class RecycleBin {
    View[] LY = new View[0];
    int[] LZ = new int[0];
    SparseArray<View>[] Ma;
    int Mb;
    SparseArray<View> Mc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray<View> sparseArray, int i) {
        int size = sparseArray.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                View view = sparseArray.get(keyAt);
                if (keyAt == i) {
                    sparseArray.remove(keyAt);
                    return view;
                }
            }
            int i3 = size - 1;
            View valueAt = sparseArray.valueAt(i3);
            sparseArray.remove(sparseArray.keyAt(i3));
            return valueAt;
        }
        return null;
    }
}
