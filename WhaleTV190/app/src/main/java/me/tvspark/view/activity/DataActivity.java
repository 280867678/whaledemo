package me.tvspark.view.activity;

import android.os.Bundle;
import androidx.annotation.NonNull;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import com.qq.e.ads.splash.SplashAD;
import com.qq.e.ads.splash.SplashADListener;
import com.qq.e.comm.util.AdError;
import com.stub.StubApp;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.presenter.ConfPresenterImpl;
import me.tvspark.presenter.contract.ConfContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.CountDownTimerUtil;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.SPUtils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class DataActivity extends BaseActivity<ConfContract.Presenter> implements SplashADListener {
    @BindView(R.id.splash_container)
    FrameLayout container;
    @BindView(R.id.iv_splash)
    ImageView ivSplash;
    @BindView(R.id.skip_view)
    TextView skipView;
    @BindView(R.id.tv_version)
    TextView tvVersion;
    public boolean OH = false;
    private CountDownTimerUtil NP = new CountDownTimerUtil() { // from class: me.tvspark.view.activity.DataActivity.5
        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onFinish() {
            cancel();
            DataActivity.this.next();
        }

        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onTick(long j) {
            if (!DataActivity.this.isFinishing()) {
                long j2 = j / 1000;
                StringBuilder sb = new StringBuilder("SplashADTick ");
                sb.append(j);
                sb.append("ms");
                DataActivity.this.skipView.setText(String.format("点击跳过 %d", Long.valueOf(j2)));
                if (j2 == 1) {
                    cancel();
                    DataActivity.this.next();
                    return;
                }
                return;
            }
            cancel();
            DataActivity.this.NP = null;
        }
    };

    static {
        StubApp.interface11(6507);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_splash;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onADClicked() {
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onADExposure() {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: private */
    public void next() {
        if (this.OH) {
            if (this.NP != null) {
                this.NP.cancel();
                this.NP = null;
            }
            if (AppUtils.O00(this.Fe)) {
                System.exit(0);
                return;
            } else if (AppUtils.O000(getApplication()).equals("empty")) {
                System.exit(0);
                return;
            } else {
                ActivityJump.IIl(this.Fe);
                finish();
                return;
            }
        }
        this.OH = true;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.OH = false;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.OH) {
            next();
        }
        this.OH = true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        DataActivityPermissionsDispatcher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, i, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void eG() {
        if (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JO) == 1) {
            this.ivSplash.setVisibility(View.VISIBLE);
            this.skipView.setVisibility(View.VISIBLE);
            this.ivSplash.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.activity.DataActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwww(DataActivity.this.Fe, SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JQ));
                }
            });
            ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JP), this.ivSplash, "none");
            if (this.NP != null) {
                this.NP.cancel();
                this.NP.dV();
            }
            this.skipView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.activity.DataActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DataActivity.this.next();
                }
            });
            return;
        }
        new SplashAD(this.Fe, this.container, this.skipView, "1106432147", "7010650502701520", this, 0);
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onADDismissed() {
        next();
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onNoAD(AdError adError) {
        new StringBuilder("LoadSplashADFail, eCode=").append(adError.getErrorCode());
        this.OH = true;
        next();
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onADPresent() {
        this.skipView.setVisibility(View.VISIBLE);
    }

    @Override // com.qq.e.ads.splash.SplashADListener
    public void onADTick(long j) {
        StringBuilder sb = new StringBuilder("SplashADTick ");
        sb.append(j);
        sb.append("ms");
        this.skipView.setText(String.format("点击跳过 %d", Integer.valueOf(Math.round(((float) j) / 1000.0f))));
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final /* synthetic */ ConfContract.Presenter cQ() {
        return new ConfPresenterImpl();
    }
}
