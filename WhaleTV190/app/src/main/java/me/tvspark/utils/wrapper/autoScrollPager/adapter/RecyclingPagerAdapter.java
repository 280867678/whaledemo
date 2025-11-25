package me.tvspark.utils.wrapper.autoScrollPager.adapter;

import android.os.Build;
//import android.support.v4.view.PagerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;

import androidx.viewpager.widget.PagerAdapter;

/* loaded from: classes.dex */
public abstract class RecyclingPagerAdapter extends PagerAdapter {
    private final RecycleBin Md;

    public abstract View getView(int i, View view, ViewGroup viewGroup);

    @Override // android.support.v4.view.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public RecyclingPagerAdapter() {
        this(new RecycleBin());
    }

    private RecyclingPagerAdapter(RecycleBin recycleBin) {
        this.Md = recycleBin;
        SparseArray<View>[] sparseArrayArr = new SparseArray[1];
        for (int i = 0; i <= 0; i++) {
            sparseArrayArr[0] = new SparseArray<>();
        }
        recycleBin.Mb = 1;
        recycleBin.Mc = sparseArrayArr[0];
        recycleBin.Ma = sparseArrayArr;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void notifyDataSetChanged() {
        RecycleBin recycleBin = this.Md;
        View[] viewArr = recycleBin.LY;
        int[] iArr = recycleBin.LZ;
        boolean z = recycleBin.Mb > 1;
        SparseArray<View> sparseArray = recycleBin.Mc;
        for (int length = viewArr.length - 1; length >= 0; length--) {
            View view = viewArr[length];
            if (view != null) {
                int i = iArr[length];
                viewArr[length] = null;
                iArr[length] = -1;
                if (i >= 0) {
                    if (z) {
                        sparseArray = recycleBin.Ma[i];
                    }
                    sparseArray.put(length, view);
                    if (Build.VERSION.SDK_INT >= 14) {
                        view.setAccessibilityDelegate(null);
                    }
                }
            }
        }
        int length2 = recycleBin.LY.length;
        int i2 = recycleBin.Mb;
        SparseArray<View>[] sparseArrayArr = recycleBin.Ma;
        for (int i3 = 0; i3 < i2; i3++) {
            SparseArray<View> sparseArray2 = sparseArrayArr[i3];
            int size = sparseArray2.size();
            int i4 = size - length2;
            int i5 = size - 1;
            int i6 = 0;
            while (i6 < i4) {
                sparseArray2.remove(sparseArray2.keyAt(i5));
                i6++;
                i5--;
            }
        }
        super.notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        RecycleBin recycleBin = this.Md;
        if (recycleBin.Mb == 1) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = RecycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recycleBin.Mc, i);
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = recycleBin.Ma.length > 0 ? RecycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recycleBin.Ma[0], i) : null;
        }
        View view = getView(i, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, viewGroup);
        viewGroup.addView(view);
        return view;
    }

    @Override // android.support.v4.view.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        RecycleBin recycleBin = this.Md;
        if (recycleBin.Mb == 1) {
            recycleBin.Mc.put(i, view);
        } else {
            recycleBin.Ma[0].put(i, view);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            view.setAccessibilityDelegate(null);
        }
    }
}
