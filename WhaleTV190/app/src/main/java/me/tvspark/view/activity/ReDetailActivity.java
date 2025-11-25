package me.tvspark.view.activity;

import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.util.AdError;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.SslErrorHandler;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;
import java.io.IOException;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.R;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class ReDetailActivity extends BaseActivity implements NativeExpressAD.NativeExpressADListener {
    private AdViewBanner MX;
    private String Qg;
    private String Qh;
    private NativeExpressAD Qi;
    private List<String> Qj;
    private List<String> Qk;
    @BindView(R.id.flyt_ad)
    FrameLayout flytAd;
    @BindView(R.id.flyt_ad2)
    FrameLayout flytBanner;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.llyt_content)
    LinearLayout llytContent;
    private NativeExpressADView nativeExpressADView;
    @BindView(R.id.scrollView)
    ScrollView scrollView;
    @BindView(R.id.tencent_web)
    WebView tencentWeb;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_resource_detail;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADClicked(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADCloseOverlay(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADExposure(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADOpenOverlay(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onRenderFail(NativeExpressADView nativeExpressADView) {
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.llytContent.setVisibility(View.GONE);
        this.tencentWeb.getSettings().setDisplayZoomControls(false);
        this.tencentWeb.getSettings().setJavaScriptEnabled(true);
        IX5WebViewExtension x5WebViewExtension = this.tencentWeb.getX5WebViewExtension();
        if (x5WebViewExtension != null) {
            x5WebViewExtension.setScrollBarFadingEnabled(false);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("standardFullScreen", false);
            bundle2.putBoolean("supportLiteWnd", true);
            bundle2.putInt("DefaultVideoScreen", 2);
            x5WebViewExtension.invokeMiscMethod("setVideoParams", bundle2);
        }
        this.Qj = (List) JSON.parseObject(WebSourceManager.dj().getJsonCopyUrl(), new TypeReference<List<String>>() { // from class: me.tvspark.view.activity.ReDetailActivity.1
        }, new Feature[0]);
        this.Qk = (List) JSON.parseObject(WebSourceManager.dj().getJsonJumpUrl(), new TypeReference<List<String>>() { // from class: me.tvspark.view.activity.ReDetailActivity.2
        }, new Feature[0]);
        this.tencentWeb.setWebViewClient(new WebViewClient() { // from class: me.tvspark.view.activity.ReDetailActivity.3
            @Override // com.tencent.smtt.sdk.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                ReDetailActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReDetailActivity.this, webResourceRequest.getUrl().toString());
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                ReDetailActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReDetailActivity.this, str);
                return true;
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                ReDetailActivity.this.Wwwwwwwwwwwwwwwwwwwwwwww(false);
            }

            @Override // com.tencent.smtt.sdk.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }
        });
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.Qi = new NativeExpressAD(this.Fe, new ADSize(-1, -2), "1106432147", "3060253532208675", this);
        this.Qi.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(0).setAutoPlayMuted(true).build());
        this.Qi.loadAD(1);
        if (this.MX == null) {
            this.MX = new AdViewBanner(this.Fe);
            AdViewBanner adViewBanner = this.MX;
            adViewBanner.Li = "1106432147";
            adViewBanner.Lj = "5080354592507638";
            adViewBanner.ek();
        }
        this.flytBanner.removeAllViews();
        this.flytBanner.addView(this.MX);
        this.Qh = getIntent().getStringExtra("key_string");
        String str = this.Qh;
        if (cK()) {
            return;
        }
        Wwwwwwwwwwwwwwwwwwwwwwww(true);
        BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dj().getWebSourceBaseUrl(), WebSourceManager.dj().getHttpUserAgent()).get(str).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.view.activity.ReDetailActivity.4
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                String string;
                try {
                    WebSourceDownloadData dj = WebSourceManager.dj();
                    if (dj != null && dj.getCharset().toLowerCase().equals("gb2312")) {
                        string = new String(response.body().bytes(), "gb2312");
                    } else {
                        string = response.body().string();
                    }
                    ReDetailActivity.this.Illlllll(string);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                th.printStackTrace();
                ReDetailActivity.this.Wwwwwwwwwwwwwwwwwwwwwwww(false);
                Toast.makeText(ReDetailActivity.this.Fe, "请求失败", 0).show();
            }
        });
    }

    public final void Illlllll(String str) {
        if (TextUtils.isEmpty(str) || str.equals("<html><head></head><body></body></html>")) {
            return;
        }
        AnalyzeElement analyzeElement = new AnalyzeElement(Jsoup.IIlllllllll(str));
        String Kkkkkkkkkkkkkk = analyzeElement.Kkkkkkkkkkkkkk(WebSourceManager.dj().getRuleDetailHtml());
        if (!TextUtils.isEmpty(Kkkkkkkkkkkkkk)) {
            try {
                this.Qg = analyzeElement.Kkkkkkkkkkkkkk(WebSourceManager.dj().getRuleDetailTitle());
                this.tvTitle.setText(this.Qg);
            } catch (Exception e) {
                e.printStackTrace();
                this.tvTitle.setText("资源详情");
            }
            Wwwwwwwwwwwwwwwwwwwwwwww(false);
            this.llytContent.setVisibility(View.VISIBLE);
            WebView webView = this.tencentWeb;
            String webSourceBaseUrl = WebSourceManager.dj().getWebSourceBaseUrl();
            webView.loadDataWithBaseURL(webSourceBaseUrl, "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">\n<html xmlns=\"http://www.w3.org/1999/xhtml\">\n  <head>\n    <meta http-equiv=\"Content-Type\" content=\"text/html; charset=utf-8\">  \n    <meta name=\"viewport\" content=\"width=device-width, minimum-scale=1.0, maximum-scale=1.0, user-scalable=no\" />  \n    <meta name=\"renderer\" content=\"webkit\"> \n    <style type=\"text/css\">  \n    html,body {  \n     width:100% !important;  \n     height:auto;  \n     font-size:100%;  \n     color:#3b3b3b;  \n     line-height:26px;  \n     overflow-x: hidden;  \n     margin:0;  \n    }  \n    img {  \n     width:100% !important; \n     height:auto;  \n    }  \n    a {  \n     color:#2196F3; \n     font-weight:Normal;  \n     text-decoration:none;  \n    }  \n    </style>  \n  </head>\n  <body>\n" + Kkkkkkkkkkkkkk + "\n  </body>\n</html>", "text/html", "utf-8", null);
            return;
        }
        Wwwwwwwwwwwwwwwwwwwwwwww(false);
        Toast.makeText(this.Fe, "请求失败", 1).show();
    }

    @OnClick({R.id.iv_back})
    public void onViewClicked(View view) {
        if (view.getId() != R.id.iv_back) {
            return;
        }
        finish();
    }

    @Override // com.qq.e.ads.AbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        String.format("onNoAD, error code: %d, error msg: %s", Integer.valueOf(adError.getErrorCode()), adError.getErrorMsg());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADLoaded(List<NativeExpressADView> list) {
        new StringBuilder("onADLoaded: ").append(list.size());
        if (this.nativeExpressADView != null) {
            this.nativeExpressADView.destroy();
        }
        if (this.flytAd.getVisibility() != 0) {
            this.flytAd.setVisibility(View.VISIBLE);
        }
        if (this.flytAd.getChildCount() > 0) {
            this.flytAd.removeAllViews();
        }
        this.nativeExpressADView = list.get(0);
        this.flytAd.addView(this.nativeExpressADView);
        this.nativeExpressADView.render();
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADClosed(NativeExpressADView nativeExpressADView) {
        if (this.flytAd == null || this.flytAd.getChildCount() <= 0) {
            return;
        }
        this.flytAd.removeAllViews();
        this.flytAd.setVisibility(View.GONE);
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.nativeExpressADView != null) {
            this.nativeExpressADView.destroy();
        }
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReDetailActivity reDetailActivity, String str) {
        boolean z = true;
        if (reDetailActivity.Qj != null && !reDetailActivity.Qj.isEmpty()) {
            boolean z2 = false;
            for (String str2 : reDetailActivity.Qj) {
                if (str.contains(str2)) {
                    ((ClipboardManager) reDetailActivity.Fe.getSystemService("clipboard")).setText(str);
                    Toast.makeText(reDetailActivity.Fe, "已复制：".concat(String.valueOf(str)), 0).show();
                    z2 = true;
                }
            }
            z = z2;
        } else if (str.contains("thunder://") || str.contains("magnet:?") || str.contains("pan.baidu.com") || str.contains("ed2k://")) {
            ((ClipboardManager) reDetailActivity.Fe.getSystemService("clipboard")).setText(str);
            Toast.makeText(reDetailActivity.Fe, "已复制：".concat(String.valueOf(str)), 0).show();
        } else {
            z = false;
        }
        if (z || reDetailActivity.Qk == null || reDetailActivity.Qk.isEmpty()) {
            return;
        }
        for (String str3 : reDetailActivity.Qk) {
            if (str.contains(str3)) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwww(reDetailActivity.Fe, str);
                return;
            }
        }
    }
}
