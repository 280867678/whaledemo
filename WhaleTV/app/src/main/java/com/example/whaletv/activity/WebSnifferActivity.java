package com.example.whaletv.activity;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;


import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.whaletv.R;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.DefaultWebClient;
import com.just.agentweb.WebChromeClient;
import com.just.agentweb.WebViewClient;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;

import org.litepal.LitePal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import butterknife.BindView;
import butterknife.ButterKnife;

public class WebSnifferActivity extends AppCompatActivity {
    @BindView(R.id.flyt_content)
    public FrameLayout flytContent;
    public String Wwwwwwwwwwwwwwwwwwww = "N/A";
    public String Wwwwwwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwww = "";
    public int Wwwwwwwwwwwwwwwwww = 0;
    public WebViewClient Wwwwwwwwwww = new WebViewClient(){
        public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = "";
        public final InputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new ByteArrayInputStream(new byte[0]);


//        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
//        public void onPageFinished(WebView webView, String str) {
//            WebSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSnifferActivity.this, webView.getTitle(), str);
//
////            WebSnifferActivity webSnifferActivity = WebSnifferActivity.this;
////            UnifiedInterstitialAD unifiedInterstitialAD = webSnifferActivity.Wwwwwwwwwwwwwww;
////            if (unifiedInterstitialAD != null) {
////                unifiedInterstitialAD.close();
////                webSnifferActivity.Wwwwwwwwwwwwwww.destroy();
////                webSnifferActivity.Wwwwwwwwwwwwwww = null;
////            }
////            UnifiedInterstitialAD unifiedInterstitialAD2 = new UnifiedInterstitialAD(webSnifferActivity, "1092740425288994", webSnifferActivity);
////            webSnifferActivity.Wwwwwwwwwwwwwww = unifiedInterstitialAD2;
////            webSnifferActivity.Wwwwwwwwwwwwwww = unifiedInterstitialAD2;
//            WebSnifferActivity webSnifferActivity2 = WebSnifferActivity.this;
//            if (webSnifferActivity2 != null) {
//                webSnifferActivity2.Wwwwwwwwwwwwwww.setVideoOption(Wwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, 1, true));
//                WebSnifferActivity.this.Wwwwwwwwwwwwwww.loadAD();
//                WebSnifferActivity.this.Wwwwwwwwwwwwww = true;
//                return;
//            }
//            throw null;
//        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String title = webView.getTitle();
            if (!TextUtils.isEmpty(title)) {
                WebSnifferActivity.this.Wwwwwwwwwwwwwwwwwwww = title;
            }
            WebSnifferActivity webSnifferActivity = WebSnifferActivity.this;
            webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwww = "";
            webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwww = str;
//            webSnifferActivity.tvWebUrl.setText(str);
//            WebSnifferActivity.this.Wwwwwwwwwwwww();
//            WebSnifferActivity webSnifferActivity2 = WebSnifferActivity.this;
//            if (webSnifferActivity2.Wwwwwwwwwwwwwwwww) {
//                webSnifferActivity2.Wwwwwwwwwwwwwwww = false;
//                webSnifferActivity2.ivWebCollect.setImageResource(R.drawable.ic_web_collect_no);
//            }
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.proceed();
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return !renderProcessGoneDetail.didCrash();
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
//            if (CApplication.Wwwwwwwwwwwwwwww != null) {
                if (webResourceRequest.isForMainFrame()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = webResourceRequest.getUrl().toString();
                }
//                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webResourceRequest.getUrl(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww)) {
//                    StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new StringBuilder();
//                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append("※ blocked:");
//                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(webResourceRequest.getUrl());
//                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toString();
//                    WebSnifferActivity.this.Wwwwwwwwwwwwwwwwww++;
//                    return new WebResourceResponse("text/plain", "UTF-8", this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//                }
                StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = new StringBuilder();
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append("  unblocked:");
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(webResourceRequest.getUrl());
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.toString();
//            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
//            if (WebSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSnifferActivity.this, webResourceRequest.getUrl().toString()) || gp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webResourceRequest.getUrl().toString())) {
//                return true;
//            }
//            WebSnifferActivity.this.Wwwwwwwwwwwwwww();
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return true;
        }

        @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
//            if (WebSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSnifferActivity.this, str) || gp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str)) {
//                return true;
//            }
//            WebSnifferActivity.this.Wwwwwwwwwwwwwww();
            webView.loadUrl(str);
            return true;
        }
    };
    public WebChromeClient Wwwwwwwwwwww = new WebChromeClient(){

        @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            if (i == 100) {
//                WebSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSnifferActivity.this, webView.getTitle(), webView.getUrl());
            }
        }

        @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            WebSnifferActivity.this.Wwwwwwwwwwwwwwwwwwww = str;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_sniffer);
        ButterKnife.bind(this);


        String stringExtra = getIntent().getStringExtra("key_string");
        boolean boolExtra =getIntent().getBooleanExtra("key_boolean", false);
        AgentWeb go = AgentWeb.with(this)
                .setAgentWebParent(this.flytContent, new LinearLayout.LayoutParams(-1, -1))
                .useDefaultIndicator().setWebViewClient(this.Wwwwwwwwwww)
                .setWebChromeClient(this.Wwwwwwwwwwww)
                .setOpenOtherPageWays(DefaultWebClient.OpenOtherPageWays.ASK)
                .setSecurityType(AgentWeb.SecurityType.STRICT_CHECK)
                .interceptUnkownUrl().createAgentWeb().ready().go(stringExtra);
        WebSettings webSettings = go.getAgentWebSettings().getWebSettings();
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setDisplayZoomControls(false);
        String str = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_12_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/61.0.3163.91 Safari/537.36";
        webSettings.setUserAgentString(str);
        webSettings.setMixedContentMode(0);
    }





//    public static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSnifferActivity webSnifferActivity, String str, String str2) {
//        if (webSnifferActivity != null) {
//            if (!TextUtils.isEmpty(str)) {
//                webSnifferActivity.Wwwwwwwwwwwwwwwwwwww = str;
//            }
//            webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwww = str2;
//            webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwww = str2;
//            webSnifferActivity.tvWebUrl.setText(str2);
//            webSnifferActivity.Wwwwwwwwwwwww();
//            if (webSnifferActivity.Wwwwwwwwwwwwwwwwww != 0) {
//                webSnifferActivity.rlytADB.setVisibility(0);
//                TextView textView = webSnifferActivity.tvADB;
//                textView.setText(webSnifferActivity.Wwwwwwwwwwwwwwwwww + "");
//            } else {
//                webSnifferActivity.rlytADB.setVisibility(8);
//                webSnifferActivity.Wwwwwwwwwwwwwwwwww = 0;
//            }
//            if (webSnifferActivity.Wwwwwwwwwwwwwwwww) {
//                LitePal.where("siteUrl = ?", webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwww).countAsync(WebCollectData.class).listen(new lu0(webSnifferActivity));
//                if (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("no_history", false)) {
//                    return;
//                }
//                LitePal.where("siteUrl = ?", webSnifferActivity.Wwwwwwwwwwwwwwwwwwwwwwwww).countAsync(WebHistoryData.class).listen(new mu0(webSnifferActivity));
//                return;
//            }
//            return;
//        }
//        throw null;
//    }




//    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri, String str) {
//        boolean z;
//        try {
//            if ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) {
//                long currentTimeMillis = System.currentTimeMillis();
//                boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uri, str);
//                long currentTimeMillis2 = System.currentTimeMillis();
//                long currentTimeMillis3 = System.currentTimeMillis();
//                if (!Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == null || !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.matcher(uri.toString()).find())) {
//                    z = false;
//                    long currentTimeMillis4 = System.currentTimeMillis();
//                    String str2 = "RES: " + z + "," + Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 + "    MATCH TIME: " + (currentTimeMillis4 - currentTimeMillis3) + ", TIME2: " + (currentTimeMillis2 - currentTimeMillis) + ", url: " + uri;
//                    return z | Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
//                }
//                z = true;
//                long currentTimeMillis42 = System.currentTimeMillis();
//                String str22 = "RES: " + z + "," + Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 + "    MATCH TIME: " + (currentTimeMillis42 - currentTimeMillis3) + ", TIME2: " + (currentTimeMillis2 - currentTimeMillis) + ", url: " + uri;
//                return z | Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
//            }
//            return false;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }







}