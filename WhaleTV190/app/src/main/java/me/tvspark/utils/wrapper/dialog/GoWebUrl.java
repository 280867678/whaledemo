package me.tvspark.utils.wrapper.dialog;

import android.app.Activity;
import android.content.Intent;
import android.net.http.SslError;
import android.os.Build;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.MimeTypeMap;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.stub.StubApp;
import com.tencent.sonic.sdk.SonicConfig;
import com.tencent.sonic.sdk.SonicEngine;
import com.tencent.sonic.sdk.SonicSession;
import com.tencent.sonic.sdk.SonicSessionConfig;
import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.LinkedBlockingQueue;
import me.tvspark.CApplication;
import me.tvspark.detector.detect.interfaces.IDetectEventListener;
import me.tvspark.detector.detect.webview.WebViewDetectHandler;
import me.tvspark.detector.view.BrowserWebView;
import me.tvspark.utils.CountDownTimerUtil;
import me.tvspark.utils.sniffer.DetectedVideoInfo;
import me.tvspark.utils.sniffer.SonicJavaScriptInterface;
import me.tvspark.utils.sniffer.SonicRuntimeImpl;
import me.tvspark.utils.sniffer.SonicSessionClientImpl;
import me.tvspark.utils.sniffer.VideoFormatUtil;
import me.tvspark.utils.sniffer.VideoInfo;
import me.tvspark.utils.sniffer.VideoSniffer;
import me.tvspark.utils.wifitransfer.ServerRunner;
import me.tvspark.utils.wrapper.dialog.DialogParse;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class GoWebUrl {
    public static LinkedBlockingQueue<DetectedVideoInfo> NG = new LinkedBlockingQueue<>();
    private Activity MJ;
    private VideoSniffer NF;
    private SonicSession NH;
    private SonicSessionClientImpl NI;
    private WebViewDetectHandler NJ;
    private SnifferCallback NK;
    private int Nh;
    private DialogParse.PaseResultSnifferCallback Nk;
    private String episodeNum;
    private String episodeUrl;
    private WebView mWebView;
    private String videoTitle;
    private int ND = 0;
    private SortedMap<String, VideoInfo> KF = Collections.synchronizedSortedMap(new TreeMap());
    private boolean NM = true;
    private boolean NN = true;
    private CountDownTimerUtil NP = new CountDownTimerUtil() { // from class: me.tvspark.utils.wrapper.dialog.GoWebUrl.1
        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onFinish() {
            GoWebUrl.this.NM = true;
            cancel();
            GoWebUrl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoWebUrl.this);
        }

        @Override // me.tvspark.utils.CountDownTimerUtil
        public final void onTick(long j) {
            if (!GoWebUrl.this.MJ.isFinishing()) {
                if (j / 1000 == 1) {
                    GoWebUrl.this.NM = true;
                    cancel();
                    GoWebUrl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoWebUrl.this);
                    return;
                }
                return;
            }
            cancel();
            GoWebUrl.this.NP = null;
        }
    };
    private IDetectEventListener NQ = new IDetectEventListener() { // from class: me.tvspark.utils.wrapper.dialog.GoWebUrl.2
    };

    /* loaded from: classes.dex */
    public interface SnifferCallback {
        void Illlllllllll(String str);

        void Illllllllllll(String str);
    }

    public GoWebUrl(Activity activity, String str, String str2, String str3, int i, SnifferCallback snifferCallback) {
        this.videoTitle = "";
        this.episodeNum = "";
        this.NI = null;
        this.MJ = activity;
        this.videoTitle = str2;
        this.episodeNum = str3;
        this.episodeUrl = str;
        this.Nh = i;
        this.NK = snifferCallback;
        this.mWebView = new WebView(this.MJ);
        this.mWebView.setLayoutParams(new LinearLayout.LayoutParams(1, 1));
        ((ViewGroup) this.MJ.findViewById(16908290)).addView(this.mWebView);
        this.mWebView.clearFocus();
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setCacheMode(-1);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSavePassword(true);
        settings.setSaveFormData(true);
        settings.setTextZoom(100);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDatabaseEnabled(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setAppCacheEnabled(true);
        settings.setUserAgentString(CApplication.userAgent);
        settings.setLoadsImagesAutomatically(false);
        settings.setBlockNetworkImage(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAppCachePath(this.MJ.getCacheDir().getAbsolutePath());
        settings.setGeolocationDatabasePath(this.MJ.getDir("database", 0).getPath());
        settings.setGeolocationEnabled(true);
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.createInstance(StubApp.getOrigApplicationContext(this.MJ.getApplicationContext()));
        }
        cookieManager.setAcceptCookie(true);
        if (Build.VERSION.SDK_INT >= 21) {
            cookieManager.setAcceptThirdPartyCookies(this.mWebView, true);
        }
        WebView webView = this.mWebView;
        CookieManager cookieManager2 = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.createInstance(this.MJ);
        }
        cookieManager2.setAcceptCookie(true);
        if (Build.VERSION.SDK_INT >= 21) {
            cookieManager2.setAcceptThirdPartyCookies(webView, true);
        }
        this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
        Intent intent = new Intent();
        intent.putExtra("loadUrlTime", System.currentTimeMillis());
        this.mWebView.addJavascriptInterface(new SonicJavaScriptInterface(this.NI, intent), "sonic");
        this.mWebView.setWebViewClient(new MainWebViewClient());
        this.mWebView.setWebChromeClient(new MainWebChromeClient());
        try {
            if (!SonicEngine.isGetInstanceAllowed()) {
                SonicEngine.createInstance(new SonicRuntimeImpl(this.MJ), new SonicConfig.Builder().build());
            }
            SonicSessionConfig.Builder builder = new SonicSessionConfig.Builder();
            builder.setSupportLocalServer(true);
            this.NH = SonicEngine.getInstance().createSession(this.episodeUrl, builder.build());
            if (this.NH != null) {
                SonicSession sonicSession = this.NH;
                SonicSessionClientImpl sonicSessionClientImpl = new SonicSessionClientImpl();
                this.NI = sonicSessionClientImpl;
                sonicSession.bindClient(sonicSessionClientImpl);
            }
        } catch (Exception e) {
            e.printStackTrace();
            new StringBuilder("create sonic session fail!").append(e.getMessage());
        }
        this.NJ = new WebViewDetectHandler(this.MJ);
        WebViewDetectHandler webViewDetectHandler = this.NJ;
        IDetectEventListener iDetectEventListener = this.NQ;
        if (iDetectEventListener == null) {
            throw new NullPointerException("observer == null");
        }
        synchronized (webViewDetectHandler) {
            if (!webViewDetectHandler.mObservers.contains(iDetectEventListener)) {
                webViewDetectHandler.mObservers.add(iDetectEventListener);
            }
        }
        this.NF = new VideoSniffer(this.KF);
        if (EventBus.fg().Wwwwww(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    private void eA() {
        if (this.NF != null) {
            this.NF.Uuuu = false;
            this.NF = null;
        }
        if (this.NP != null) {
            this.NP.cancel();
            this.NP = null;
        }
        if (this.NH != null) {
            this.NH.destroy();
            this.NH = null;
        }
        if (this.mWebView != null) {
            try {
                this.mWebView.loadUrl("about:blank");
                this.mWebView.clearCache(true);
                this.mWebView.clearHistory();
                this.mWebView.setWebViewClient(null);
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

    private void eB() {
        if (this.NJ != null) {
            this.NJ.Wwwwwwww(this.NQ);
            WebViewDetectHandler webViewDetectHandler = this.NJ;
            try {
                webViewDetectHandler.Uuuu = false;
                for (Map.Entry<String, BrowserWebView> entry : webViewDetectHandler.Gb.entrySet()) {
                    entry.getValue().stopLoading();
                    entry.getValue().Kkkkkkkkkkkkkkkkkk("about:blank");
                }
                webViewDetectHandler.FX.FU.clear();
                webViewDetectHandler.FY.clear();
                webViewDetectHandler.FZ.FV.clear();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void ez() {
        ServerRunner.ei();
        if (EventBus.fg().Wwwwww(this)) {
            EventBus.getDefault().unregister(this);
        }
        eA();
        eB();
        NG.clear();
    }

    public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.PaseResultSnifferCallback paseResultSnifferCallback) {
        this.Nk = paseResultSnifferCallback;
        if (this.NF != null) {
            this.NM = false;
            this.NF.ed();
        }
        if (this.NI != null) {
            this.NI.Kv = this.mWebView;
            this.NI.clientReady();
            return true;
        }
        this.mWebView.stopLoading();
        this.mWebView.loadUrl(this.episodeUrl);
        return true;
    }

    /* loaded from: classes.dex */
    class MainWebChromeClient extends WebChromeClient {
        MainWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            GoWebUrl.this.ND = i;
            if (i != 100 || GoWebUrl.this.NH == null) {
                return;
            }
            GoWebUrl.this.NH.getSessionClient().pageFinish(GoWebUrl.this.episodeUrl);
        }
    }

    /* loaded from: classes.dex */
    class MainWebViewClient extends WebViewClient {
        MainWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if ((webResourceRequest.getUrl().toString().startsWith(SonicSession.OFFLINE_MODE_HTTP) || webResourceRequest.getUrl().toString().startsWith("https")) && !webResourceRequest.getUrl().toString().startsWith("intent")) {
                if (VideoFormatUtil.Illlllllllllllllll(MimeTypeMap.getFileExtensionFromUrl(webResourceRequest.getUrl().toString()))) {
                    LinkedBlockingQueue<DetectedVideoInfo> linkedBlockingQueue = GoWebUrl.NG;
                    String uri = webResourceRequest.getUrl().toString();
                    String str = GoWebUrl.this.episodeUrl;
                    linkedBlockingQueue.add(new DetectedVideoInfo(uri, str, GoWebUrl.this.videoTitle + " - " + GoWebUrl.this.episodeNum));
                    return true;
                }
                webView.loadUrl(webResourceRequest.getUrl().toString());
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP) || str.startsWith("https")) {
                if (VideoFormatUtil.Illlllllllllllllll(MimeTypeMap.getFileExtensionFromUrl(str))) {
                    LinkedBlockingQueue<DetectedVideoInfo> linkedBlockingQueue = GoWebUrl.NG;
                    String str2 = GoWebUrl.this.episodeUrl;
                    linkedBlockingQueue.add(new DetectedVideoInfo(str, str2, GoWebUrl.this.videoTitle + " - " + GoWebUrl.this.episodeNum));
                    return true;
                }
                webView.loadUrl(str);
                return super.shouldOverrideUrlLoading(webView, str);
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            if (Build.VERSION.SDK_INT >= 21) {
                LinkedBlockingQueue<DetectedVideoInfo> linkedBlockingQueue = GoWebUrl.NG;
                String uri = webResourceRequest.getUrl().toString();
                String str = GoWebUrl.this.episodeUrl;
                linkedBlockingQueue.add(new DetectedVideoInfo(uri, str, GoWebUrl.this.videoTitle + " - " + GoWebUrl.this.episodeNum));
                if (GoWebUrl.this.NH != null) {
                    return (WebResourceResponse) GoWebUrl.this.NH.getSessionClient().requestResource(webResourceRequest.getUrl().toString());
                }
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            LinkedBlockingQueue<DetectedVideoInfo> linkedBlockingQueue = GoWebUrl.NG;
            String str2 = GoWebUrl.this.episodeUrl;
            linkedBlockingQueue.add(new DetectedVideoInfo(str, str2, GoWebUrl.this.videoTitle + " - " + GoWebUrl.this.episodeNum));
            if (GoWebUrl.this.NH != null) {
                return (WebResourceResponse) GoWebUrl.this.NH.getSessionClient().requestResource(str);
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSnifferVideo(VideoInfo videoInfo) {
        if (videoInfo.KB) {
            if (this.Nk != null) {
                new StringBuilder("--sniffer end -- ").append(videoInfo.url);
                this.Nk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Nh, videoInfo.url);
                return;
            }
            return;
        }
        if (this.NK != null && !TextUtils.isEmpty(videoInfo.KE)) {
            this.NK.Illlllllllll(videoInfo.KE);
        }
        if (!TextUtils.isEmpty(videoInfo.KD)) {
            String Illllllllllllllll = VideoFormatUtil.Illllllllllllllll(videoInfo.KD);
            if (!TextUtils.isEmpty(Illllllllllllllll)) {
                LinkedBlockingQueue<DetectedVideoInfo> linkedBlockingQueue = NG;
                String str = this.episodeUrl;
                linkedBlockingQueue.add(new DetectedVideoInfo(Illllllllllllllll, str, this.videoTitle + " - " + this.episodeNum));
            }
            if (this.NK != null) {
                this.NK.Illllllllllll(videoInfo.KD);
            }
        }
        if (this.ND == 100) {
            if (this.NP != null) {
                this.NP.cancel();
                this.NP.dV();
            }
        } else if (this.NP != null) {
            this.NP.cancel();
        }
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GoWebUrl goWebUrl) {
        new StringBuilder("--isSnifferEnd end -- ").append(goWebUrl.NM);
        new StringBuilder("--isWebDetectEnd end -- ").append(goWebUrl.NN);
        if (goWebUrl.NM) {
            goWebUrl.eA();
        }
        if (goWebUrl.NN) {
            goWebUrl.eB();
        }
        if (goWebUrl.NM && goWebUrl.NN && goWebUrl.Nk != null) {
            goWebUrl.Nk.ey();
        }
    }
}
