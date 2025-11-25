package me.tvspark.fragment;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;

import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.CApplication;
import me.tvspark.R;
import me.tvspark.analyze19102.AnalyzeRule;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.module.WebSourceManager;
import me.tvspark.wigh.AutoScrollViewPager;
import me.tvspark.wigh.BanerAdapter;
import me.tvspark.wigh.BannerImgAdapter;
import me.tvspark.wigh.CirclePageIndicator;
import me.tvspark.wigh.IndexListAdapter;
import me.tvspark.wigh.IndexParcel;


public class IndexFragment extends Fragment {
    //    public ArrayList<I> Wwwwwwwwwwwwwwwwwwwwwww = new ArrayList<>();
//    public BasicOnScrollListener Wwwwwwwwwwwwwwwwwwwwwwww;
    public WebSourceIndexData webSourceIndexData = WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    @BindView(R.id.llyt_error)
    public LinearLayout llytError;
    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerView;
    @BindView(R.id.refresh_layout)
    public SwipeRefreshLayout mRefreshLayout;
    @BindView(R.id.rlyt_bg)
    public RelativeLayout rlytBg;
    @BindView(R.id.tv_change_web)
    public TextView tvChangeWeb;
    @BindView(R.id.tv_go_origin_web)
    public TextView tvGoOriginWeb;
    @BindView(R.id.tv_retry)
    public TextView tvRetry;
    private List<IndexParcel> list = new ArrayList();
    private List<IndexParcel> listBan = new ArrayList();
    protected boolean Fk = false;
    protected boolean Fl;
    private String imgReferer = "none";
    //    private List<Banbean> banList = new ArrayList();
    IndexListAdapter indexListAdapter;
    BanerAdapter bannerAdapter;
    private Handler handler = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {

            indexListAdapter.add(list);
//            bannerAdapter.add(listBan);
            mRefreshLayout.setRefreshing(false);
//            bannerAdapter.notifyDataSetChanged();
//            indexListAdapter.notifyDataSetChanged();
            Log.e("WhaleTVBannerActivity:", "notifyDataSetChanged:" + listBan.size());
//            intoBanner();
            return false;
        }
    });


    public IndexFragment() {
        // Required empty public constructor
    }


    public static IndexFragment newInstance(String param1, String param2) {
        IndexFragment fragment = new IndexFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_index, container, false);
        ButterKnife.bind(this, v);
        EventBus.getDefault().register(this);
        Fk = true;
        return v;
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
//        gridLayoutManager.setOrientation(1);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xing.mita.movie.adapter.HomeAdapter.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return indexListAdapter.getItemViewType(i) == 0 || indexListAdapter.getItemViewType(i) == 1 || indexListAdapter.getItemViewType(i) == 2 ? 3 : 1;
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), RecyclerView.VERTICAL, false);
//        linearLayoutManager.setOrientation(1);
//        this.banRecyclerView.setLayoutManager(linearLayoutManager);
        this.mRecyclerView.setLayoutManager(gridLayoutManager);
        indexListAdapter = new IndexListAdapter(getContext(), new ArrayList());
//        bannerAdapter = new BanerAdapter(BannerActivity.this, new ArrayList());
        this.mRecyclerView.setAdapter(indexListAdapter);
//        this.banRecyclerView.setAdapter(bannerAdapter);

        this.mRecyclerView.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));

        mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {

            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
            }
        });
        mRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                Wwwwwwwwwwwwwwwwwww(true);
            }
        });

    }

    private void Wwwwwwwwwwwwwwwwwww(boolean z) {
        Log.e("Wwwwwwwwwwwwwwwwwww  ", String.valueOf(this.Fk) + z + (WebSourceManager.dg() == null));
        if (this.Fk && z) {
            this.mRefreshLayout.setRefreshing(true);
            if (WebSourceManager.dg() == null) {
                this.Fl = false;
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getContext(), false, false);
                return;
            }
            this.imgReferer = WebSourceManager.dg().getImgReferer();
            WebSourceManager.IIlllllll(getContext());
//            this.mRefreshLayout.refresh();
            getHTML();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        Wwwwwwwwwwwwwwwwwww(getUserVisibleHint());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (!reqWebSourceEvent.toString().equals(CApplication.URL_WEB_SOURCE_INDEX)) {
            return;
        }
        if (reqWebSourceEvent.isSuccess) {
            Wwwwwwwwwwwwwwwwwww(!this.Fl);
        } else {
            this.mRefreshLayout.setRefreshing(false);
        }
    }

    public void getHTML() {
        List asList = Arrays.asList("本周热门", "最新电视剧", "最新电影", "最新综艺", "最新动漫");
        OkGo.<String>get(webSourceIndexData.getWebSourceBaseUrl())
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();

                        //sdk 大于6.0的判断
//                        if (Build.VERSION.SDK_INT >= 23) {
//                            int REQUEST_CODE_CONTACT = 101;
//                            String[] permissions = {
//                                    Manifest.permission.WRITE_EXTERNAL_STORAGE};
//                            //验证是否许可权限
//                            for (String str : permissions) {
//                                if (getActivity().checkSelfPermission(str) != PackageManager.PERMISSION_GRANTED) {
//                                    //申请权限
//                                    getActivity().requestPermissions(permissions, REQUEST_CODE_CONTACT);
//                                    return;
//                                } else {
//                                    String path = Environment.getExternalStorageDirectory() + "/0";
//                                    Log.e("------path", path);
//                                    File files = new File(path);
//                                    if (!files.exists()) {
//                                        files.mkdirs();
//                                    }
//                                    try {
//                                        FileWriter fw = new FileWriter(path + File.separator + "index.txt");
//                                        fw.write(str1);
//                                        fw.close();
//                                        Toast.makeText(getActivity(), "文件写入成功", Toast.LENGTH_SHORT).show();
//                                    } catch (Exception e) {
//                                        e.printStackTrace();
//                                    }
//
//                                }
//                            }
//                        }



















//                        Log.e("HYTML：", str1);
                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        List<Object> elementsban = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndexBannerList());

//                        Log.e("elements2.size()：", String.valueOf(elementsban.size()));
                        for (int i = 0; i < elementsban.size(); i++) {
                            String title = analyzeRule.setContent(elementsban.get(i)).getString(webSourceIndexData.getRuleIndexBannerTitle()).replaceAll("^\\[", "").replaceAll("]$", "");
//			RuleIndexBannerLink
//			HK.getIndexBannerLinkPrefix()
                            String link = webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(elementsban.get(i)).getString(webSourceIndexData.getRuleIndexOtherLink());
//        	RuleIndexOtherCover
                            String ruleIndexOtherCover = analyzeRule.setContent(elementsban.get(i)).getString(webSourceIndexData.getRuleIndexOtherCover());
                            if (!ruleIndexOtherCover.contains("http")) {
                                ruleIndexOtherCover = webSourceIndexData.getWebSourceBaseUrl() + ruleIndexOtherCover;
                            }
//                            String ruleIndexOtherActor = analyzeRule.setContent(elementsban.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber());
//                            System.out.println("标题"+i+":"+title+"\n\r");
//                            System.out.println("标题链接"+i+":"+link+"\n\r");
//                            System.out.println("标题图片"+i+":"+ruleIndexOtherCover+"\n\r");
//                            System.out.println("ruleIndexOtherActor"+i+":"+ruleIndexOtherActor+"\n\r");
                            listBan.add(new IndexParcel(0, ruleIndexOtherCover, link, title));

                        }
                        IndexParcel banner = new IndexParcel();
                        banner.setListBan(listBan);
                        banner.setType(0);
                        list.add(banner);

                        IndexParcel marquee = new IndexParcel();
                        marquee.setColumnTitle("通告:" + CApplication.versionParcel.marqueeTxt);
                        marquee.setType(1);
                        list.add(marquee);


                        IndexParcel indexParcel = new IndexParcel();
                        indexParcel.setColumnTitle("热播推荐");
                        indexParcel.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[0]);
                        indexParcel.setWenUrl(webSourceIndexData.getWebSourceBaseUrl());
                        indexParcel.setType(2);
                        list.add(indexParcel);

                        List<Object> elements = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex1List());
//                        Log.e("elements.size()：", String.valueOf(elements.size()));
//                        Log.e("elements.size()00000：", String.valueOf(elements.get(0)));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i = 0; i < elements.size(); i++) {
                            String title = analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherTitle());
                            String link = webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherLink());
                            String coverUrl = analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherCover());
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


//                            Log.e("ruleIndexOtherNumber:", analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber()));
//                            Log.e("ruleIndexOtherActor:", analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber()));
                            String ruleIndexOtherActor = analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber());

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
//                        indexParcel1.setWenUrl("https://www.pianmas.com");
                        indexParcel1.setType(2);
                        list.add(indexParcel1);

                        List<Object> elements2 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex2List());
//                        Log.e("elements.size()：", String.valueOf(elements2.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i = 0; i < elements2.size(); i++) {
                            String title = analyzeRule.setContent(elements2.get(i)).getString(webSourceIndexData.getRuleIndexOtherTitle());
                            String link = webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(elements2.get(i)).getString(webSourceIndexData.getRuleIndexOtherLink());
                            String coverUrl = analyzeRule.setContent(elements2.get(i)).getString(webSourceIndexData.getRuleIndexOtherCover());
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");

//                            Log.e("ruleIndexOtherNumber:", analyzeRule.setContent(elements.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber()));

                            String ruleIndexOtherNumber = analyzeRule.setContent(elements2.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber());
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
//                        indexParcel3.setWenUrl("https://www.pianmas.com");
                        indexParcel3.setType(2);
                        list.add(indexParcel3);
//                        Log.e("webSourceIndexData.getRuleIndex4List()：", String.valueOf(webSourceIndexData.getRuleIndex4List()));
                        List<Object> elements3 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex4List());
//                        Log.e("elements.size()：", String.valueOf(elements3.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i = 0; i < elements3.size(); i++) {
                            String title = analyzeRule.setContent(elements3.get(i)).getString(webSourceIndexData.getRuleIndexOtherTitle());
                            String link = webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(elements3.get(i)).getString(webSourceIndexData.getRuleIndexOtherLink());
                            String coverUrl = analyzeRule.setContent(elements3.get(i)).getString(webSourceIndexData.getRuleIndexOtherCover());
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                            String ruleIndexOtherActor = analyzeRule.setContent(elements3.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber());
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
//                        indexParcel4.setWenUrl("https://www.pianmas.com");
                        indexParcel4.setType(2);
                        list.add(indexParcel4);

                        List<Object> elements4 = analyzeRule.setContent(str1).getElements(webSourceIndexData.getRuleIndex4List());
//                        Log.e("elements.size()：", String.valueOf(elements4.size()));
//                        tv1.setText(tv1.getText()+"\n\n\r\r"+String.valueOf(elements.size()));
                        for (int i = 0; i < elements4.size(); i++) {
                            String title = analyzeRule.setContent(elements4.get(i)).getString(webSourceIndexData.getRuleIndexOtherTitle());
                            String link = webSourceIndexData.getWebSourceBaseUrl() + analyzeRule.setContent(elements4.get(i)).getString(webSourceIndexData.getRuleIndexOtherLink());
                            String coverUrl = analyzeRule.setContent(elements4.get(i)).getString(webSourceIndexData.getRuleIndexOtherCover());
//                            System.out.println("SSSSSSS标题"+i+":"+title+"\n\r");
//                            System.out.println("SSSSSSS标题链接"+i+":"+link+"\n\r");
//                            System.out.println("SSSSSSS标题图片"+i+":"+coverUrl+"\n\r");


                            String ruleIndexOtherActor = analyzeRule.setContent(elements4.get(i)).getString(webSourceIndexData.getRuleIndexOtherNumber());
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