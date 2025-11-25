package me.tvspark.detector.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.JsResult;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebStorage;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
//import com.tencent.sonic.sdk.SonicSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.detector.base.utils.Logging;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class BrowserWebView extends WebView {
    private static long GC = -1;
    protected String GA;
    private List<Drawable> GB;
    private String GD;
    private long GF;
    private int GG;
    private int GH;
    private ViewConfiguration GI;
    private int GJ;
    private int GK;
    protected IFlyWebViewClient Gs;
    protected IFlyWebChromeClient Gt;
    protected IWebviewEventListener Gu;
    protected boolean Gv;
    protected boolean Gw;
    protected boolean Gx;
    protected boolean Gy;
    protected boolean Gz;
    protected Context context;
    private View mErrorView;

    static /* synthetic */ void de() {
    }

    public BrowserWebView(Context context) {
        super(context);
        this.Gw = true;
        this.Gy = true;
        this.Gz = false;
        this.GF = 0L;
        this.GG = 0;
        this.GH = 0;
        this.GI = ViewConfiguration.get(getContext());
        this.GJ = this.GI.getScaledDoubleTapSlop() * this.GI.getScaledDoubleTapSlop();
        this.GK = this.GI.getScaledTouchSlop() * this.GI.getScaledTouchSlop();
        this.context = context;
        setListenBackKeyEvent(false);
        setInitialScale(0);
        requestFocusFromTouch();
        setVerticalScrollbarOverlay(true);
        setHorizontalScrollbarOverlay(true);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        if (getOSVersionCode() >= 7) {
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            String path = getContext().getDir("database", 0).getPath();
            settings.setDatabasePath(path);
            settings.setGeolocationEnabled(true);
            settings.setGeolocationDatabasePath(path);
            settings.setAppCacheMaxSize(8388608L);
            settings.setAllowFileAccess(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCachePath(getContext().getDir("cache", 0).getPath());
        }
        if (getOSVersionCode() >= 16) {
            try {
                Method method = settings.getClass().getMethod("setAllowUniversalAccessFromFileURLs", Boolean.TYPE);
                if (method != null) {
                    method.invoke(settings, Boolean.TRUE);
                }
            } catch (Exception unused) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("reflect setAllowUniversalAccessFromFileURLs fail");
            }
        }
        if (getOSVersionCode() >= 8) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("SDK version >= 8(2.2) -> setPluginState(PluginState.OFF)");
            settings.setPluginState(WebSettings.PluginState.OFF);
        }
        this.Gs = new IFlyWebViewClient(this, (byte) 0);
        this.Gt = new IFlyWebChromeClient(this, (byte) 0);
        setWebViewClient(this.Gs);
        setWebChromeClient(this.Gt);
        setDownloadListener(new IFlyWebViewDownLoadListener());
        if (Build.VERSION.SDK_INT >= 9) {
            setOverScrollMode(2);
        }
    }

    public void setBrowserCoreListener(IWebviewEventListener iWebviewEventListener) {
        this.Gu = iWebviewEventListener;
    }

    public String getOriginUrl() {
        return this.GD;
    }

    public final void Kkkkkkkkkkkkkkkkkk(String str) {
        this.GD = str;
        loadUrl(str);
    }

    @Override // com.tencent.smtt.sdk.WebView
    public void loadUrl(String str) {
        try {
            if (str.startsWith("javascript:")) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("loadUrl :javascript:XXXXX");
            } else {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("loadUrl :".concat(String.valueOf(str)));
            }
            super.loadUrl(str);
        } catch (Exception unused) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("loadUrl error");
        }
    }

    @Override // com.tencent.smtt.sdk.WebView
    public void reload() {
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("reload, url is " + getUrl());
        super.reload();
        if (this.mErrorView != null) {
            this.mErrorView.setVisibility(View.GONE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[RETURN] */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            java.lang.String r0 = "onKeyDown begin, keyCode is "
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r1)
            me.tvspark.detector.base.utils.Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk(r0)
            r0 = 4
            if (r5 != r0) goto L72
            boolean r0 = r4.Gy
            if (r0 == 0) goto L72
            boolean r0 = r4.Gv
            r1 = 1
            if (r0 == 0) goto L63
            java.lang.String r0 = "onBack()"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "loadJavaScript:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = " ,current thread is "
            r2.append(r3)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            me.tvspark.detector.base.utils.Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk(r2)
            boolean r2 = r4.Gx
            if (r2 == 0) goto L46
            java.lang.String r0 = "webview is destroyed, so not loadJavaScript"
            me.tvspark.detector.base.utils.Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk(r0)
            goto L6c
        L46:
            android.content.Context r2 = r4.context
            if (r2 == 0) goto L5d
            android.content.Context r2 = r4.context
            boolean r2 = r2 instanceof android.app.Activity
            if (r2 == 0) goto L5d
            android.content.Context r2 = r4.context
            android.app.Activity r2 = (android.app.Activity) r2
            me.tvspark.detector.view.BrowserWebView$1 r3 = new me.tvspark.detector.view.BrowserWebView$1
            r3.<init>()
            r2.runOnUiThread(r3)
            goto L6c
        L5d:
            java.lang.String r0 = "context is null or is not activity context"
            me.tvspark.detector.base.utils.Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk(r0)
            goto L6c
        L63:
            boolean r0 = r4.canGoBack()
            if (r0 == 0) goto L6e
            r4.goBack()
        L6c:
            r0 = 1
            goto L6f
        L6e:
            r0 = 0
        L6f:
            if (r0 == 0) goto L72
            return r1
        L72:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: me.tvspark.detector.view.BrowserWebView.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onFocusChanged begin, focused is " + z + " ,isHandleFocusChange is " + this.Gw);
        if (getOSVersionCode() < 16 && this.Gw && z) {
            try {
                try {
                    Field declaredField = WebView.class.getDeclaredField("mDefaultScale");
                    declaredField.setAccessible(true);
                    declaredField.setFloat(this, 1.0f);
                } catch (IllegalAccessException unused) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("onFocusChanged error");
                } catch (IllegalArgumentException unused2) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("onFocusChanged error");
                } catch (NoSuchFieldException unused3) {
                    Field declaredField2 = WebView.class.getDeclaredField("mZoomManager");
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(this);
                    Field declaredField3 = declaredField2.getType().getDeclaredField("mDefaultScale");
                    declaredField3.setAccessible(true);
                    declaredField3.setFloat(obj, 1.0f);
                } catch (SecurityException unused4) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("onFocusChanged error");
                }
            } catch (Exception unused5) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("onFocusChanged error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOSVersionCode() {
        return Build.VERSION.SDK_INT;
    }

    /* loaded from: classes.dex */
    class IFlyWebChromeClient extends WebChromeClient {
        private IFlyWebChromeClient() {
        }

        /* synthetic */ IFlyWebChromeClient(BrowserWebView browserWebView, byte b) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onReceivedTitle, title is ".concat(String.valueOf(str)));
            super.onReceivedTitle(webView, str);
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (BrowserWebView.this.context != null && (BrowserWebView.this.context instanceof Activity)) {
                ((Activity) BrowserWebView.this.context).setProgress(i * 100);
            }
            super.onProgressChanged(webView, i);
        }

        @SuppressLint("ResourceType")
        @Override // com.tencent.smtt.sdk.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onJsAlert, url is " + str + " ,message is " + str2);
            if (BrowserWebView.this.getWindowToken() != null && BrowserWebView.this.getWindowToken().isBinderAlive()) {
                AlertDialog.Builder builder = new AlertDialog.Builder(BrowserWebView.this.getContext());
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String string = jSONArray.getString(0);
                    String string2 = jSONArray.getString(1);
                    builder.setTitle(string);
                    builder.setMessage(string2);
                } catch (JSONException unused) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onJsAlert error, so show a default dialog");
                    builder.setMessage(str2);
                    builder.setTitle("Alert");
                }
                builder.setCancelable(false);
                builder.setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: me.tvspark.detector.view.BrowserWebView.IFlyWebChromeClient.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                });
                builder.create();
                builder.show();
                return true;
            }
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onJsAlert begin, but windowToken is not valid, so return");
            return false;
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissionsCallback geolocationPermissionsCallback) {
            if (BrowserWebView.this.getOSVersionCode() >= 7) {
                geolocationPermissionsCallback.invoke(str, true, false);
                super.onGeolocationPermissionsShowPrompt(str, geolocationPermissionsCallback);
            }
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
            if (BrowserWebView.this.getOSVersionCode() >= 7) {
                quotaUpdater.updateQuota(j * 2);
            }
        }

        @Override // com.tencent.smtt.sdk.WebChromeClient
        public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
            if (BrowserWebView.this.getOSVersionCode() >= 7) {
                quotaUpdater.updateQuota(j2 * 2);
            }
        }
    }

    /* loaded from: classes.dex */
    class IFlyWebViewClient extends WebViewClient {
        private long GP;

        private IFlyWebViewClient() {
        }

        /* synthetic */ IFlyWebViewClient(BrowserWebView browserWebView, byte b) {
            this();
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("shouldOverrideUrlLoading url is ".concat(String.valueOf(str)));
            if (str != null && WebView.SCHEME_TEL.equals(str.substring(0, 4))) {
                if (!BrowserWebView.this.Gz) {
                    try {
                        BrowserWebView.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    } catch (Exception unused) {
                        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("startSystemBrowser() uriString = ".concat(String.valueOf(str)));
                    }
                    return true;
                }
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("sip tel number");
                return true;
            }
            if (str.startsWith("http") || str.startsWith("https") || str.startsWith("file") || str.startsWith("about")) {
                webView.loadUrl(str);
            } else {
                try {
                    BrowserWebView.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                } catch (Exception unused2) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("startActivity error, uriString = ".concat(String.valueOf(str)));
                }
            }
            return true;
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onLoadResource url is ".concat(String.valueOf(str)));
            if (BrowserWebView.this.Gu == null || BrowserWebView.this.Gu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webView, str)) {
                super.onLoadResource(webView, str);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onPageStarted url is " + str + " ,old url is " + BrowserWebView.this.getUrl());
            BrowserWebView.this.GA = str;
            this.GP = System.currentTimeMillis();
            super.onPageStarted(webView, str, bitmap);
            if (BrowserWebView.this.Gu != null) {
                BrowserWebView.this.Gu.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            long currentTimeMillis = System.currentTimeMillis() - this.GP;
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onPageFinished, " + str + " load time is: " + currentTimeMillis);
            super.onPageFinished(webView, str);
            if (BrowserWebView.this.Gu != null) {
                BrowserWebView.this.Gu.onPageFinished(webView, str);
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            BrowserWebView.this.stopLoading();
            super.onReceivedError(webView, i, str, str2);
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onReceivedError, errorCode is " + i + " ,description is: " + str + " ,failingUrl is " + str2);
            BrowserWebView.de();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(BrowserWebView.this.context.getResources().getAssets().open("errorpage/empty.htm")));
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        stringBuffer.append(readLine);
                    } else {
                        bufferedReader.close();
                        BrowserWebView.this.loadDataWithBaseURL(str2, stringBuffer.toString(), "text/html", "utf-8", str2);
                        return;
                    }
                }
            } catch (IOException unused) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("read errorpage faile");
            }
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onReceivedSslError, url is " + webView.getUrl());
            sslErrorHandler.proceed();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.GF <= ViewConfiguration.getJumpTapTimeout() && this.GG != 0 && this.GH != 0) {
                int x = ((int) motionEvent.getX()) - this.GG;
                int y = ((int) motionEvent.getY()) - this.GH;
                if ((x * x) + (y * y) < this.GJ) {
                    this.GF = currentTimeMillis;
                    this.GG = (int) motionEvent.getX();
                    this.GH = (int) motionEvent.getY();
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("------------->> webview-action : handle double-tap");
                    return true;
                }
            }
            this.GG = (int) motionEvent.getX();
            this.GH = (int) motionEvent.getY();
            this.GF = currentTimeMillis;
        } else if (motionEvent.getAction() == 2 && this.GG != 0 && this.GH != 0) {
            int x2 = ((int) motionEvent.getX()) - this.GG;
            int y2 = ((int) motionEvent.getY()) - this.GH;
            if ((x2 * x2) + (y2 * y2) >= this.GK) {
                this.GG = 0;
                this.GH = 0;
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("------------->> webview-action : cancel double-tap");
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("dispatchTouchEvent failed");
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class IFlyWebViewDownLoadListener implements DownloadListener {
        public IFlyWebViewDownLoadListener() {
        }

        @Override // com.tencent.smtt.sdk.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onDownloadStart url is " + str + " ,mimetype is " + str4 + " ,contentLength is " + j);
            try {
                BrowserWebView.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("startActivity error");
            }
        }
    }

    public void setListenBackKeyEvent(boolean z) {
        this.Gy = z;
    }

    public void setSkipTelNumber(boolean z) {
        this.Gz = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("refresh webview");
            if (this.mErrorView != null) {
                this.mErrorView.getVisibility();
            }
        }
    }

    private Drawable Kkkkkkkkkkkkkkkkk(String str) {
        Drawable drawable;
        try {
            InputStream open = this.context.getAssets().open("image/".concat(String.valueOf(str)));
            drawable = BitmapDrawable.createFromStream(open, null);
            try {
                if (this.GB == null) {
                    this.GB = new ArrayList();
                }
                if (!this.GB.contains(drawable)) {
                    this.GB.add(drawable);
                }
                open.close();
            } catch (IOException unused) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("获取资源图片失败：".concat(String.valueOf(str)));
                return drawable;
            }
        } catch (IOException unused2) {
            drawable = null;
        }
        return drawable;
    }

    private StateListDrawable getStateListDrawable() {
        Drawable Kkkkkkkkkkkkkkkkk = Kkkkkkkkkkkkkkkkk("btn_refresh_tryagain_nor_bg.png");
        Drawable Kkkkkkkkkkkkkkkkk2 = Kkkkkkkkkkkkkkkkk("btn_refresh_tryagain_press_bg.png");
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(View.PRESSED_ENABLED_STATE_SET, Kkkkkkkkkkkkkkkkk2);
        stateListDrawable.addState(View.ENABLED_FOCUSED_STATE_SET, Kkkkkkkkkkkkkkkkk2);
        stateListDrawable.addState(View.ENABLED_STATE_SET, Kkkkkkkkkkkkkkkkk);
        stateListDrawable.addState(View.FOCUSED_STATE_SET, Kkkkkkkkkkkkkkkkk2);
        stateListDrawable.addState(View.EMPTY_STATE_SET, Kkkkkkkkkkkkkkkkk);
        return stateListDrawable;
    }

    public String getCurrentUrl() {
        return this.GA;
    }
}
