package com.example.whale.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.example.whale.APP;
import com.example.whale.MainActivity;
import com.example.whale.R;
import com.example.whale.adapter.HomeAdapter;
import com.example.whale.data.bean.Home;
import com.example.whale.data.event.ChangeBaseUrlEvent;
import com.example.whale.data.sql.WebSourceIndexData;
import com.example.whale.manager.WebSourceManager;
import com.example.whale.rule.MyRule;
import com.example.whale.util.GridSpanDecoration;
import com.example.whale.util.SPUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.litepal.LitePal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import me.tvspark.model.analyzeRule.AnalyzeRule;

public class HomeActivity extends AppCompatActivity {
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
        setContentView(R.layout.activity_home);
        EventBus.getDefault().register(this);
        mRvHome = findViewById(R.id.rv_home);
        banner = findViewById(R.id.banner);
        textView = findViewById(R.id.textView);
        Log.e("BBGGGGGGGGGGGGGGG:", APP.WEB_SOURCE_URL);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(HomeActivity.this);
                builder.setTitle("你选择网站是：");
                List<WebSourceIndexData> listw = LitePal.findAll(WebSourceIndexData.class);
                String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都"};
//                Log.e("BBGGGGGGGGGGGGGGG;cities;size:", String.valueOf(cities.length));
//                Log.e("BBGGGGGGGGGGGGGGG;cities;2size:", String.valueOf(listw.size()));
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
                        startActivity(new Intent(HomeActivity.this,MainActivity.class));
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
        GridLayoutManager gridLayoutManager = new GridLayoutManager(HomeActivity.this, 3) { // from class: com.xing.mita.movie.fragment.five.FiveRecommendFragment.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvHome.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        this.mRvHome.setLayoutManager(gridLayoutManager);
        adapter = new HomeAdapter(this.listHome, gridLayoutManager,HomeActivity.this);
        this.mRvHome.setAdapter(this.adapter);
        this.mRvHome.setHasFixedSize(true);
        this.mRvHome.setNestedScrollingEnabled(false);
        webSourceIndexData = WebSourceManager.getWebSourceIndexData();
        if(webSourceIndexData == null){
            WebSourceManager.getHTTPWebSourceIndexData(HomeActivity.this);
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

                        Home homeMarquee = new Home();
                        homeMarquee.setType(6);
                        listHome.add(homeMarquee);


                        Elements elements = MyRule.getElements(str1,webSourceIndexData.getRuleIndexBannerList());
                        for (Element e:elements) {
                            String	title	= MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexBannerTitle()).replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexBannerLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexBannerCover());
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
                        home.setTitle((String) asList.get(webSourceIndexData.getIndex1VideoTypeId()));
                        home.setMoreIcon(R.drawable.ic_home_mark_2);
                        home.setType(0);
                        home.setContentLink(APP.WEB_SOURCE_URL);
                        listHome.add(home);


                        Elements elements1 = MyRule.getElements(str1,webSourceIndexData.getRuleIndex1List());
                        for (Element e:elements1) {
                            String	title	= MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherActor());
                            if(title.equals("黑暗荣耀")){
                                https://pic.feisuimg.com/upload/vod/20221230-1/acb62fee0e0c82312dca0b4eb373fefe.jpg
                                Log.e(title,coverUrl);
                            }
                            Log.e("标题title：",e.toString());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }



                        Home home1 = new Home();
                        home1.setTitle((String) asList.get(webSourceIndexData.getIndex2VideoTypeId()));
//                        home.setMoreIcon(R.drawable.ic_home_mark_4);
                        home.setType(0);
                        listHome.add(home1);
                        Elements elements2 = MyRule.getElements(str1,webSourceIndexData.getRuleIndex2List());
                        for (Element e:elements2) {
                            String	title	= MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }
                        Home home2 = new Home();
                        home2.setTitle((String) asList.get(webSourceIndexData.getIndex3VideoTypeId()));
                        home.setType(0);
                        home.setMoreIcon(R.drawable.ic_home_mark_7);
                        listHome.add(home2);
                        Elements elements3 = MyRule.getElements(str1,webSourceIndexData.getRuleIndex3List());
                        for (Element e:elements3) {
                            String	title	= MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }
                        Home home3 = new Home();
                        home3.setTitle((String) asList.get(webSourceIndexData.getIndex4VideoTypeId()));
//                        home.setMoreIcon(R.drawable.ic_home_mark_8);
                        home.setType(0);
                        listHome.add(home3);
                        Elements elements4 = MyRule.getElements(str1,webSourceIndexData.getRuleIndex4List());
                        for (Element e:elements4) {
                            String	title	= MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherTitle());
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link	= webSourceIndexData.getWebSourceBaseUrl() + MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            if(!ruleIndexOtherCover.contains("http")){
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl()+ ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString("class.pic-text text-right.0@text");
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            String coverUrl=MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherCover());
                            String ruleIndexOtherActor = MyRule.getString(e.toString(),webSourceIndexData.getRuleIndexOtherActor());
                            listHome.add(new Home(link, title, coverUrl, ruleIndexOtherActor));
                        }

                        handler.sendEmptyMessage(0);


                    }
                });

    }
}