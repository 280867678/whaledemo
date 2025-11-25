package me.tvspark.detector.detect.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.sdk.WebView;
import java.lang.Thread;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;
import me.tvspark.detector.base.IObjectFactory;
import me.tvspark.detector.base.LockWaitNotifyHelper;
import me.tvspark.detector.base.ObjectPool;
import me.tvspark.detector.base.TaskRunner;
import me.tvspark.detector.base.WeakReferenceHelper;
import me.tvspark.detector.base.utils.Logging;
import me.tvspark.detector.base.utils.Utils;
import me.tvspark.detector.detect.AbsDetectHandler;
import me.tvspark.detector.detect.entities.DetectingItem;
import me.tvspark.detector.detect.helper.DetectingItemHelper;
import me.tvspark.detector.jsdetector.JSResourceDetector;
import me.tvspark.detector.jsdetector.ResourceDetectorJSInterface;
import me.tvspark.detector.view.BrowserWebView;
import me.tvspark.detector.view.WebviewEventAdapter;

/* loaded from: classes.dex */
public class WebViewDetectHandler extends AbsDetectHandler {
    private Context mContext;
    private ObjectPool<BrowserWebView> FW = new ObjectPool<>();
    public DetectingItemHelper FX = new DetectingItemHelper();
    public LinkedBlockingQueue<String> FY = new LinkedBlockingQueue<>();
    public ExcludedWebsiteHelper FZ = new ExcludedWebsiteHelper();
    String Ga = "";
    public HashMap<String, BrowserWebView> Gb = new HashMap<>();
    public boolean Uuuu = true;
    private LockWaitNotifyHelper Gc = new LockWaitNotifyHelper();
    Thread Gd = new Thread() { // from class: me.tvspark.detector.detect.webview.WebViewDetectHandler.1
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            StringBuilder sb = new StringBuilder("thread (");
            sb.append(Thread.currentThread().getId());
            sb.append(") :start");
            while (WebViewDetectHandler.this.Uuuu) {
                try {
                    final String str = (String) WebViewDetectHandler.this.FY.take();
                    final BrowserWebView browserWebView = (BrowserWebView) WebViewDetectHandler.this.FW.pop();
                    WebViewDetectHandler.this.Gc.cZ();
                    WebViewDetectHandler.this.Gb.put(str, browserWebView);
                    TaskRunner.dc().post(new Runnable() { // from class: me.tvspark.detector.detect.webview.WebViewDetectHandler.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnonymousClass1.this, browserWebView, str);
                        }
                    });
                    WebViewDetectHandler.this.Gc.da();
                } catch (InterruptedException unused) {
                    Logging.Kkkkkkkkkkkkkkkkkkkkkkkkk("run()| error happened");
                }
            }
            StringBuilder sb2 = new StringBuilder("thread (");
            sb2.append(Thread.currentThread().getId());
            sb2.append(") :exited");
        }

        static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnonymousClass1 anonymousClass1, BrowserWebView browserWebView, String str) {
            try {
                browserWebView.Kkkkkkkkkkkkkkkkkk(str);
                WebViewDetectHandler.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onDetectUrlBegin", WebViewDetectHandler.this.FX.Kkkkkkkkkkkkkkkkkkkkkk(str), str);
            } finally {
                WebViewDetectHandler.this.Gc.db();
            }
        }
    };
    private IObjectFactory<BrowserWebView> Ge = new IObjectFactory<BrowserWebView>() { // from class: me.tvspark.detector.detect.webview.WebViewDetectHandler.2
        @Override // me.tvspark.detector.base.IObjectFactory
        public final /* synthetic */ BrowserWebView cY() {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("createObject()");
            BrowserWebView browserWebView = new BrowserWebView(WebViewDetectHandler.this.mContext);
            browserWebView.addJavascriptInterface(new ResourceDetectorJSInterface(browserWebView, new DetectActionListener(browserWebView)), "resourceDetectorListener");
            browserWebView.getSettings().setLoadsImagesAutomatically(false);
            browserWebView.getSettings().setBlockNetworkImage(true);
            CookieManager.getInstance().setAcceptCookie(true);
            browserWebView.setBrowserCoreListener(new MyBrowserCoreListener(browserWebView));
            return browserWebView;
        }
    };

    public WebViewDetectHandler(Context context) {
        this.FW.FA = this.Ge;
        this.FW.FB = 5;
        this.mContext = context;
    }

    /* loaded from: classes.dex */
    class DetectActionListener implements ResourceDetectorJSInterface.IActionListener {
        private BrowserWebView Gi;

        public DetectActionListener(BrowserWebView browserWebView) {
            this.Gi = browserWebView;
        }

        @Override // me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.IActionListener
        public final void Kkkkkkkkkkkkkkkkkkkk(String str) {
            if (WebViewDetectHandler.this.FZ.Kkkkkkkkkkkkkkkkkkkkk(str) || str.equals(WebViewDetectHandler.this.Ga)) {
                Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("openUrl()| the url is excluded");
                return;
            }
            WebViewDetectHandler webViewDetectHandler = WebViewDetectHandler.this;
            String originUrl = this.Gi.getOriginUrl();
            if (Utils.isEmpty(str) || webViewDetectHandler.FZ.Kkkkkkkkkkkkkkkkkkkkk(str)) {
                return;
            }
            if (Utils.isEmpty(originUrl)) {
                webViewDetectHandler.Ga = str;
                webViewDetectHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onDetectProgressBegin", str);
            }
            DetectingItemHelper detectingItemHelper = webViewDetectHandler.FX;
            if (!Utils.isEmpty(str)) {
                if (Utils.isEmpty(originUrl)) {
                    detectingItemHelper.FU.add(new DetectingItem(str));
                } else {
                    Iterator<DetectingItem> it = detectingItemHelper.FU.iterator();
                    while (it.hasNext()) {
                        it.next().Wwwwwwwwwwwwwwwwwwwwwwwwww(str, originUrl);
                    }
                }
            }
            webViewDetectHandler.FY.add(str);
            if (Thread.State.NEW == webViewDetectHandler.Gd.getState()) {
                webViewDetectHandler.Gd.start();
            }
        }

        @Override // me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.IActionListener
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3) {
            if (str2 == null) {
                str2 = "";
            }
            WebViewDetectHandler.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onDetected", WebViewDetectHandler.this.FX.Kkkkkkkkkkkkkkkkkkkkkk(str2), str, str3);
        }

        @Override // me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.IActionListener
        public final void Kkkkkkkkkkkkkkkkkkk(String str) {
            WebViewDetectHandler.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onDetectUrlComplete", WebViewDetectHandler.this.FX.Kkkkkkkkkkkkkkkkkkkkkk(str), str);
            WebViewDetectHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewDetectHandler.this, this.Gi, str);
        }
    }

    /* loaded from: classes.dex */
    class MyBrowserCoreListener extends WebviewEventAdapter {
        private WeakReferenceHelper<WebView> Gj;

        public MyBrowserCoreListener(WebView webView) {
            this.Gj = new WeakReferenceHelper<>(webView);
        }

        @Override // me.tvspark.detector.view.WebviewEventAdapter, me.tvspark.detector.view.IWebviewEventListener
        public final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView, String str) {
            WebViewDetectHandler.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onLoadResource", str);
            return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webView, str);
        }

        @Override // me.tvspark.detector.view.WebviewEventAdapter, me.tvspark.detector.view.IWebviewEventListener
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onPageStarted()| url= ".concat(String.valueOf(str)));
        }

        @Override // me.tvspark.detector.view.WebviewEventAdapter, me.tvspark.detector.view.IWebviewEventListener
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onPageFinished()| url= ".concat(String.valueOf(str)));
            if ("about:blank".equalsIgnoreCase(str) || this.Gj.getData() == null) {
                return;
            }
            String url = this.Gj.getData().getUrl();
            try {
                URL url2 = new URL(url);
                url = url2.getProtocol() + "://" + url2.getHost();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.Gj.getData().loadUrl(JSResourceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwww(WebViewDetectHandler.this.mContext, url));
        }
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewDetectHandler webViewDetectHandler, final BrowserWebView browserWebView, String str) {
        Iterator<DetectingItem> it = webViewDetectHandler.FX.FU.iterator();
        while (it.hasNext()) {
            it.next().Kkkkkkkkkkkkkkkkkkkkkkk(str);
        }
        webViewDetectHandler.Gb.remove(str);
        browserWebView.Kkkkkkkkkkkkkkkkkk("about:blank");
        final ObjectPool<BrowserWebView> objectPool = webViewDetectHandler.FW;
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("recycle()| object= ".concat(String.valueOf(browserWebView)));
        if (browserWebView != null) {
            if (objectPool.FH == null) {
                synchronized (ObjectPool.class) {
                    if (objectPool.FH == null) {
                        objectPool.FG = new HandlerThread("RecyclerThread");
                        objectPool.FG.start();
                        objectPool.FH = new Handler(objectPool.FG.getLooper());
                    }
                }
            }
            objectPool.FH.post(new Runnable() { // from class: me.tvspark.detector.base.ObjectPool.2
                @Override // java.lang.Runnable
                public void run() {
                    ReentrantLock reentrantLock = objectPool.FE;
                    reentrantLock.lock();
                    try {
                        objectPool.Fz.add(browserWebView);
                        objectPool.FF.signal();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            });
        }
        ArrayList<String> dd = webViewDetectHandler.FX.dd();
        if (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dd)) {
            return;
        }
        Iterator<String> it2 = dd.iterator();
        while (it2.hasNext()) {
            webViewDetectHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("onDetectProgressComplete", it2.next());
        }
    }
}
