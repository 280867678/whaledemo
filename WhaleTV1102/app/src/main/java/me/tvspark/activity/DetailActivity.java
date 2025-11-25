package me.tvspark.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.getbase.floatingactionbutton.FloatingActionsMenu;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jsoup.nodes.Element;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.CApplication;
import me.tvspark.R;
import me.tvspark.adapter.ChanelAdapter;
import me.tvspark.adapter.EpisodeAdapter;
import me.tvspark.analyze19102.AnalyzeRule;
import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.sql.WebSourceSeasonData;
import me.tvspark.fragment.IndexFragment;
import me.tvspark.module.WebSourceManager;
import me.tvspark.utils.ViewUtil;
import me.tvspark.wigh.ImageLoader;
import me.tvspark.wigh.RoundImageView;
import me.tvspark.wrapper.ExpandableTextView;

public class DetailActivity extends AppCompatActivity {
    @BindView(R.id.app_bar)
    public AppBarLayout appBarLayout;
    @BindView(R.id.collapsing_toolbar)
    public CollapsingToolbarLayout collapsingToolbar;
    @BindView(R.id.fab_layout)
    public FloatingActionsMenu fabLayout;
    @BindView(R.id.flyt_banner)
    public FrameLayout flytBanner;
    @BindView(R.id.flyt_native)
    public FrameLayout flytNative;
    @BindView(R.id.iv_cover_bg)
    public ImageView ivCovetBg;
    @BindView(R.id.iv_grid)
    public ImageView ivGrid;
    @BindView(R.id.iv_poster)
    public RoundImageView ivPoster;
    @BindView(R.id.rlyt_fab)
    public RelativeLayout rlytFab;
    @BindView(R.id.rv_chanel)
    public RecyclerView rvChanel;
    @BindView(R.id.rv_episode)
    public RecyclerView rvEpisode;
    @BindView(R.id.toolbar)
    public Toolbar toolbar;
    @BindView(R.id.tv_1)
    public TextView tv1;
    @BindView(R.id.tv_2)
    public TextView tv2;
    @BindView(R.id.tv_3)
    public TextView tv3;
    @BindView(R.id.expand_text_view)
    public ExpandableTextView tvDesc;
    @BindView(R.id.tv_last_episode)
    public TextView tvLastEpisode;
    @BindView(R.id.tv_no_desc)
    public TextView tvNoDesc;
    @BindView(R.id.tv_play_type)
    public TextView tvPlayType;
    @BindView(R.id.tv_source)
    public TextView tvSource;
    @BindView(R.id.tv_title)
    public TextView tvTitle;


    ChanelAdapter chanelAdapter;
    EpisodeAdapter episodeAdapter;
    private String r;
    private String o ;
    private int p ;
    private String f;
    private String n ;
    private String m ;
    private TextView[] l;
    WebSourceSeasonData webSourceSeasonData;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        ButterKnife.bind(this);
        EventBus.getDefault().register(this);

        this.f = getIntent().getStringExtra("key_string");
        this.m = getIntent().getStringExtra("key_string_one");
        this.n = getIntent().getStringExtra("key_string_two");
        this.p = getIntent().getIntExtra("key_integer", 2);
        this.o = getIntent().getStringExtra("key_string_4");
        this.toolbar.setTitleTextColor(ContextCompat.getColor(DetailActivity.this, R.color.white));
//        setSupportActionBar(this.toolbar);
//        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_white);
//        if (!TextUtils.isEmpty(this.m)) {
//            getSupportActionBar().setTitle(this.m);
//            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//        }

        ImageLoader.a(DetailActivity.this, this.n, this.ivPoster);
        ImageLoader.b(DetailActivity.this, this.n, this.ivCovetBg);

        this.l = new TextView[]{this.tv1, this.tv2, this.tv3};
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(DetailActivity.this);
        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
        this.rvChanel.setLayoutManager(linearLayoutManager);
         chanelAdapter = new ChanelAdapter(this);
        chanelAdapter.CT = new ChanelAdapter.OnItemClickListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.1
            @Override // me.tvspark.wrapper.adapter.ChanelAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> episodeList) {
                episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeList);
            }
        };
//        this.g = chanelAdapter;
        this.rvChanel.setAdapter(chanelAdapter);
        GridLayoutManager gridLayoutManager;
        if (this.p == 3) {
            gridLayoutManager = new GridLayoutManager(this, 2);
        } else {
            gridLayoutManager = new GridLayoutManager(this, 4);
        }

        this.rvEpisode.addItemDecoration(new GridSpanDecoration(ViewUtil.a(15)));
        this.rvEpisode.setNestedScrollingEnabled(false);
        this.rvEpisode.setLayoutManager(gridLayoutManager);
         episodeAdapter = new EpisodeAdapter(this,new ArrayList<>(),true);
        episodeAdapter.Dc = new EpisodeAdapter.OnItemClickListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.2
            @Override // me.tvspark.wrapper.adapter.EpisodeAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i) {
//                DetailActivity.this.b(episodeParcel.getCount(), episodeParcel.getLink());
                Toast.makeText(getApplicationContext(), episodeParcel.getLink(), Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getApplicationContext(), KSYPlayerActivity.class);
                intent.putExtra("key_string", episodeParcel.getLink());
                intent.putExtra("title", episodeParcel.getCount());
                startActivity(intent);
            }
        };
//        this.h = episodeAdapter;
        this.rvEpisode.setAdapter(episodeAdapter);
//        this.scrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.3
//            @Override // android.support.v4.widget.NestedScrollView.OnScrollChangeListener
//            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
//                if (scrollY == 0) {
//                    DetailActivity.this.fab.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).start();
//                } else if (scrollY == v.getChildAt(0).getMeasuredHeight() - v.getMeasuredHeight()) {
//                    int bottomMargin = ((CoordinatorLayout.LayoutParams) DetailActivity.this.fab.getLayoutParams()).bottomMargin;
//                    DetailActivity.this.fab.animate().translationY(DetailActivity.this.fab.getHeight() + bottomMargin).setInterpolator(new LinearInterpolator()).start();
//                }
//            }
//        });
        webSourceSeasonData = WebSourceManager.getWebSourceSeasonData();
        if(webSourceSeasonData == null){
            WebSourceManager.setWebSourceSeasonData(this);
        }else {
            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, webSourceSeasonData.getWebSourceSiteName(), true));
        }
//        a(false, this.f);


    }

    public  void getHtml(){
        OkGo.<String>get(this.f).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                final String html=response.body();
                AnalyzeRule analyzeRule = new AnalyzeRule();
                Glide.with(getApplicationContext()).load(analyzeRule.setContent(html).getString(webSourceSeasonData.getRuleSeasonCover())).into(ivCovetBg);
                List<Object> elements = analyzeRule.setContent(html).getElements(webSourceSeasonData.getRuleSeasonInfoList());
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = elements.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(((Element) it.next()).text().trim());
                    } catch (Exception unused) {
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add("状态：N/A");
                    arrayList.add("主演：N/A");
                    arrayList.add("类型：N/A");
                    arrayList.add("导演：N/A");
                }
                List<Object> elements2 = analyzeRule.setContent(html).getElements(webSourceSeasonData.getRuleChannelList());
                if (elements2 != null && elements2.size() > 0) {
                    List<ChanelParcel> listChanelParcel = new ArrayList();
                    for (int i=0;i<elements2.size();i++) {
                        ChanelParcel chanelParcel = new ChanelParcel();
                        chanelParcel.setChanel("地址"+i);
                        List<Object> elements3 = analyzeRule.setContent(elements2.get(i)).getElements(webSourceSeasonData.getRuleEpisodeList());
                        if (elements3 != null && elements3.size() > 0) {
                            List<EpisodeParcel> list = new ArrayList<>();
                            for (int j=0;j<elements3.size();j++) {
                                EpisodeParcel episodeParcel = new EpisodeParcel();
                                String link = analyzeRule.setContent(elements3.get(j)).getString(webSourceSeasonData.getRuleEpisodeLink());
                                episodeParcel.setLink(webSourceSeasonData.getRuleEpisodeLinkPrefix()+link);
                                String count=analyzeRule.setContent(elements3.get(j)).getString(webSourceSeasonData.getRuleEpisodeName());
                                episodeParcel.setCount(count);
                                list.add(episodeParcel);
                            }
                            chanelParcel.setEpisodeList(list);
                        }
                        listChanelParcel.add(chanelParcel);
                    }



                    chanelAdapter.add(listChanelParcel);
                }

                chanelAdapter.notifyDataSetChanged();
            }
        });
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.getUrlWebSource().equals(CApplication.URL_WEB_SOURCE_SEASON)) {
            if (reqWebSourceEvent.isSuccess()) {
                getHtml();
            } else {
                Toast.makeText(getApplicationContext(), "请求失败！！！", Toast.LENGTH_SHORT).show();
            }
        }
    }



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