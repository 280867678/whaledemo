package com.example.whale.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.whale.R;
import com.example.whale.adapter.ChanelAdapter;
import com.example.whale.adapter.EpisodeAdapter;
import com.example.whale.adapter.HomeAdapter;
import com.example.whale.data.event.ChangeBaseUrlEvent;
import com.example.whale.data.sql.WebSourceSeasonData;
import com.example.whale.manager.WebSourceManager;
import com.example.whale.rule.MyRule;
import com.example.whale.util.GridSpanDecoration;
import com.example.whale.util.ViewUtil;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;

public class DetailActivity extends AppCompatActivity {
    String link;
    ImageView cover;
    TextView titles;
    TextView info;
    TextView desc;
    RecyclerView rvChanel;
    RecyclerView rvEpisode;
    WebSourceSeasonData webSourceSeasonData;
    ChanelAdapter chanelAdapter;
    EpisodeAdapter episodeAdapter;
    private int p =4;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        link = getIntent().getStringExtra("link");
        cover = findViewById(R.id.cover);
        titles = findViewById(R.id.titles);
        info = findViewById(R.id.info);
        desc = findViewById(R.id.desc);
        rvChanel = findViewById(R.id.channe);
        rvEpisode = findViewById(R.id.episode);
        EventBus.getDefault().register(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(DetailActivity.this);
        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
        this.rvChanel.setLayoutManager(linearLayoutManager);
        chanelAdapter = new ChanelAdapter(this);
        chanelAdapter.CT = new ChanelAdapter.OnItemClickListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.1
            @Override // me.tvspark.wrapper.adapter.ChanelAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> episodeList) {
                episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeList);
                Toast.makeText(DetailActivity.this, "总共:"+episodeList.size(), Toast.LENGTH_SHORT).show();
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
        webSourceSeasonData = WebSourceManager.getWebSourceSeasonData();
        if(webSourceSeasonData == null){
            WebSourceManager.getHTTPWebSourceSeasonData(DetailActivity.this);
        }else {
            getHTML();
        }
    }
    public  void getHTML(){
        OkGo.<String>get(this.link).execute(new StringCallback() {
            @Override
            public void onSuccess(Response<String> response) {
                final String html=response.body();

                String img = MyRule.getString(html,webSourceSeasonData.getRuleSeasonCover());
                Log.e("imgimgimgimgimgimg:",img);
                String title =MyRule.getString(html,webSourceSeasonData.getRuleSeasonTitle());
                String des =MyRule.getString(html,webSourceSeasonData.getRuleSeasonDesc());
                Elements elements = MyRule.getElements(html,webSourceSeasonData.getRuleSeasonInfoList());
                StringBuffer sb = new StringBuffer();
                for (Element e:elements) {
                    sb.append(e.text()).append("\n\r");
                }


                Elements elements2 = MyRule.getElements(html,webSourceSeasonData.getRuleChannelList());
                List<ChanelParcel> listChanelParcel = new ArrayList();
                if (elements2 != null && elements2.size() > 0) {

                    for (int i=0;i<elements2.size();i++) {
                        ChanelParcel chanelParcel = new ChanelParcel();
                        chanelParcel.setChanel("地址"+(i+1));
                        Elements elements3 = MyRule.getElements(elements2.get(i).toString(),webSourceSeasonData.getRuleEpisodeList());
                        if (elements3 != null && elements3.size() > 0) {
                            List<EpisodeParcel> list = new ArrayList<>();
                            for (int j=0;j<elements3.size();j++) {
                                EpisodeParcel episodeParcel = new EpisodeParcel();
                                String link = MyRule.getString(elements3.get(j).toString(),webSourceSeasonData.getRuleEpisodeLink());
                                episodeParcel.setLink(webSourceSeasonData.getRuleEpisodeLinkPrefix()+link);
                                String count=MyRule.getString(elements3.get(j).toString(),webSourceSeasonData.getRuleEpisodeName());
                                episodeParcel.setCount(count);
                                list.add(episodeParcel);
                            }
                            chanelParcel.setEpisodeList(list);
                        }
                        listChanelParcel.add(chanelParcel);
                    }



                    chanelAdapter.add(listChanelParcel);
                }
                Glide.with(getApplicationContext()).load(img).into(cover);
                if(listChanelParcel.size()>0){
                    episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listChanelParcel.get(0).getEpisodeList());
                }

                chanelAdapter.notifyDataSetChanged();
//                episodeAdapter.notifyDataSetChanged();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {

                        titles.setText(title);
                        info.setText(sb.toString());
                        desc.setText(des);
                        chanelAdapter.notifyDataSetChanged();
//                        episodeAdapter.notifyDataSetChanged();
                    }
                });

            }
        });
    }
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        webSourceSeasonData = WebSourceManager.getWebSourceSeasonData();
//        textView.setText(changeBaseUrlEvent.getWebSourceSiteName());
        getHTML();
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