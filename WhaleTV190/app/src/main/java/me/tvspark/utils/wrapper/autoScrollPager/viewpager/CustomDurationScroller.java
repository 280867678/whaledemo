package me.tvspark.utils.wrapper.autoScrollPager.viewpager;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: classes.dex */
public class CustomDurationScroller extends Scroller {
    double MF;

    public CustomDurationScroller(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.MF = 1.0d;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        double d = i5;
        double d2 = this.MF;
        Double.isNaN(d);
        super.startScroll(i, i2, i3, i4, (int) (d * d2));
    }
}
