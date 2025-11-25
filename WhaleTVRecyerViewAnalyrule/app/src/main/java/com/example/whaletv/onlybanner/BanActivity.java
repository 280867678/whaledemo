package com.example.whaletv.onlybanner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;

import com.example.whaletv.R;
import com.example.whaletv.ban.AutoScrollViewPager;
import com.example.whaletv.ban.BanerAdapter;
import com.example.whaletv.ban.BannerImgAdapter;
import com.example.whaletv.ban.CirclePageIndicator;
import com.example.whaletv.ban.IndexParcel;
import com.example.whaletv.w.analyze19102.AnalyzeRule;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class BanActivity extends AppCompatActivity {
    @BindView(R.id.viewpager_indicator)
    public CirclePageIndicator indicator;
    @BindView(R.id.tv_indicator_title)
    public TextView tvIndicator;
    @BindView(R.id.viewpager_content)
    public AutoScrollViewPager viewpager;
    private List<IndexParcel> listBan = new ArrayList();
    public OnBannerChangeListener onBannerChangeListener = null;
    public BannerImgAdapter bannerImgAdapter;
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = false;
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = "NONE";

    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {
//            bannerImgAdapter.imageIdList = listBan;
////            bannerImgAdapter.notifyDataSetChanged();
//            onBannerChangeListener.onBannerChangeListener.clear();
//            onBannerChangeListener.onBannerChangeListener.addAll(listBan);
//            bannerAdapter.notifyDataSetChanged();
//            indexListAdapter.notifyDataSetChanged();
            Log.e("WhaleTVBannerActivity:","notifyDataSetChanged:"+listBan.size());
            initView();
            return false;
        }
    });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ban);
        ButterKnife.bind(this);




        getHTML();
    }

    private void initView() {

        TextView textView;
//        IndexParcel indexParcel3 = this.listIndexParcel.get(i);
//        BannerImgAdapter bannerImgAdapter = this.bannerImgAdapter;
        String str = "These violent delights have violent ends.";
        if (bannerImgAdapter == null) {
            this.bannerImgAdapter = new BannerImgAdapter(this, listBan);
//            BanerAdapter.ViewHolderBanner viewHolderBanner = (BanerAdapter.ViewHolderBanner) viewHolder;
            if (viewpager.getAdapter() == null) {
                viewpager.setAdapter(this.bannerImgAdapter);
            }
            indicator.setViewPager(viewpager);
            textView = tvIndicator;
        } else {
//            List<IndexParcel> videoList = listIndexParcel;
            bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            List<IndexParcel> arrayList = listBan == null ? new ArrayList() : listBan;
            bannerImgAdapter.imageIdList = arrayList;
            if (arrayList.isEmpty()) {
                bannerImgAdapter.imageIdList.add(new IndexParcel());
            }
            bannerImgAdapter.notifyDataSetChanged();
//            BanerAdapter.ViewHolderBanner viewHolderBanner2 = (BanerAdapter.ViewHolderBanner) viewHolder;
            if (listBan.size() <= viewpager.getCurrentItem() || listBan.get(viewpager.getCurrentItem()) == null || TextUtils.isEmpty(listBan.get(viewpager.getCurrentItem()).getTitle())) {
                textView = tvIndicator;
            } else {
                textView = tvIndicator;
                str = listBan.get(viewpager.getCurrentItem()).getTitle();
            }
        }
        textView.setText(str);
        OnBannerChangeListener onBannerChangeListener = this.onBannerChangeListener;
        if (onBannerChangeListener == null) {
//            BanerAdapter.ViewHolderBanner viewHolderBanner3 = (BanerAdapter.ViewHolderBanner) viewHolder;
            OnBannerChangeListener onBannerChangeListener2 = new OnBannerChangeListener(tvIndicator, listBan);
            this.onBannerChangeListener = onBannerChangeListener2;
            viewpager.addOnPageChangeListener(onBannerChangeListener2);
        } else {
//                    List<IndexParcel> videoList2 = indexParcel3.getVideoList();
            onBannerChangeListener.onBannerChangeListener.clear();
            onBannerChangeListener.onBannerChangeListener.addAll(listBan);
        }
//        BanerAdapter.ViewHolderBanner viewHolderBanner4 = (BanerAdapter.ViewHolderBanner) viewHolder;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            AutoScrollViewPager autoScrollViewPager = viewpager;
            autoScrollViewPager.isAutoScroll = false;
            autoScrollViewPager.handler.removeMessages(0);
        } else if (viewpager.isCycle) {
            viewpager.startAutoScroll();
        } else {
            if (listBan.size() > viewpager.getCurrentItem() && listBan.get(viewpager.getCurrentItem()) != null) {
                tvIndicator.setText(listBan.get(viewpager.getCurrentItem()).getTitle());
            }
            viewpager.startAutoScroll();
        }
    }

    public void getHTML() {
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
                            listBan.add(new IndexParcel(0, ruleIndexOtherCover, link, title));

                        }


                        handler.sendEmptyMessage(0);


                    }
                });










    }









    public class OnBannerChangeListener implements ViewPager.OnPageChangeListener {
        public TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public List<IndexParcel> onBannerChangeListener;

        public OnBannerChangeListener(TextView textView, List<IndexParcel> list) {
            this.onBannerChangeListener = list;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = textView;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (i >= this.onBannerChangeListener.size() || this.onBannerChangeListener.get(i) == null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText("");
            } else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText(this.onBannerChangeListener.get(i).getTitle());
            }
        }
    }



































}