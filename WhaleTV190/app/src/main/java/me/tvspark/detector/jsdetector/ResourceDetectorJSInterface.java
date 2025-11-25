package me.tvspark.detector.jsdetector;

import android.webkit.JavascriptInterface;
import me.tvspark.detector.base.TaskRunner;
import me.tvspark.detector.base.WeakReferenceHelper;
import me.tvspark.detector.base.utils.Logging;
import me.tvspark.detector.base.utils.Utils;
import me.tvspark.detector.view.BrowserWebView;

/* loaded from: classes.dex */
public class ResourceDetectorJSInterface {
    private WeakReferenceHelper<BrowserWebView> Gj;
    private IActionListener Gl;

    /* loaded from: classes.dex */
    public interface IActionListener {
        void Kkkkkkkkkkkkkkkkkkk(String str);

        void Kkkkkkkkkkkkkkkkkkkk(String str);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3);
    }

    public ResourceDetectorJSInterface(BrowserWebView browserWebView, IActionListener iActionListener) {
        this.Gl = null;
        this.Gj = new WeakReferenceHelper<>(browserWebView);
        this.Gl = iActionListener;
    }

    @JavascriptInterface
    public void onDetected(final String str, final String str2, String str3, final String str4, final String str5) {
        final String Kkkkkkkkkkkkkkkkkkkkkkkk = Utils.Kkkkkkkkkkkkkkkkkkkkkkkk(str3);
        if (this.Gj.getData() == null) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onDetectCompleted()| webview is null");
            return;
        }
        final String originUrl = this.Gj.getData().getOriginUrl();
        TaskRunner.dc().post(new Runnable() { // from class: me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.1
            @Override // java.lang.Runnable
            public void run() {
                if (ResourceDetectorJSInterface.this.Gl != null) {
                    ResourceDetectorJSInterface.this.Gl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, originUrl, Kkkkkkkkkkkkkkkkkkkkkkkk);
                }
            }
        });
    }

    @JavascriptInterface
    public void openUrlForDetect(String str) {
        final String Kkkkkkkkkkkkkkkkkkkkkkkk = Utils.Kkkkkkkkkkkkkkkkkkkkkkkk(str);
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("openUrlFromDetect()| url= ".concat(String.valueOf(Kkkkkkkkkkkkkkkkkkkkkkkk)));
        if ("about:blank".equalsIgnoreCase(Kkkkkkkkkkkkkkkkkkkkkkkk)) {
            return;
        }
        TaskRunner.dc().post(new Runnable() { // from class: me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.2
            @Override // java.lang.Runnable
            public void run() {
                if (ResourceDetectorJSInterface.this.Gl != null) {
                    ResourceDetectorJSInterface.this.Gl.Kkkkkkkkkkkkkkkkkkkk(Kkkkkkkkkkkkkkkkkkkkkkkk);
                }
            }
        });
    }

    @JavascriptInterface
    public void onDetectCompleted() {
        if (this.Gj.getData() == null) {
            Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onDetectCompleted()| webview is null");
            return;
        }
        final String originUrl = this.Gj.getData().getOriginUrl();
        Logging.Kkkkkkkkkkkkkkkkkkkkkkkkkk("onDetectCompleted()| url= ".concat(String.valueOf(originUrl)));
        if ("about:blank".equalsIgnoreCase(originUrl)) {
            return;
        }
        TaskRunner.dc().post(new Runnable() { // from class: me.tvspark.detector.jsdetector.ResourceDetectorJSInterface.3
            @Override // java.lang.Runnable
            public void run() {
                if (ResourceDetectorJSInterface.this.Gl != null) {
                    ResourceDetectorJSInterface.this.Gl.Kkkkkkkkkkkkkkkkkkk(originUrl);
                }
            }
        });
    }
}
