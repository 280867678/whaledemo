package me.tvspark.activity;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.RadioButton;

import com.example.jzvideo.MyJzvd;
import com.example.jzvideo.utils.ScreenRotateUtils;
import com.google.android.exoplayer2.util.Log;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.WebViewClient;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.jzvd.Jzvd;
import me.tvspark.R;
import me.tvspark.utils.WebViewUtils;

public class KSYPlayerActivity extends AppCompatActivity {
    @BindView(R.id.video)
    public MyJzvd mPlayer;
    WebView webView;
    String title="title";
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
                        ////Demo提供了四个播放内核。JZMediaAliyun,JZMediaIjk.class,JZMediaSystem.class,JZMediaExo.class，通过如下两种方式使用。
                        mPlayer.setUp(url, title);
                        mPlayer.startVideo();
//    or
//    jzvdStd.setMediaInterface(**.class);
                    }
                });
//                finalUrl = url;
//                Log.e("URL::::::::", url);
//                Message msg = Message.obtain();
//                msg.what = 2;
//                msg.obj = finalUrl;
//                handler.sendMessage(msg);
//                if (!TextUtils.equals(finalUrl, url)) {
//
//                    log("播放urlhtml：" + id + ":" + finalUrl + "****" + url);
//                    id++;
//                    finalUrl = url;
//
//                }
            }
//            getActivity().runOnUiThread(new Runnable() {
//                @Override
//                public void run() {
//                    textView3.append(url+"\n\r\n\r");
//                }
//            });
//            log("url：gethtml" + url);
            return super.shouldInterceptRequest(view, w);
        }
    };
    String link;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ksyplayer);
        this.link = getIntent().getStringExtra("key_string");
        Log.e("link",link);
        this.title = getIntent().getStringExtra("title");
        ButterKnife.bind(this);
        webView = new WebView(getApplicationContext());
        WebViewUtils.initWebSettings(webView, webViewClient);
        webView.loadUrl(link);
        ScreenRotateUtils.getInstance(this.getApplicationContext()).setOrientationChangeListener(new ScreenRotateUtils.OrientationChangeListener() {
            @Override
            public void orientationChange(int orientation) {
                if (Jzvd.CURRENT_JZVD != null
                        && (mPlayer.state == Jzvd.STATE_PLAYING || mPlayer.state == Jzvd.STATE_PAUSE)
                        && mPlayer.screen != Jzvd.SCREEN_TINY) {
                    if (orientation >= 45 && orientation <= 315 && mPlayer.screen == Jzvd.SCREEN_NORMAL) {
                        changeScreenFullLandscape(ScreenRotateUtils.orientationDirection);
                    } else if (((orientation >= 0 && orientation < 45) || orientation > 315) && mPlayer.screen == Jzvd.SCREEN_FULLSCREEN) {
                        changeScrenNormal();
                    }
                }
            }
        });
    }


    /**
     * 竖屏并退出全屏
     */
    private void changeScrenNormal() {
        if (mPlayer != null && mPlayer.screen == Jzvd.SCREEN_FULLSCREEN) {
            mPlayer.autoQuitFullscreen();
        }
    }

    /**
     * 横屏
     */
    private void changeScreenFullLandscape(float x) {
        //从竖屏状态进入横屏
        if (mPlayer != null && mPlayer.screen != Jzvd.SCREEN_FULLSCREEN) {
            if ((System.currentTimeMillis() - Jzvd.lastAutoFullscreenTime) > 2000) {
                mPlayer.autoFullscreen(x);
                Jzvd.lastAutoFullscreenTime = System.currentTimeMillis();
            }
        }
    }
}