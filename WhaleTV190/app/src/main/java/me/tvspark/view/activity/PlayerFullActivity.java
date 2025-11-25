package me.tvspark.view.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import butterknife.BindView;
import com.tencent.smtt.sdk.WebView;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseWebActivity;
import me.tvspark.utils.SPUtils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class PlayerFullActivity extends BaseWebActivity {
    private String PN;
    private String Qc;
    private String Qd;
    @BindView(R.id.llyt_progress)
    LinearLayout llytProgress;
    @BindView(R.id.webView)
    WebView mWebView;

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_player_full;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseWebActivity, me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        getWindow().setFormat(-3);
        setRequestedOrientation(0);
        this.Qc = getIntent().getStringExtra("key_string");
        this.Qd = getIntent().getStringExtra("key_string_one");
        this.PN = getIntent().getStringExtra("key_string_two");
        this.mWebView.setSystemUiVisibility(4871);
        if (!TextUtils.isEmpty(this.PN)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.Qc);
        } else {
            String str = this.Qc;
            if (!cK()) {
                this.Fn = str;
                if (super.mWebView != null) {
                    super.mWebView.stopLoading();
                    super.mWebView.loadUrl(str);
                }
            }
        }
        if (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JH, true)) {
            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JH, Boolean.FALSE);
            new AlertDialog.Builder(this.Fe).setTitle("提示").setMessage("如果未能成功加载视频，请稍后重启APP试一试").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.PlayerFullActivity.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create().show();
        }
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final WebView cS() {
        return this.mWebView;
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final String cT() {
        return this.Qd;
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cU() {
        this.llytProgress.setVisibility(View.VISIBLE);
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webView);
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: me.tvspark.view.activity.PlayerFullActivity.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cV() {
        this.llytProgress.setVisibility(View.GONE);
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void Kkkkkkkkkkkkkkk(int i) {
        if (i > 60) {
            this.llytProgress.setVisibility(View.GONE);
        }
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cW() {
        this.llytProgress.setVisibility(View.GONE);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            this.mWebView.removeAllViews();
            this.mWebView.destroy();
            finish();
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }
}
