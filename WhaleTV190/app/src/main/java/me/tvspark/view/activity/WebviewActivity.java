package me.tvspark.view.activity;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.BindView;
import butterknife.OnClick;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.AgentWebConfig;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.utils.ActivityJump;
import me.tvspark.R;

/* loaded from: classes.dex */
public class WebviewActivity extends BaseActivity {
    private String QB;
    @BindView(R.id.flyt_content)
    FrameLayout flytContent;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.iv_forward)
    ImageView ivForward;
    private AgentWeb mAgentWeb;
    private boolean QA = true;
    private WebViewClient mWebViewClient = new WebViewClient() { // from class: me.tvspark.view.activity.WebviewActivity.1
        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (!WebviewActivity.this.QA) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwww(WebviewActivity.this.Fe, webResourceRequest.getUrl().toString());
                return true;
            }
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!WebviewActivity.this.QA) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwww(WebviewActivity.this.Fe, str);
                return true;
            }
            webView.loadUrl(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebviewActivity.this.QB = str;
            WebviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebviewActivity.this);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebviewActivity.this.QB = str;
            WebviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebviewActivity.this);
        }
    };

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_webview;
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
        String stringExtra = getIntent().getStringExtra("key_string");
        this.QA = getIntent().getBooleanExtra("key_boolean", true);
        this.mAgentWeb = AgentWeb.with(this).setAgentWebParent(this.flytContent, new LinearLayout.LayoutParams(-1, -1)).useDefaultIndicator().setWebViewClient(this.mWebViewClient).setSecurityType(AgentWeb.SecurityType.STRICT_CHECK).createAgentWeb().ready().go(stringExtra);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.mAgentWeb.handleKeyEvent(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @OnClick({R.id.iv_back, R.id.iv_forward, R.id.iv_refresh, R.id.iv_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.iv_back) {
            if (this.mAgentWeb.getWebCreator().getWebView().canGoBack()) {
                this.mAgentWeb.getWebCreator().getWebView().goBack();
            }
        } else if (id == R.id.iv_close) {
            finish();
        } else if (id == R.id.iv_forward) {
            if (this.mAgentWeb.getWebCreator().getWebView().canGoForward()) {
                this.mAgentWeb.getWebCreator().getWebView().goForward();
            }
        } else if (id != R.id.iv_refresh) {
        } else {
            this.mAgentWeb.getWebCreator().getWebView().stopLoading();
            this.mAgentWeb.getWebCreator().getWebView().loadUrl(this.QB);
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.mAgentWeb.getWebLifeCycle().onPause();
        super.onPause();
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.mAgentWeb.getWebLifeCycle().onResume();
        super.onResume();
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.mAgentWeb.getWebLifeCycle().onDestroy();
        AgentWebConfig.clearDiskCache(getContext());
        super.onDestroy();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebviewActivity webviewActivity) {
        if (webviewActivity.mAgentWeb != null) {
            if (webviewActivity.mAgentWeb.getWebCreator().getWebView().canGoBack()) {
                webviewActivity.ivBack.setClickable(true);
                webviewActivity.ivBack.setImageResource(R.mipmap.ic_back_dark);
            } else {
                webviewActivity.ivBack.setClickable(false);
                webviewActivity.ivBack.setImageResource(R.mipmap.ic_back);
            }
            if (webviewActivity.mAgentWeb.getWebCreator().getWebView().canGoForward()) {
                webviewActivity.ivForward.setClickable(true);
                webviewActivity.ivForward.setImageResource(R.mipmap.ic_forward_dark);
                return;
            }
            webviewActivity.ivForward.setClickable(false);
            webviewActivity.ivForward.setImageResource(R.mipmap.ic_forward);
        }
    }
}
