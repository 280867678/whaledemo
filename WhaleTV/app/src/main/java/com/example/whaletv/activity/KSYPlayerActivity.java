package com.example.whaletv.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.whaletv.R;
import com.fanchen.sniffing.DefaultFilter;
import com.fanchen.sniffing.SniffingCallback;
import com.fanchen.sniffing.SniffingUICallback;
import com.fanchen.sniffing.SniffingVideo;
import com.fanchen.sniffing.web.SniffingUtil;


import java.util.List;

public class KSYPlayerActivity extends AppCompatActivity  {

    private ProgressDialog dialog;
    String stringLink;
    TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ksyplayer);
         stringLink = getIntent().getStringExtra("key_string_one");
//        MyJzvdStd m = findViewById(R.id.video);
         textView = findViewById(R.id.textView);
        setTitle(stringLink);
        textView.setText(stringLink);
        Log.e("URL:",stringLink);
        dialog = new ProgressDialog(this);
        dialog.setTitle("正在处理....");
    }
    public void onClick(View v){
//        EditText editText = findViewById(R.id.editText);
        if(v.getId() == R.id.button1){
            SniffingUtil.get().activity(this).referer("https://www.pianmas.com").callback(new SniffingUICallback() {
                @Override
                public void onSniffingStart(View webView, String url) {
                    dialog.show();
                }

                @Override
                public void onSniffingFinish(View webView, String url) {
                    dialog.dismiss();
                }

                @Override
                public void onSniffingSuccess(View webView, String url, List<SniffingVideo> videos) {

        textView.setText(videos.toString());
                }

                @Override
                public void onSniffingError(View webView, String url, int errorCode) {
                    Toast.makeText(KSYPlayerActivity.this,"解析失败...",Toast.LENGTH_SHORT).show();
                }
            }).url("https://www.pianmas.com/play/286048-6-34.html").start();
        }else  if(v.getId() == R.id.button2){
            com.fanchen.sniffing.x5.SniffingUtil.get().activity(this).referer("https://www.pianmas.com/play/286048-6-34.html")
                    .callback(new SniffingCallback() {
                        @Override
                        public void onSniffingSuccess(View webView, String url, List<SniffingVideo> videos) {
                            textView.setText(videos.toString());
                        }

                        @Override
                        public void onSniffingError(View webView, String url, int errorCode) {
                            Toast.makeText(KSYPlayerActivity.this,"解析失败...",Toast.LENGTH_SHORT).show();
                        }
                    }).connTimeOut(30 * 1000).readTimeOut(30 * 1000)
                    .filter(new DefaultFilter()).url("https://www.pianmas.com/play/286048-6-34.html").start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        SniffingUtil.get().releaseAll();
        com.fanchen.sniffing.x5.SniffingUtil.get().releaseAll();
    }

//    @Override
//    public void onSniffingStart(View webView, String url) {
//        dialog.show();
//    }
//
//    @Override
//    public void onSniffingFinish(View webView, String url) {
//        dialog.dismiss();
//    }
//
//    @Override
//    public void onSniffingSuccess(View webView, String url, List<SniffingVideo> videos) {
//        TextView textView = findViewById(R.id.textView);
//        textView.setText(videos.toString());
//    }
//
//    @Override
//    public void onSniffingError(View webView, String url, int errorCode) {
//        Toast.makeText(this,"解析失败...",Toast.LENGTH_SHORT).show();
//    }


}