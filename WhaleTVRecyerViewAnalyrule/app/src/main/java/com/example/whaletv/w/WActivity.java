package com.example.whaletv.w;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import com.example.whaletv.R;
import com.example.whaletv.w.analyze19102.AnalyzeRule;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.util.List;

public class WActivity extends AppCompatActivity {

    TextView tv1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wactivity);
        tv1 = findViewById(R.id.tv1);
    }

    public void onClick(View v){
        switch (v.getId()){
            case R.id.button2:
                getHTML();
                break;
        }
    }




    public void getHTML(){
        OkGo.<String>get("http://www.kuguatv.com")
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();
                        Log.e("HYTML：", str1);
                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        List<Object> elements2 = analyzeRule.setContent(str1).getElements("class.cbox_list.6@class.vodlist vodlist_wi list_v6 clearfix.0@tag.li");
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tv1.setText(String.valueOf(elements2.size()));
                            }
                        });
                        Log.e("elements2.size()：", String.valueOf(elements2.size()));
                        for(int i=0;i<elements2.size();i++){
                            String	title	= analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@title").replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= "https://www.pianmas.com" + analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@href");
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@data-original");
                            System.out.println("标题"+i+":"+title+"\n\r");
                            System.out.println("标题链接"+i+":"+link+"\n\r");
                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
                        }






                        List<Object> elements = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.3@tag.li");
                        Log.e("elements.size()：", String.valueOf(elements.size()));
                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i =0;i<elements.size();i++){
                            String title=analyzeRule.setContent(elements.get(i)).getString("tag.a.0@title");
                            String link="https://www.pianmas.com" + analyzeRule.setContent(elements.get(i)).getString("tag.a.0@href");
                            String coverUrl=analyzeRule.setContent(elements.get(i)).getString("tag.a.0@data-original");
                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                        }




                    }
                });
    }
}