package com.example.whaletv;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.example.banner.Banner;
import com.example.banner.adapter.BannerImgAdapter;
import com.example.banner.bean.BannerBean;

import com.example.whaletv.w.analyze19102.AnalyzeRule;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;


import java.util.ArrayList;
import java.util.List;

public class BanModuleActivity extends AppCompatActivity {
    Banner banner;
    private List<BannerBean> listBan = new ArrayList();
    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {
            banner.setAdapter(new BannerImgAdapter(BanModuleActivity.this,listBan));
            return false;
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ban_module);
        banner = findViewById(R.id.myban);
        OkGo.<String>get("https://www.pianmas.com")
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();
//                        Log.e("HYTML：", str1);
                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        List<Object> elementsban = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.0@class.stui-vodlist__box");

                        Log.e("elements2.size()：", String.valueOf(elementsban.size()));
                        for (int i = 0; i < elementsban.size(); i++) {
                            String title = analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@title").replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link = "https://www.pianmas.com" + analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@href");
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@data-original");
                            if (!ruleIndexOtherCover.contains("http")) {
                                ruleIndexOtherCover = "https://www.pianmas.com" + ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            listBan.add(new BannerBean( ruleIndexOtherCover,  title,link));

                        }


                        handler.sendEmptyMessage(0);


                    }
                });

    }
}