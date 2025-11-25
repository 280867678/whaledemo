package me.tvspark.utils.wrapper;

import android.app.Activity;
import android.widget.LinearLayout;
import com.qq.e.ads.banner.ADSize;
import com.qq.e.ads.banner.AbstractBannerADListener;
import com.qq.e.ads.banner.BannerView;
import com.qq.e.comm.util.AdError;

/* loaded from: classes.dex */
public class AdViewBanner extends LinearLayout {
    private Activity Db;
    public String Li;
    public String Lj;

    public AdViewBanner(Activity activity) {
        super(activity);
        this.Db = activity;
    }

    public final AdViewBanner ek() {
        final BannerView bannerView = new BannerView(this.Db, ADSize.BANNER, this.Li, this.Lj);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        bannerView.setLayoutParams(layoutParams);
        bannerView.setRefresh(30);
        bannerView.setADListener(new AbstractBannerADListener() { // from class: me.tvspark.utils.wrapper.AdViewBanner.1
            @Override // com.qq.e.ads.banner.BannerADListener
            public void onNoAD(AdError adError) {
                new StringBuilder("BannerNoAD，eCode=").append(adError.getErrorCode());
            }

            @Override // com.qq.e.ads.banner.BannerADListener
            public void onADReceiv() {
                bannerView.setVisibility(View.VISIBLE);
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADExposure() {
                super.onADExposure();
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADClosed() {
                super.onADClosed();
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADClicked() {
                super.onADClicked();
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADLeftApplication() {
                super.onADLeftApplication();
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADOpenOverlay() {
                super.onADOpenOverlay();
            }

            @Override // com.qq.e.ads.banner.AbstractBannerADListener, com.qq.e.ads.banner.BannerADListener
            public void onADCloseOverlay() {
                super.onADCloseOverlay();
            }
        });
        bannerView.loadAD();
        addView(bannerView);
        bannerView.setVisibility(View.GONE);
        return this;
    }
}
