package com.example.whaletv.ban;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.example.whaletv.R;
import com.example.whaletv.w.analyze19102.AnalyzeRule;

import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;


//https://github.com/Trinea/android-demo
//        https://github.com/JakeWharton/salvage
//        https://github.com/JakeWharton/ViewPagerIndicator
public class BannerActivity extends AppCompatActivity {
    @BindView(R.id.mRecyclerView)
    public RecyclerView mRecyclerView;
//    @BindView(R.id.ban)
//    public RecyclerView banRecyclerView;

    private List<IndexParcel> list = new ArrayList();
    private List<IndexParcel> listBan = new ArrayList();
//    private List<Banbean> banList = new ArrayList();
    IndexListAdapter indexListAdapter;
//    BanerAdapter bannerAdapter;
    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {

            indexListAdapter.add(list);
//            bannerAdapter.add(listBan);
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
//                    bannerAdapter.notifyDataSetChanged();
                }
            });
//            bannerAdapter.notifyDataSetChanged();
//            indexListAdapter.notifyDataSetChanged();
            Log.e("WhaleTVBannerActivity:","notifyDataSetChanged:"+listBan.size());
            return false;
        }
    });
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banner);
        ButterKnife.bind(this);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(BannerActivity.this,3) ;
//        gridLayoutManager.setOrientation(1);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xing.mita.movie.adapter.HomeAdapter.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return indexListAdapter.getItemViewType(i) == 0 || indexListAdapter.getItemViewType(i) == 1  || indexListAdapter.getItemViewType(i) == 2 ? 3 : 1;
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this,RecyclerView.VERTICAL,false);
//        linearLayoutManager.setOrientation(1);
//        this.banRecyclerView.setLayoutManager(linearLayoutManager);
        this.mRecyclerView.setLayoutManager(gridLayoutManager);
        indexListAdapter = new IndexListAdapter(BannerActivity.this, new ArrayList());
//        bannerAdapter = new BanerAdapter(BannerActivity.this, new ArrayList());
        this.mRecyclerView.setAdapter(indexListAdapter);
//        this.banRecyclerView.setAdapter(bannerAdapter);

        this.mRecyclerView.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
        getHTML();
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
                            listBan.add(new IndexParcel(0,ruleIndexOtherCover, link,title));

                        }
                        IndexParcel banner = new IndexParcel();
                        banner.setListBan(listBan);
                        banner.setType(0);
                        list.add(banner);

                        IndexParcel marquee = new IndexParcel();
                        marquee.setColumnTitle("通告---marquee");
                        marquee.setType(1);
                        list.add(marquee);


                        IndexParcel indexParcel = new IndexParcel();
                        indexParcel.setColumnTitle("热播推荐");
                        indexParcel.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[0]);
                        indexParcel.setWenUrl("https://www.pianmas.com");
                        indexParcel.setType(2);
                        list.add(indexParcel);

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

                            IndexParcel indexParcel8 = new IndexParcel();
                            indexParcel8.setTitle(title);
                            indexParcel8.setCoverUrl(coverUrl);
                            indexParcel8.setLink(link);
                            indexParcel8.setActor(ruleIndexOtherActor);
                            indexParcel8.setType(3);
                            list.add(indexParcel8);



                        }
                        IndexParcel indexParcel1 = new IndexParcel();
                        indexParcel1.setColumnTitle("最新综艺");
                        indexParcel1.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[2]);
                        indexParcel1.setWenUrl("https://www.pianmas.com");
                        indexParcel1.setType(2);
                        list.add(indexParcel1);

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
                            IndexParcel indexParcel8 = new IndexParcel();
                            indexParcel8.setTitle(title);
                            indexParcel8.setCoverUrl(coverUrl);
                            indexParcel8.setLink(link);
                            indexParcel8.setActor(ruleIndexOtherNumber);
                            indexParcel8.setType(3);
                            list.add(indexParcel8);

                        }




                        IndexParcel indexParcel3 = new IndexParcel();
                        indexParcel3.setColumnTitle("人气动漫");
                        indexParcel3.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[3]);
                        indexParcel3.setWenUrl("https://www.pianmas.com");
                        indexParcel3.setType(2);
                        list.add(indexParcel3);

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
                            IndexParcel indexParcel8 = new IndexParcel();
                            indexParcel8.setTitle(title);
                            indexParcel8.setCoverUrl(coverUrl);
                            indexParcel8.setLink(link);
                            indexParcel8.setActor(ruleIndexOtherActor);
                            indexParcel8.setType(3);
                            list.add(indexParcel8);

                        }









                        IndexParcel indexParcel4 = new IndexParcel();
                        indexParcel4.setColumnTitle("精彩影视");
                        indexParcel4.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[1]);
                        indexParcel4.setWenUrl("https://www.pianmas.com");
                        indexParcel4.setType(2);
                        list.add(indexParcel4);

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
                            IndexParcel indexParcel8 = new IndexParcel();
                            indexParcel8.setTitle(title);
                            indexParcel8.setCoverUrl(coverUrl);
                            indexParcel8.setLink(link);
                            indexParcel8.setActor(ruleIndexOtherActor);
                            indexParcel8.setType(3);
                            list.add(indexParcel8);

                        }

                        handler.sendEmptyMessage(0);


                    }
                });
    }











































    /* loaded from: classes3.dex */
    public class GridSpanDecoration extends RecyclerView.ItemDecoration {
        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public GridSpanDecoration(int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

        @SuppressLint("WrongConstant")
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int spanCount = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
            GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
            int spanIndex = layoutParams.getSpanIndex();
            int spanSize = layoutParams.getSpanSize();
            int i = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (spanIndex != 0) {
                i /= 2;
            }
            rect.left = i;
            int i2 = spanIndex + spanSize;
            int i3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (i2 != spanCount) {
                i3 /= 2;
            }
            rect.right = i3;
            int i4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            rect.top = i4 / 2;
            rect.bottom = i4 / 2;
            if (recyclerView.getLayoutDirection() == 1) {
                int i5 = rect.left;
                rect.left = rect.right;
                rect.right = i5;
            }
        }
    }


}