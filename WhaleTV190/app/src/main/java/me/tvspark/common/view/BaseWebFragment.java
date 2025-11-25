package me.tvspark.common.view;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.util.ArrayList;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;

/* loaded from: classes.dex */
public abstract class BaseWebFragment extends BaseFragment {
    private String Fn;
    private WebView Fo;
    private WebView mWebView;

    public abstract void Kkkkkkkkkkkkkk(int i);

    public abstract void Www(String str);

    public abstract void Wwww(String str);

    public abstract WebView cS();

    public abstract boolean cX();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // me.tvspark.common.view.BaseFragment
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mWebView = cS();
        if (this.mWebView == null) {
            return;
        }
        IX5WebViewExtension x5WebViewExtension = this.mWebView.getX5WebViewExtension();
        if (x5WebViewExtension != null) {
            x5WebViewExtension.setScrollBarFadingEnabled(false);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("standardFullScreen", false);
            bundle2.putBoolean("supportLiteWnd", true);
            bundle2.putInt("DefaultVideoScreen", 2);
            x5WebViewExtension.invokeMiscMethod("setVideoParams", bundle2);
        }
        WebView webView = this.mWebView;
        webView.addJavascriptInterface(new InJavaScriptLocalObj(this, (byte) 0), "local_obj");
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setPluginState(WebSettings.PluginState.ON);
        webView.getSettings().setAllowFileAccess(true);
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
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: me.tvspark.common.view.BaseWebFragment.2
            @Override // com.tencent.smtt.sdk.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView2, String str) {
                return super.shouldInterceptRequest(webView2, str);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                if (BaseWebFragment.this.cX()) {
                    webView2.loadUrl(webResourceRequest.getUrl().toString());
                    return true;
                }
                ActivityJump.Wwwwwwwwwwwwwwwwwwww(BaseWebFragment.this.Fe, webResourceRequest.getUrl().toString());
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (BaseWebFragment.this.cX()) {
                    webView2.loadUrl(str);
                    return true;
                }
                ActivityJump.Wwwwwwwwwwwwwwwwwwww(BaseWebFragment.this.Fe, str);
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                super.onPageStarted(webView2, str, bitmap);
                BaseWebFragment.this.Wwww(str);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                BaseWebFragment.this.Www(str);
                webView2.loadUrl("javascript:window.local_obj.showSource('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>');");
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedError(WebView webView2, int i, String str, String str2) {
                super.onReceivedError(webView2, i, str, str2);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }
        });
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: me.tvspark.common.view.BaseWebFragment.3
            @Override // com.tencent.smtt.sdk.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
                BaseWebFragment.this.Kkkkkkkkkkkkkk(i);
            }
        });
        this.Fe.getWindow().getDecorView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: me.tvspark.common.view.BaseWebFragment.4
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ArrayList<View> arrayList = new ArrayList<>();
                BaseWebFragment.this.Fe.getWindow().getDecorView().findViewsWithText(arrayList, "QQ浏览器", 1);
                if (arrayList.size() > 0) {
                    arrayList.get(0).setVisibility(View.GONE);
                }
                if (TextUtils.isEmpty(BaseWebFragment.this.mWebView.getTitle())) {
                    return;
                }
                BaseWebFragment.this.Fe.getWindow().getDecorView().findViewsWithText(arrayList, BaseWebFragment.this.mWebView.getTitle(), 1);
                if (arrayList.size() > 0) {
                    ((TextView) arrayList.get(0)).setText((CharSequence) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class InJavaScriptLocalObj {
        private InJavaScriptLocalObj() {
        }

        /* synthetic */ InJavaScriptLocalObj(BaseWebFragment baseWebFragment, byte b) {
            this();
        }

        @JavascriptInterface
        public final void showSource(final String str) {
            BaseWebFragment.this.Fe.runOnUiThread(new Runnable() { // from class: me.tvspark.common.view.BaseWebFragment.InJavaScriptLocalObj.1
                @Override // java.lang.Runnable
                public void run() {
                    String unused = BaseWebFragment.this.Fn;
                }
            });
        }
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.mWebView != null) {
            this.mWebView.onPause();
        }
        if (this.Fo != null) {
            this.Fo.onPause();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.mWebView != null) {
            try {
                this.mWebView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
                this.mWebView.clearCache(true);
                this.mWebView.clearHistory();
                this.mWebView.setWebChromeClient(null);
                this.mWebView.pauseTimers();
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
                this.Fo.pauseTimers();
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

    /* JADX INFO: Access modifiers changed from: protected */
    public final void loadUrl(String str) {
        boolean IIllllllll = AppUtils.IIllllllll(this.Fe);
        if (IIllllllll) {
            Toast.makeText(this.Fe, "请关闭网络代理后重试", 1).show();
        }
        if (IIllllllll) {
            return;
        }
        this.Fn = str;
        if (this.mWebView != null) {
            this.mWebView.stopLoading();
            this.mWebView.loadUrl(str);
        }
    }
}
