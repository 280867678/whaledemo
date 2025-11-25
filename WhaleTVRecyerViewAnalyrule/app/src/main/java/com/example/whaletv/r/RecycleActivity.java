package com.example.whaletv.r;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.example.whaletv.R;
import com.example.whaletv.banner.ImageTitleAdapter;
import com.example.whaletv.w.analyze19102.AnalyzeRule;
import com.example.whaletv.whaleBanner.GridSpanDecoration;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.youth.banner.Banner;
import com.youth.banner.adapter.BannerImageAdapter;
import com.youth.banner.config.BannerConfig;
import com.youth.banner.config.IndicatorConfig;
import com.youth.banner.holder.BannerImageHolder;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.util.BannerUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecycleActivity extends AppCompatActivity {
    RecyclerView mRvHome;
    Banner banner;
    private List<Home> list = new ArrayList();
    private List<Ban> banList = new ArrayList();
    HomeAdapter adapter;
    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {
            adapter.notifyDataSetChanged();
            initBanner();
            return false;
        }
    });



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycle);
        mRvHome = findViewById(R.id.rv_home);
        banner = findViewById(R.id.banner);

        GridLayoutManager gridLayoutManager = new GridLayoutManager(RecycleActivity.this, 3) { // from class: com.xing.mita.movie.fragment.five.FiveRecommendFragment.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvHome.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        this.mRvHome.setLayoutManager(gridLayoutManager);
        adapter = new HomeAdapter(this.list, gridLayoutManager,getApplicationContext());
        this.mRvHome.setAdapter(this.adapter);
        this.mRvHome.setHasFixedSize(true);
        this.mRvHome.setNestedScrollingEnabled(false);
        
        getHTML();
    }
    private void initBanner() {
        //—————————————————————————如果你想偷懒，而又只是图片轮播————————————————————————
//        banner.setAdapter(new BannerImageAdapter<Ban>(banList) {
//            @Override
//            public void onBindView(BannerImageHolder holder, Ban data, int position, int size) {
//
//                //图片加载自己实现
//                Glide.with(holder.itemView)
//                        .load(data.getImgUrl())
//                        .apply(RequestOptions.bitmapTransform(new RoundedCorners(30)))
//                        .into(holder.imageView);
//            }
//        })
//                .addBannerLifecycleObserver(this)//添加生命周期观察者
//                .setIndicator(new CircleIndicator(this));

        //更多使用方法仔细阅读文档，或者查看demo
//        https://juejin.cn/post/7133073720314167332
        banner.setAdapter(new ImageTitleAdapter(banList)).addBannerLifecycleObserver(this)//添加生命周期观察者
                .setIntercept(false) //是否要拦截事件
                .setBannerRound(10f) //圆角
                .setIndicator(new CircleIndicator(this)) //线条指示器
                .setIndicatorHeight(5)
                .setIndicatorWidth(16,16) //选中下宽度是否一致
                .setIndicatorGravity(IndicatorConfig.Direction.RIGHT)
                .setIndicatorMargins(new IndicatorConfig.Margins(0, 0,
                        BannerConfig.INDICATOR_MARGIN, BannerUtils.dp2px(12)))
                .setOnBannerListener(new OnBannerListener() {
                    @Override
                    public void OnBannerClick(Object data, int position) {
                        Toast.makeText(RecycleActivity.this,"位置"+position+"",Toast.LENGTH_SHORT).show();
                    }
                }) ;

    }
    public void getHTML(){
        List asList = Arrays.asList("本周热门", "最新电视剧", "最新电影", "最新综艺", "最新动漫");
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
                        for(int i=0;i<elementsban.size();i++){
                            String	title	= analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@title").replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= "https://www.pianmas.com" + analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@href");
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(elementsban.get(i)).getString("tag.a.0@data-original");
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = "https://www.pianmas.com"+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            banList.add(new Ban(ruleIndexOtherCover, link,title));

                        }




                        Home home = new Home();
                        home.setTitle((String) asList.get(0));
                        home.setMoreIcon(R.drawable.ic_home_mark_2);
                        list.add(home);

                        List<Object> elements = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.2@tag.li");
                        Log.e("elements.size()：", String.valueOf(elements.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i =0;i<elements.size();i++){
                            String title=analyzeRule.setContent(elements.get(i)).getString("tag.a.0@title");
                            String link="https://www.pianmas.com" + analyzeRule.setContent(elements.get(i)).getString("tag.a.0@href");
                            String coverUrl=analyzeRule.setContent(elements.get(i)).getString("tag.a.0@data-original");
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                        Log.e("ruleIndexOtherNumber:", analyzeRule.setContent(elements.get(i)).getString("class.pic-text text-right.0@text"));
                        Log.e("ruleIndexOtherActor:", analyzeRule.setContent(elements.get(i)).getString("class.pic-text text-right.0@text"));
                           String ruleIndexOtherActor = analyzeRule.setContent(elements.get(i)).getString("class.pic-text text-right.0@text");
                            list.add(new Home(link, title, coverUrl, ruleIndexOtherActor));

                        }
                        Home home1 = new Home();
                        home1.setTitle((String) asList.get(2));
                        home.setMoreIcon(R.drawable.ic_home_mark_4);
                        list.add(home1);
                        List<Object> elements2 = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.1@tag.li");
                        Log.e("elements.size()：", String.valueOf(elements2.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i =0;i<elements2.size();i++){
                            String title=analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@title");
                            String link="https://www.pianmas.com" + analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@href");
                            String coverUrl=analyzeRule.setContent(elements2.get(i)).getString("tag.a.0@data-original");
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");

                            Log.e("ruleIndexOtherNumber:", analyzeRule.setContent(elements.get(i)).getString("class.pic-text text-right.0@text"));

                            String ruleIndexOtherNumber = analyzeRule.setContent(elements2.get(i)).getString("class.pic-text text-right.0@text");
                            list.add(new Home(link, title, coverUrl, ruleIndexOtherNumber));

                        }
                        Home home2 = new Home();
                        home2.setTitle((String) asList.get(3));
                        home.setMoreIcon(R.drawable.ic_home_mark_7);
                        list.add(home2);
                        List<Object> elements3 = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.4@tag.li");
                        Log.e("elements.size()：", String.valueOf(elements3.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i =0;i<elements3.size();i++){
                            String title=analyzeRule.setContent(elements3.get(i)).getString("tag.a.0@title");
                            String link="https://www.pianmas.com" + analyzeRule.setContent(elements3.get(i)).getString("tag.a.0@href");
                            String coverUrl=analyzeRule.setContent(elements3.get(i)).getString("tag.a.0@data-original");
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                            String ruleIndexOtherActor = analyzeRule.setContent(elements3.get(i)).getString("class.pic-text text-right.0@text");
                            list.add(new Home(link, title, coverUrl, ruleIndexOtherActor));

                        }
                        Home home3 = new Home();
                        home3.setTitle((String) asList.get(4));
                        home.setMoreIcon(R.drawable.ic_home_mark_8);
                        list.add(home3);
                        List<Object> elements4 = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.3@tag.li");
                        Log.e("elements.size()：", String.valueOf(elements4.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i =0;i<elements4.size();i++){
                            String title=analyzeRule.setContent(elements4.get(i)).getString("tag.a.0@title");
                            String link="https://www.pianmas.com" + analyzeRule.setContent(elements4.get(i)).getString("tag.a.0@href");
                            String coverUrl=analyzeRule.setContent(elements4.get(i)).getString("tag.a.0@data-original");
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                            String ruleIndexOtherActor = analyzeRule.setContent(elements4.get(i)).getString("class.pic-text text-right.0@text");
                            list.add(new Home(link, title, coverUrl, ruleIndexOtherActor));

                        }

                        handler.sendEmptyMessage(0);


                    }
                });
    }
}