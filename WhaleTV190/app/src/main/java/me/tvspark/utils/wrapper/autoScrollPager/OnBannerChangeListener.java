package me.tvspark.utils.wrapper.autoScrollPager;

import android.support.v4.view.ViewPager;
import android.widget.TextView;
import java.util.List;
import me.tvspark.data.bean.VideoParcel;

/* loaded from: classes.dex */
public class OnBannerChangeListener implements ViewPager.OnPageChangeListener {
    List<VideoParcel> LW;
    TextView LX;

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    public OnBannerChangeListener(TextView textView, List<VideoParcel> list) {
        this.LW = list;
        this.LX = textView;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (i >= this.LW.size() || this.LW.get(i) == null) {
            return;
        }
        this.LX.setText(this.LW.get(i).getTitle());
    }
}
