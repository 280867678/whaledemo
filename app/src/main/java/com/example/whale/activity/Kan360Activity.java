package com.example.whale.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.example.whale.R;

public class Kan360Activity extends AppCompatActivity {
    private WebView webView;
    @SuppressLint("JavascriptInterface")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kan360);
        webView = (WebView)findViewById(R.id.webview);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new InJavaScriptLocalObj(), "local_obj");
        webView.setWebViewClient(new MyWebViewClient());
        webView.loadUrl("https://www.360kan.com");
    }





    final class MyWebViewClient extends WebViewClient {
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Log.d("WebView","onPageStarted");
            super.onPageStarted(view, url, favicon);
        }
        public void onPageFinished(WebView view, String url) {
            Log.d("WebView","onPageFinished ");
            view.loadUrl("javascript:window.local_obj.showSource('<head>'+" +
                    "document.getElementsByTagName('html')[0].innerHTML+'</head>');");
            super.onPageFinished(view, url);
        }
    }

    final class InJavaScriptLocalObj {
        public void showSource(String html) {
            Log.d("HTMLsssssssssss", html);
        }
@JavascriptInterface
public void getSource(final String html1) {
    webView.postDelayed(new Runnable() {
        @Override
        public void run() {
            Log.e("HTML", html1);
//            if (!isRefreshed) {
//                isRefreshed = true;
//                Document document = Jsoup.parse(html);
//                Element element = document.getElementById("reback");
//                if (element != null) {
//                    element.remove();
//                }
//                webView.loadDataWithBaseURL(null, StringUtil.changeStr(document.toString(), "width:980px;", "width:100%"), "text/html", "utf-8", null);
//            }
        }
    }, 10);
}

    }



}