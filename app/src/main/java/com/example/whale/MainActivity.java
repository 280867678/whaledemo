package com.example.whale;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.alan.banner.Banner;
import com.alan.banner.bean.BannerBean;
import com.alan.banner.listener.OnBannerClickListener;
import com.example.whale.adapter.HomeAdapter;
import com.example.whale.data.bean.Home;
import com.example.whale.data.event.ChangeBaseUrlEvent;
import com.example.whale.data.sql.WebSourceIndexData;
import com.example.whale.manager.WebSourceManager;

import com.example.whale.util.GridSpanDecoration;
import com.example.whale.util.SPUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.litepal.LitePal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import me.tvspark.model.analyzeRule.AnalyzeRule;

public class MainActivity extends AppCompatActivity {
    RecyclerView mRvHome;
    Banner banner;
    private List<Home> listHome = new ArrayList();
    private List<BannerBean> banList = new ArrayList();
    HomeAdapter adapter;
    TextView textView;
    WebSourceIndexData webSourceIndexData;

    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {
            adapter.notifyDataSetChanged();
            initBanner();
            return false;
        }
    });

    private void initBanner() {
        banner.setBannerData(banList);
        banner.setOnBannerListener(new OnBannerClickListener() {
            @Override
            public void OnBannerClick(BannerBean bannerBean, int i) {
                Toast.makeText(APP.mContext,bannerBean.getLink(),Toast.LENGTH_LONG).show();
            }
        });
    }
    int checkedItem = 0; //默认选中的item
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mRvHome = findViewById(R.id.rv_home);
        banner = findViewById(R.id.banner);
        textView = findViewById(R.id.textView);
        Log.e("BBGGGGGGGGGGGGGGG:", APP.WEB_SOURCE_URL);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("你选择网站是：");
                List<WebSourceIndexData> listw = LitePal.findAll(WebSourceIndexData.class);
                String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都"};
                Log.e("BBGGGGGGGGGGGGGGG;cities;size:", String.valueOf(cities.length));
                Log.e("BBGGGGGGGGGGGGGGG;cities;2size:", String.valueOf(listw.size()));
                if(listw.size()>0){
                    cities = new String[listw.size()];
                    for (int i=0;i<listw.size();i++){
                        if(listw.get(i).getWebSourceBaseUrl().equals(APP.WEB_SOURCE_URL)){
                            checkedItem=i;
                        }
//                        cities = null;
                        Log.e("网站名字："+i,listw.get(i).getWebSourceSiteName());
                        cities[i] = listw.get(i).getWebSourceSiteName();
                    }
                }
                builder.setSingleChoiceItems(cities, checkedItem, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        checkedItem = which;
                    }
                });
                //设置正面按钮
                String[] finalCities = cities;
                builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();

                        SPUtils.editor.putString("cur_url_index", listw.get(checkedItem).getWebSourceBaseUrl()).apply();
                        startActivity(new Intent(MainActivity.this,MainActivity.class));
                    }
                });
                //设置反面按钮
                builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(MainActivity.this, 3) { // from class: com.xing.mita.movie.fragment.five.FiveRecommendFragment.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvHome.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        this.mRvHome.setLayoutManager(gridLayoutManager);
        adapter = new HomeAdapter(this.listHome, gridLayoutManager,getApplicationContext());
        this.mRvHome.setAdapter(this.adapter);
        this.mRvHome.setHasFixedSize(true);
        this.mRvHome.setNestedScrollingEnabled(false);
        webSourceIndexData = WebSourceManager.getWebSourceIndexData();
        if(webSourceIndexData == null){
             WebSourceManager.getHTTPWebSourceIndexData(MainActivity.this);
        }else {
            textView.setText(webSourceIndexData.getWebSourceSiteName());
            getHTML();
        }



    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        webSourceIndexData = WebSourceManager.getWebSourceIndexData();
        textView.setText(changeBaseUrlEvent.getWebSourceSiteName());
        getHTML();
    }

    public void getHTML() {
        List asList = Arrays.asList("本周热门", "最新电视剧", "最新电影", "最新综艺", "最新动漫");
        OkGo.<String>get(APP.WEB_SOURCE_URL)
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();
//                        Log.e("HYTML：", str1);
                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        Home homeMarquee = new Home();
                        homeMarquee.setType(6);
                        listHome.add(homeMarquee);


                        List<Object> elements = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndexBannerList());
                        for (Object e:elements) {
                            String	title	= analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexBannerTitle()).replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexBannerLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexBannerCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            banList.add(new BannerBean(ruleIndexOtherCover, title,link));
                        }





                        Home home = new Home();
                        home.setTitle((String) asList.get(0));
                        home.setMoreIcon(R.drawable.ic_home_mark_2);
                        home.setType(0);
                        home.setContentLink(APP.WEB_SOURCE_URL);
                        listHome.add(home);


                        List<Object> elements1 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex1List());
                        for (Object e:elements1) {
                            String	title	= analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }



                        Home home1 = new Home();
                        home1.setTitle((String) asList.get(2));
//                        home.setMoreIcon(R.drawable.ic_home_mark_4);
                        home.setType(0);
                        listHome.add(home1);
                        List<Object> elements2 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex2List());
                        for (Object e:elements2) {
                            String	title	= analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }
                        Home home2 = new Home();
                        home2.setTitle((String) asList.get(3));
                        home.setType(0);
                        home.setMoreIcon(R.drawable.ic_home_mark_7);
                        listHome.add(home2);
                        List<Object> elements3 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex3List());
                        for (Object e:elements3) {
                            String	title	= analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }
                        Home home3 = new Home();
                        home3.setTitle((String) asList.get(4));
//                        home.setMoreIcon(R.drawable.ic_home_mark_8);
                        home.setType(0);
                        listHome.add(home3);
                        List<Object> elements4 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex4List());
                        for (Object e:elements4) {
                            String	title	= analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = analyzeRule.setContent(e).getString(webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }

                        handler.sendEmptyMessage(0);


                    }
                });

    }
}