package me.tvspark.utils.wrapper.dialog;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import com.tencent.sonic.sdk.SonicSession;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.wrapper.dialog.DialogParse;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Selector;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class GoIframe {
    private Activity MJ;
    private int Nh;
    private DialogParse.PaseResultSnifferCallback Nk;
    private boolean Nt;
    private String Nx;
    private String baseUrl;
    private String detailUrl;
    private String episodeNum;
    private String episodeUrl;
    private boolean isCanIframe;
    private WebView mWebView;
    private String videoTitle;
    private boolean Nu = false;
    private String Nv = "";
    private String Nw = "";
    private int Ny = 0;
    private int Nz = 1;

    public GoIframe(Activity activity, String str, String str2, String str3, String str4, String str5, int i, boolean z) {
        this.videoTitle = "";
        this.episodeNum = "";
        this.detailUrl = "";
        this.baseUrl = "";
        this.Nx = "";
        this.MJ = activity;
        this.detailUrl = str2;
        this.baseUrl = str;
        this.isCanIframe = z;
        this.videoTitle = str4;
        this.episodeNum = str5;
        this.episodeUrl = str3;
        this.Nh = i;
        this.mWebView = new WebView(this.MJ);
        this.mWebView.addJavascriptInterface(new InJavaScriptLocalObj(this, (byte) 0), "local_obj");
        this.mWebView.getSettings().setJavaScriptEnabled(true);
        this.mWebView.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.mWebView.getSettings().setAllowFileAccess(true);
        this.mWebView.getSettings().setMediaPlaybackRequiresUserGesture(true);
        this.mWebView.getSettings().setLoadsImagesAutomatically(false);
        this.mWebView.getSettings().setBlockNetworkImage(true);
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: me.tvspark.utils.wrapper.dialog.GoIframe.1
            @Override // com.tencent.smtt.sdk.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str6) {
                return super.shouldInterceptRequest(webView, str6);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                if (webResourceRequest.getUrl().toString().contains("www.baidu.com")) {
                    return true;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("Referer", GoIframe.this.baseUrl);
                webView.loadUrl(webResourceRequest.getUrl().toString(), hashMap);
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str6) {
                if (str6.contains("www.baidu.com")) {
                    return true;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("Referer", GoIframe.this.baseUrl);
                webView.loadUrl(str6, hashMap);
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageStarted(WebView webView, String str6, Bitmap bitmap) {
                super.onPageStarted(webView, str6, bitmap);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageFinished(WebView webView, String str6) {
                super.onPageFinished(webView, str6);
                if (GoIframe.this.Nt) {
                    webView.loadUrl("javascript:setTimeout(\"window.local_obj.showSource('<html>'+document.getElementsByTagName('html')[0].innerHTML+'</html>')\",3000);");
                }
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str6, String str7) {
                super.onReceivedError(webView, i2, str6, str7);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }
        });
        this.Nx = str;
    }

    public final void ez() {
        this.Nu = false;
        if (this.mWebView != null) {
            try {
                this.mWebView.loadUrl("about:blank");
                this.mWebView.clearCache(true);
                this.mWebView.clearHistory();
                this.mWebView.setWebChromeClient(null);
                this.mWebView.stopLoading();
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
    }

    public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.PaseResultSnifferCallback paseResultSnifferCallback) {
        this.Nk = paseResultSnifferCallback;
        this.Nu = false;
        if (this.isCanIframe) {
            Illlllllll(this.episodeUrl);
            return true;
        }
        Illllllll(this.episodeUrl);
        return true;
    }

    private boolean Illllllllll(String str) {
        try {
            Element first = Selector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("video", Jsoup.IIlllllllll(str)).first();
            if (first == null || !first.hasAttr("src")) {
                return false;
            }
            this.Nw = first.attr("src");
            if (TextUtils.isEmpty(this.Nw)) {
                if (this.Nk != null) {
                    this.Nu = false;
                    this.Nk.ey();
                }
            } else {
                if (!this.Nw.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    this.Nw = this.Nx + this.Nw;
                }
                if (this.Nk != null) {
                    this.Nu = false;
                    this.Nk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Nh, this.Nw);
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* loaded from: classes.dex */
    class InJavaScriptLocalObj {
        private InJavaScriptLocalObj() {
        }

        /* synthetic */ InJavaScriptLocalObj(GoIframe goIframe, byte b) {
            this();
        }

        @JavascriptInterface
        public void iframe(final String str) {
            GoIframe.this.MJ.runOnUiThread(new Runnable() { // from class: me.tvspark.utils.wrapper.dialog.GoIframe.InJavaScriptLocalObj.1
                @Override // java.lang.Runnable
                public void run() {
                    GoIframe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoIframe.this, str);
                }
            });
        }

        @JavascriptInterface
        public void showSource(final String str) {
            GoIframe.this.MJ.runOnUiThread(new Runnable() { // from class: me.tvspark.utils.wrapper.dialog.GoIframe.InJavaScriptLocalObj.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GoIframe.this.Nu || TextUtils.isEmpty(str) || str.equals("<html><head></head><body></body></html>")) {
                        return;
                    }
                    GoIframe.this.Nu = true;
                    GoIframe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoIframe.this, str);
                }
            });
        }
    }

    private void Illlllllll(String str) {
        if (AppUtils.IIllllllll(this.MJ)) {
            return;
        }
        BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.baseUrl, "").get(str).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.utils.wrapper.dialog.GoIframe.2
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    GoIframe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoIframe.this, response.body().string());
                } catch (Exception e) {
                    e.printStackTrace();
                    if (GoIframe.this.Nk != null) {
                        GoIframe.this.Nu = false;
                        DialogParse.PaseResultSnifferCallback paseResultSnifferCallback = GoIframe.this.Nk;
                        int unused = GoIframe.this.Nh;
                        paseResultSnifferCallback.ey();
                    }
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                th.printStackTrace();
                if (GoIframe.this.Nk != null) {
                    GoIframe.this.Nu = false;
                    DialogParse.PaseResultSnifferCallback paseResultSnifferCallback = GoIframe.this.Nk;
                    int unused = GoIframe.this.Nh;
                    paseResultSnifferCallback.ey();
                }
            }
        });
    }

    private void Illllllll(String str) {
        this.Nt = true;
        this.mWebView.stopLoading();
        this.mWebView.loadUrl(str);
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoIframe goIframe, String str) {
        if (TextUtils.isEmpty(str)) {
            if (goIframe.Nk != null) {
                goIframe.Nu = false;
                goIframe.Nk.ey();
            }
        } else if (goIframe.Illllllllll(str)) {
        } else {
            if (goIframe.Ny == goIframe.Nz) {
                if (goIframe.Nk != null) {
                    goIframe.Nu = false;
                    goIframe.Nk.ey();
                    return;
                }
                return;
            }
            String str2 = "";
            Iterator<Element> it = Selector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("iframe", Jsoup.IIlllllllll(str)).iterator();
            while (it.hasNext()) {
                Element next = it.next();
                goIframe.baseUrl.hashCode();
                if (next.hasAttr("width") && next.hasAttr("height") && next.hasAttr("src")) {
                    String attr = next.attr("height");
                    if (next.attr("width").equals("100%") && !attr.equals("0%") && !attr.equals("0") && !attr.equals("0px")) {
                        str2 = next.attr("src");
                        if (!TextUtils.isEmpty(str2)) {
                            str2.endsWith("html");
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    Matcher matcher = Pattern.compile("^(http|https)://[^/]+").matcher(str2);
                    if (matcher.find()) {
                        goIframe.Nx = matcher.group(0);
                    }
                }
                goIframe.Ny++;
                String str3 = "<!DOCTYPE html>\n<html>\n  <head>\n    <meta charset=\"UTF-8\">\n    <title>" + goIframe.videoTitle + "-" + goIframe.episodeNum + "</title>\n    <style type=\"text/css\">  \n    html,body {  \n     padding: 0px;  \n     margin: 0px;  \n     color:#000000;  \n     width: 100%;  \n     height: 100%;  \n    }  \n    </style>  \n  </head>\n  <body>\n<script type=\"text/javascript\">\n            function documentIsReady() {\n                setTimeout(\"local_obj.iframe(document.getElementById('cciframe').contentWindow.document.body.innerHTML)\",2000);\n            }\n </script>\n" + ("<iframe id=\"cciframe\" name=\"cciframe\" onload=\"documentIsReady(this)\" width=\"100%\" height=\"100%\" src=\"" + str2 + "\" frameborder=\"0\" border=\"0\" marginwidth=\"0\" marginheight=\"0\" scrolling=\"no\"></iframe>\n") + "  </body>\n</html>";
                if (TextUtils.isEmpty(goIframe.Nv)) {
                    goIframe.Nv = str2;
                }
                if (goIframe.Ny == goIframe.Nz) {
                    if (goIframe.Nk != null) {
                        goIframe.Nu = false;
                        goIframe.Nk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(goIframe.Nh, str3);
                    }
                } else if (goIframe.Ny < goIframe.Nz) {
                    goIframe.Nt = false;
                    goIframe.mWebView.stopLoading();
                    goIframe.mWebView.loadDataWithBaseURL(goIframe.baseUrl, str3, "text/html", "utf-8", null);
                } else if (goIframe.Nk != null) {
                    goIframe.Nu = false;
                    goIframe.Nk.ey();
                }
            } else if (goIframe.Nk != null) {
                goIframe.Nu = false;
                goIframe.Nk.ey();
            }
        }
    }
}
