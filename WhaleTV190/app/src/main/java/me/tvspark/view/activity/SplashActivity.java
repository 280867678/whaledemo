package me.tvspark.view.activity;

import android.os.Bundle;
import com.stub.StubApp;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;

/* loaded from: classes.dex */
public class SplashActivity extends BaseActivity {
    static {
        StubApp.interface11(6583);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return 0;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
