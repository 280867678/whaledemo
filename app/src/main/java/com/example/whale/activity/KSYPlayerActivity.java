package com.example.whale.activity;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.VideoView;

import com.example.whale.R;

import cn.jzvd.JzvdStd;

public class KSYPlayerActivity extends AppCompatActivity {

    private String title;
    private String link;
    TextView tv;
    WebView webView;
    JzvdStd videoView;
    WebViewClient webViewClient = new WebViewClient() {

        @Nullable
        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest w) {
            String url = w.getUrl().toString();
            if (url.contains(".mp4") || url.contains(".m3u8") || url.contains(".avi") ||
                    url.contains(".mov") || url.contains(".mkv") || url.contains(".flv") ||
                    url.contains(".f4v") || url.contains(".rmvb")) {
//                Log.e("嗅探结果：",url);
                KSYPlayerActivity.this.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        tv.setText(url);
                        ////Demo提供了四个播放内核。JZMediaAliyun,JZMediaIjk.class,JZMediaSystem.class,JZMediaExo.class，通过如下两种方式使用。
                        videoView.setUp(url, title);
                        videoView.startVideo();

                    }
                });

            }

            return super.shouldInterceptRequest(view, w);
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ksyplayer);
        this.link = getIntent().getStringExtra("key_string");
        Log.e("link",link);
        this.title = getIntent().getStringExtra("title");
        tv = findViewById(R.id.link);
        setTitle(title);
        tv.setText(link);
        videoView = findViewById(R.id.player);
        webView = new WebView(getApplicationContext());
//        webView..initWebSettings(webView, webViewClient);







        //电脑UA,模拟谷歌浏览器
        String userAgent = "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/43.0.2357.134 Safari/537.36";
        WebSettings webSettings = webView.getSettings();
        //设置userAgent为电脑端的ua
        webSettings.setUserAgentString(userAgent);
        //设置默认为utf-8
        webSettings.setDefaultTextEncodingName("UTF-8");
        //设置WebView中加载页面字体变焦百分比，默认100
        webSettings.setTextZoom(100);
        //属性可以让webview只显示一列，也就是自适应页面大小,不能左右滑动
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        } else {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        }

        //设置此属性，可任意比例缩放
        webSettings.setUseWideViewPort(false);
        webSettings.setLoadWithOverviewMode(true);

        //页面支持缩放
        webSettings.setBuiltInZoomControls(false);
        webSettings.setSupportZoom(false);
        webSettings.setDisplayZoomControls(false);
        //设置支持js
        webSettings.setJavaScriptEnabled(true);
        webSettings.setSavePassword(false);
        //设置 缓存模式
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);
        // 开启 DOM storage API 功能
        webSettings.setDomStorageEnabled(true);
        //listView,webView中滚动拖动到顶部或者底部时的阴影
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        webView.setVerticalScrollBarEnabled(false);
        webView.setVerticalScrollbarOverlay(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setHorizontalScrollbarOverlay(false);

        webView.setWebViewClient(webViewClient);

        webView.loadUrl(link);
    }
}