package com.example.whaletv.whaleBanner;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: classes3.dex */
public class rv0 extends Scroller {
    public double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public rv0(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1.0d;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, (int) (i5 * this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww));
    }
}
