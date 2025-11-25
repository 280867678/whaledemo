package me.tvspark.common.view;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.TextView;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.util.ArrayList;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.R;

/* loaded from: classes.dex */
public abstract class BaseWebActivity<T extends IPresenter> extends BaseActivity<T> {
    protected String Fn;
    private WebView Fo;
    protected WebView mWebView;

    public abstract void Kkkkkkkkkkkkkkk(int i);

    public abstract WebView cS();

    public abstract String cT();

    public abstract void cU();

    public abstract void cV();

    public abstract void cW();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void stopLoading() {
        if (this.mWebView != null) {
            this.mWebView.stopLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (cK()) {
            return;
        }
        this.Fn = str2;
        if (this.mWebView != null) {
            this.mWebView.stopLoading();
            this.mWebView.loadDataWithBaseURL(str, str2, "text/html", "utf-8", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView) {
        IX5WebViewExtension x5WebViewExtension = webView.getX5WebViewExtension();
        if (x5WebViewExtension != null) {
            x5WebViewExtension.setScrollBarFadingEnabled(false);
            Bundle bundle = new Bundle();
            bundle.putBoolean("standardFullScreen", false);
            bundle.putBoolean("supportLiteWnd", true);
            bundle.putInt("DefaultVideoScreen", 2);
            x5WebViewExtension.invokeMiscMethod("setVideoParams", bundle);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView) {
        webView.getView().setBackgroundColor(ContextCompat.getColor(this.Fe, R.color.bg_half_player));
        webView.addJavascriptInterface(new InJavaScriptLocalObj(this, (byte) 0), "local_obj");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setPluginState(WebSettings.PluginState.ON);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setLoadsImagesAutomatically(false);
        webView.getSettings().setBlockNetworkImage(true);
        webView.getSettings().setCacheMode(-1);
        webView.getSettings().setDatabasePath(this.Fh);
        webView.getSettings().setAppCachePath(this.Fh);
        webView.getSettings().setDomStorageEnabled(false);
        webView.getSettings().setDatabaseEnabled(false);
        webView.getSettings().setAppCacheEnabled(false);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        if (Build.VERSION.SDK_INT >= 21) {
            webView.getSettings().setMixedContentMode(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.tvspark.common.view.BaseActivity
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mWebView = cS();
        if (this.mWebView == null) {
            return;
        }
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mWebView);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mWebView);
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: me.tvspark.common.view.BaseWebActivity.2
            @Override // com.tencent.smtt.sdk.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                BaseWebActivity.this.Kkkkkkkkkkkkkkk(i);
            }
        });
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: me.tvspark.common.view.BaseWebActivity.3
            @Override // com.tencent.smtt.sdk.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                BaseWebActivity.this.cU();
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                BaseWebActivity.this.cV();
                webView.loadUrl("javascript:window.local_obj.showSource('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                BaseWebActivity.this.cW();
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }
        });
        getWindow().getDecorView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: me.tvspark.common.view.BaseWebActivity.4
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ArrayList<View> arrayList = new ArrayList<>();
                BaseWebActivity.this.getWindow().getDecorView().findViewsWithText(arrayList, "QQ浏览器", 1);
                if (arrayList.size() > 0) {
                    arrayList.get(0).setVisibility(View.GONE);
                }
                if (TextUtils.isEmpty(BaseWebActivity.this.mWebView.getTitle())) {
                    return;
                }
                BaseWebActivity.this.getWindow().getDecorView().findViewsWithText(arrayList, BaseWebActivity.this.mWebView.getTitle(), 1);
                if (arrayList.size() > 0) {
                    ((TextView) arrayList.get(0)).setText(BaseWebActivity.this.cT());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class InJavaScriptLocalObj {
        private InJavaScriptLocalObj() {
        }

        /* synthetic */ InJavaScriptLocalObj(BaseWebActivity baseWebActivity, byte b) {
            this();
        }

        @JavascriptInterface
        public final void showSource(final String str) {
            BaseWebActivity.this.Fe.runOnUiThread(new Runnable() { // from class: me.tvspark.common.view.BaseWebActivity.InJavaScriptLocalObj.1
                @Override // java.lang.Runnable
                public void run() {
                    String unused = BaseWebActivity.this.Fn;
                }
            });
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.mWebView != null) {
            this.mWebView.onPause();
        }
        if (this.Fo != null) {
            this.Fo.onPause();
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mWebView != null) {
            try {
                this.mWebView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
                this.mWebView.clearCache(true);
                this.mWebView.clearHistory();
                this.mWebView.setWebChromeClient(null);
                try {
                    ((ViewGroup) this.mWebView.getParent()).removeView(this.mWebView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.mWebView.destroy();
                this.mWebView = null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.Fo != null) {
            try {
                this.Fo.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
                this.Fo.clearCache(true);
                this.Fo.clearHistory();
                this.Fo.setWebChromeClient(null);
                try {
                    ((ViewGroup) this.Fo.getParent()).removeView(this.Fo);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                this.Fo.destroy();
                this.Fo = null;
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        cR();
    }
}
