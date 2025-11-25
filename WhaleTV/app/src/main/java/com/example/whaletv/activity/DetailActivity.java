package com.example.whaletv.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;
import com.example.whaletv.adapter.ChanelAdapter;
import com.example.whaletv.adapter.EpisodeAdapter;
import com.example.whaletv.bean.ChanelParcel;
import com.example.whaletv.bean.EpisodeParcel;
import com.example.whaletv.bean.ParsedParcel;
import com.example.whaletv.bean.VideoDetailParcel;
import com.example.whaletv.bean.WebSourceSeasonData;
import com.example.whaletv.model.AnalyzeRule;
import com.example.whaletv.view.GenreParcel;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;

import org.jsoup.nodes.Element;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class DetailActivity extends AppCompatActivity {
    public NativeExpressADView Wwwwwwwwwwwwww;
    public NativeExpressAD Wwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwww;
    public TextView[] Wwwwwwwwwwwwwwwwwwwwww;
    public VideoDetailParcel Wwwwwwwwwwwwwwwwwwwwwww;
    public EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwww;
    public ChanelAdapter Wwwwwwwwwwwwwwwwwwwwwwwww;
    public FrameLayout flytBanner;
    @BindView(R.id.flyt_native)
    public FrameLayout flytNative;

    @BindView(R.id.iv_grid)
    public ImageView ivGrid;
    @BindView(R.id.rv_chanel)
    public RecyclerView rvChanel;
    @BindView(R.id.rv_episode)
    public RecyclerView rvEpisode;
    //    @BindView(R.id.tv_title)
//    public TextView tvTitle;
    public String Wwwwwwwwwwwwwwwwwwwwwwwwww = "";
    public boolean Wwwwwwwwwwwwwwwww = true;
    public boolean Wwwwwwwwwwwwwwww = true;
    public List<ChanelParcel> listc = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        ButterKnife.bind(this);
        String stringLink = getIntent().getStringExtra("key_string_one");
        String stringTitle = getIntent().getStringExtra("key_string_two");
        String stringCoverUrl = getIntent().getStringExtra("key_string_4");
//        tvTitle.setText(stringTitle);
//        Glide.with(this).load(stringCoverUrl).into(ivGrid);
        initData(stringLink);
    }

    private void initData(String stringLink) {
        String Wwwwwwwwwwwwwwwwwwwwwwwwwwww = "";

        OkGo.<String>get(stringLink)
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();
                        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                        int i;
                        StringBuilder sb;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3;
                        VideoDetailParcel videoDetailParcel = new VideoDetailParcel();
                        ParsedParcel parsedParcel = new ParsedParcel();


                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        videoDetailParcel.setCoverUrl(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", analyzeRule.setContent(str1).getString("class.stui-content__thumb.0@tag.img.0@data-original")));

                        if (!TextUtils.isEmpty(videoDetailParcel.getCoverUrl()) && !videoDetailParcel.getCoverUrl().startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                            if (videoDetailParcel.getCoverUrl().startsWith("/")) {
                                sb3 = new StringBuilder();
                                sb3.append("https://www.pianmas.com");
                                sb3.append(videoDetailParcel.getCoverUrl());
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append("https://www.pianmas.com");
                                sb3.append("/");
                                sb3.append(videoDetailParcel.getCoverUrl());
                            }
                            videoDetailParcel.setCoverUrl(sb3.toString());
                        }

                        videoDetailParcel.setTitle(analyzeRule.setContent(str1).getString("class.stui-content__detail.0@class.title.0@text"));
                        List<Object> elements = analyzeRule.setContent(str1).getElements("class.stui-content__detail.0@tag.p");
                        ArrayList arrayList = new ArrayList();
                        Iterator<Object> it = elements.iterator();
                        while (it.hasNext()) {

                            arrayList.add(((Element) it.next()).text().trim());

                        }
                        if (arrayList.isEmpty()) {
                            arrayList.add("状态：N/A");
                            arrayList.add("主演：N/A");
                            arrayList.add("类型：N/A");
                            arrayList.add("导演：N/A");
                        }
                        videoDetailParcel.setTvsList(arrayList);
                        videoDetailParcel.setDesc(analyzeRule.setContent(str1).getString("class.detail-content.0@text"));
                        List<Object> elements2 = analyzeRule.setContent(str1).getElements("class.stui-content__playlist clearfix");
                        ArrayList arrayList2 = new ArrayList();
                        if (elements2 != null && elements2.size() > 0) {
                            int i2 = 0;
                            while (i2 < elements2.size()) {
                                ChanelParcel chanelParcel = new ChanelParcel();
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("地址");
                                int i3 = i2 + 1;
                                sb4.append(i3);
                                chanelParcel.setChanel(sb4.toString());
                                List<Object> elements3 = analyzeRule.setContent(elements2.get(i2)).getElements("tag.li");
                                ArrayList arrayList3 = new ArrayList();
                                if (elements3 != null && elements3.size() > 0) {
                                    Iterator<Object> it2 = elements3.iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        EpisodeParcel episodeParcel = new EpisodeParcel();
                                        List<Object> list = elements2;
                                        Iterator<Object> it3 = it2;
                                        String string = analyzeRule.setContent(next).getString("tag.a.0@href");
                                        if (TextUtils.isEmpty("https://www.pianmas.com")) {
                                            i = i3;
                                        } else {
                                            if ("https://www.pianmas.com".equals("<js>")) {
                                                sb2 = new StringBuilder();
                                                i = i3;
                                                sb2.append(Wwwwwwwwwwwwwwwwwwwwwwwwwwww);
                                                sb2.append("<js>");
                                            } else {
                                                i = i3;
                                                if ("https://www.pianmas.com".contains("{id}")) {
                                                    string = "https://www.pianmas.com".replace("{id}", string);
                                                } else {
                                                    sb2 = new StringBuilder();
                                                    sb2.append("https://www.pianmas.com");
                                                }
                                            }
                                            sb2.append(string);
                                            string = sb2.toString();
                                        }
                                        if (!string.startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                                            if (string.startsWith("/")) {
                                                sb = new StringBuilder();
                                                sb.append(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://www.pianmas.com"));
                                            } else {
                                                sb = new StringBuilder();
                                                sb.append(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://www.pianmas.com"));
                                                sb.append("/");
                                            }
                                            sb.append(string);
                                            string = sb.toString();
                                        }
                                        episodeParcel.setLink(string);
                                        episodeParcel.setCount(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoDetailParcel.getTitle(), analyzeRule.setContent(next).getString("tag.a.0@text")));
                                        arrayList3.add(episodeParcel);
                                        elements2 = list;
                                        it2 = it3;
                                        i3 = i;
                                    }
                                }
                                List<Object> list2 = elements2;
                                int i4 = i3;
                                if (!arrayList3.isEmpty()) {
//                                        if (isEpisoeListReverse()) {
//                                            Collections.reverse(arrayList3);
//                                        }
                                    chanelParcel.setEpisodeList(arrayList3);
                                    arrayList2.add(chanelParcel);
                                }
                                elements2 = list2;
                                i2 = i4;
                            }
                        }
                        videoDetailParcel.setChanelList(arrayList2);
//                        List<Object> elements4 = analyzeRule.setContent(str1).getElements("");
//                        ArrayList arrayList4 = new ArrayList();
//                        if (elements4 != null && elements4.size() > 0) {
//                            for (Object obj : elements4) {
//                                GenreParcel genreParcel = new GenreParcel();
//                                genreParcel.setName(analyzeRule.setContent(obj).getString(""));
//                                genreParcel.setLink("" + analyzeRule.setContent(obj).getString(""));
//                                arrayList4.add(genreParcel);
//                            }
//                        }
//                        videoDetailParcel.setDownloadList(arrayList4);
                        parsedParcel.setSuccess(true);
                        parsedParcel.setObj(videoDetailParcel);
                        Wwwwwwwwwwwwwwwwwwwwwww = videoDetailParcel;


                        iniView();
                        ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                    }
                });
    }

    private void iniView() {
//        Wwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwww.getChanelList().get(0).getEpisodeList(),0,0);
//        Wwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwww.getChanelList(), 0);
//        LinearLayoutManager linearLayoutManager;
//        ImageView imageView = this.ivGrid;
////        if (z) {
//            imageView.setImageResource(R.drawable.ic_category_vertical_green);
//            linearLayoutManager = new GridLayoutManager(this, 4);
//            this.rvEpisode.setNestedScrollingEnabled(false);
//            try {
//                this.rvEpisode.removeItemDecorationAt(0);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//            this.rvEpisode.addItemDecoration(new GridSpanDecoration((int) (15 * Resources.getSystem().getDisplayMetrics().density)));
//        } else {
//            imageView.setImageResource(R.drawable.ic_category_grid_green);
//            linearLayoutManager = new LinearLayoutManager(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//            linearLayoutManager.setOrientation(1);
//            this.rvEpisode.setNestedScrollingEnabled(false);
//            try {
//                this.rvEpisode.removeItemDecorationAt(0);
//            } catch (Exception e2) {
//                e2.printStackTrace();
//            }
//            this.rvEpisode.addItemDecoration(new SpacesItemDecoration(r40.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(15), 1));
//        }
//        this.rvEpisode.setLayoutManager(linearLayoutManager);
//        this.Wwwwwwwwwwwwwwww = z;
        Wwwwwwwwwwwwwwwwwwwwwwwww = new ChanelAdapter(this, Wwwwwwwwwwwwwwwwwwwwwww.getChanelList());
        Wwwwwwwwwwwwwwwwwwwwwwww = new EpisodeAdapter(this, Wwwwwwwwwwwwwwwwwwwwwww.getChanelList().get(0).getEpisodeList(),true);
        LinearLayoutManager linearLayoutManager = new GridLayoutManager(this, 4);
        ivGrid.setImageResource(R.drawable.ic_category_vertical_green);
        this.rvEpisode.setNestedScrollingEnabled(false);
//        this.rvEpisode.removeItemDecorationAt(0);
        rvEpisode.addItemDecoration(new GridSpanDecoration((int) (15 * Resources.getSystem().getDisplayMetrics().density)));
        rvEpisode.setLayoutManager(linearLayoutManager);
        rvEpisode.setAdapter(Wwwwwwwwwwwwwwwwwwwwwwww);
        Wwwwwwwwwwwwwwwwwwwwwwww.notifyDataSetChanged();


        rvChanel.addItemDecoration(new GridSpanDecoration((int) (15 * Resources.getSystem().getDisplayMetrics().density)));
        rvChanel.setLayoutManager(new GridLayoutManager(this, 4));
        rvChanel.setAdapter(Wwwwwwwwwwwwwwwwwwwwwwwww);
        Wwwwwwwwwwwwwwwwwwwwwwwww.notifyDataSetChanged();
    }


    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (str2.startsWith("//")) {
            str = "http:";
        } else if (str2.startsWith("http")) {
            return str2;
        }
        return str + str2;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        return TextUtils.isEmpty(str) ? "" : str.endsWith("/") ? xxx(str, -1, 0) : str;
    }

    public static String xxx(String str, int i, int i2) {
        return str.substring(i2, str.length() + i);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = str2.replace(str, "");
        }
        return str2.toLowerCase().replace("会员版", "").replace("会员", "").replace("未删减版", "").replace("未删减", "").replace("hdtv版", "").replace("hdtv", "").replace("dvd版", "").replace("dvd", "").replace("vip", "").replace("更新", "").trim().toUpperCase();
    }

    public class GridSpanDecoration extends RecyclerView.ItemDecoration {
        public final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public GridSpanDecoration(int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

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
            if (recyclerView.getLayoutDirection() == View.LAYOUT_DIRECTION_RTL) {
                int i5 = rect.left;
                rect.left = rect.right;
                rect.right = i5;
            }
        }
    }


}