package me.tvspark.view.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import android.widget.FrameLayout;
import butterknife.BindView;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.view.fragment.WebviewFragment;
import me.tvspark.R;

/* loaded from: classes.dex */
public class WebviewX5Activity extends BaseActivity {
    private WebviewFragment QJ;
    @BindView(R.id.flyt_content)
    FrameLayout flytContent;

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_webview_5;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return true;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.QJ = WebviewFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getIntent().getStringExtra("key_string"), getIntent().getBooleanExtra("key_boolean", true));
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(R.id.flyt_content, this.QJ);
        beginTransaction.commit();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z;
        if (this.QJ != null) {
            WebviewFragment webviewFragment = this.QJ;
            if (webviewFragment.webView == null || !webviewFragment.webView.canGoBack()) {
                z = false;
            } else {
                webviewFragment.webView.goBack();
                z = true;
            }
            if (z) {
                return;
            }
        }
        super.onBackPressed();
    }
}
