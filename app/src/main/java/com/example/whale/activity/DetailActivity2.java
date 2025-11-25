package com.example.whale.activity;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.whale.R;
import com.example.whale.adapter.ChanelAdapter;
import com.example.whale.adapter.EpisodeAdapter;
import com.example.whale.data.bean.ListItem;
import com.example.whale.rule.MyRule;
import com.example.whale.thread.ThreadPoolProxyFactory;
import com.example.whale.util.GridSpanDecoration;
import com.example.whale.util.ViewUtil;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import cn.jzvd.JzvdStd;
import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;
import xyz.doikki.videocontroller.StandardVideoController;
import xyz.doikki.videocontroller.component.CompleteView;
import xyz.doikki.videocontroller.component.ErrorView;
import xyz.doikki.videocontroller.component.GestureView;
import xyz.doikki.videocontroller.component.PrepareView;
import xyz.doikki.videocontroller.component.TitleView;
import xyz.doikki.videocontroller.component.VodControlView;
import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoView;
public class DetailActivity2 extends AppCompatActivity {
    String link;
    String info;
    String time;
    String title;
    String img;
    //电脑UA,模拟谷歌浏览器
    String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    List<ChanelParcel> listChanelParcel = new ArrayList();
    TextView titleView;
    TextView descriptionView;
    ImageView imageView;
    TextView tvLabel;
    LinearLayout imageitem;
    ChanelAdapter chanelAdapter;
    EpisodeAdapter episodeAdapter;
    RecyclerView rvChanel;
    RecyclerView rvEpisode;
    VideoView mVideoView;
    WebView webView;
    WebViewClient webViewClient = new WebViewClient() {

        @Nullable
        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest w) {
            String url = w.getUrl().toString();
            if (url.contains(".mp4") || url.contains(".m3u8") || url.contains(".avi") ||
                    url.contains(".mov") || url.contains(".mkv") || url.contains(".flv") ||
                    url.contains(".f4v") || url.contains(".rmvb")) {
//                Log.e("嗅探结果：",url);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {

                        mVideoView.setUrl(url);

                        //保存播放进度
//            mVideoView.setProgressManager(new ProgressManagerImpl());
                        //播放状态监听
                        mVideoView.addOnStateChangeListener(mOnStateChangeListener);

                        //临时切换播放核心，如需全局请通过VideoConfig配置，详见MyApplication
                        //使用IjkPlayer解码
//            mVideoView.setPlayerFactory(IjkPlayerFactory.create());
                        //使用ExoPlayer解码
            mVideoView.setPlayerFactory(ExoMediaPlayerFactory.create());
                        //使用MediaPlayer解码
//            mVideoView.setPlayerFactory(AndroidMediaPlayerFactory.create());

                        //设置静音播放
//            mVideoView.setMute(true);

                        //从设置的position开始播放
//            mVideoView.skipPositionWhenPlay(10000);
                        imageitem.setVisibility(View.INVISIBLE);
                        mVideoView.setVisibility(View.VISIBLE);

                        mVideoView.start();

                    }
                });

            }

            return super.shouldInterceptRequest(view, w);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail2);
        link = getIntent().getStringExtra("link");
        title = getIntent().getStringExtra("title");
        info = getIntent().getStringExtra("info");
        time = getIntent().getStringExtra("time");
        img = getIntent().getStringExtra("img");

        rvChanel = findViewById(R.id.channe);
        rvEpisode = findViewById(R.id.episode);
        titleView = (TextView) findViewById(R.id.titleTextView);
        descriptionView = (TextView) findViewById(R.id.descriptionTextView);
        imageView = (ImageView) findViewById(R.id.imageView);
        tvLabel = (TextView) findViewById(R.id.tv_label);
        imageitem  = findViewById(R.id.imageitem);
        titleView.setText(title);
        descriptionView.setText(info);
        tvLabel.setText(time);
//            holder.imageView.setImageResource(newsItem.getImageUrl());
        Glide.with(imageView.getContext()).load(img).into(imageView);











        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(DetailActivity2.this);
        linearLayoutManager.setOrientation(RecyclerView.HORIZONTAL);
        this.rvChanel.setLayoutManager(linearLayoutManager);
        chanelAdapter = new ChanelAdapter(this);
        chanelAdapter.CT = new ChanelAdapter.OnItemClickListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.1
            @Override // me.tvspark.wrapper.adapter.ChanelAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> episodeList) {
                episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeList);
                Toast.makeText(DetailActivity2.this, "总共:"+episodeList.size(), Toast.LENGTH_SHORT).show();
            }
        };
//        this.g = chanelAdapter;
        this.rvChanel.setAdapter(chanelAdapter);
        GridLayoutManager gridLayoutManager= new GridLayoutManager(this, 4);


        this.rvEpisode.addItemDecoration(new GridSpanDecoration(ViewUtil.a(15)));
        this.rvEpisode.setNestedScrollingEnabled(false);
        this.rvEpisode.setLayoutManager(gridLayoutManager);
        episodeAdapter = new EpisodeAdapter(this,new ArrayList<>(),true);
        episodeAdapter.Dc = new EpisodeAdapter.OnItemClickListener() { // from class: me.tvspark.ui.main.detail.DetailActivity.2
            @Override // me.tvspark.wrapper.adapter.EpisodeAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i) {
//                DetailActivity.this.b(episodeParcel.getCount(), episodeParcel.getLink());
//                Toast.makeText(getApplicationContext(), episodeParcel.getLink(), Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(getApplicationContext(), KSYPlayerActivity.class);
//                intent.putExtra("key_string", episodeParcel.getLink());
//                intent.putExtra("title", episodeParcel.getCount());
//                startActivity(intent);
                webView.loadUrl(episodeParcel.getLink());
            }
        };
//        this.h = episodeAdapter;
        this.rvEpisode.setAdapter(episodeAdapter);
        webView = new WebView(this);
        //电脑UA,模拟谷歌浏览器
        String userAgent = "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/43.0.2357.134 Safari/537.36";
        WebSettings webSettings = webView.getSettings();
        //设置userAgent为电脑端的ua
        webSettings.setUserAgentString(userAgent);
        //设置默认为utf-8
        webSettings.setDefaultTextEncodingName("UTF-8");
        //设置WebView中加载页面字体变焦百分比，默认100
        webSettings.setTextZoom(100);
        //属性可以让webview只显示一列，也就是自适应页面大小,不能左右滑动
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        } else {
            webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        }

        //设置此属性，可任意比例缩放
        webSettings.setUseWideViewPort(false);
        webSettings.setLoadWithOverviewMode(true);

        //页面支持缩放
        webSettings.setBuiltInZoomControls(false);
        webSettings.setSupportZoom(false);
        webSettings.setDisplayZoomControls(false);
        //设置支持js
        webSettings.setJavaScriptEnabled(true);
        webSettings.setSavePassword(false);
        //设置 缓存模式
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);
        // 开启 DOM storage API 功能
        webSettings.setDomStorageEnabled(true);
        //listView,webView中滚动拖动到顶部或者底部时的阴影
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        webView.setVerticalScrollBarEnabled(false);
        webView.setVerticalScrollbarOverlay(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setHorizontalScrollbarOverlay(false);

        webView.setWebViewClient(webViewClient);




        mVideoView = findViewById(R.id.player);
        StandardVideoController controller = new StandardVideoController(this);
        //根据屏幕方向自动进入/退出全屏
//        controller.setEnableOrientation(true);

        PrepareView prepareView = new PrepareView(this);//准备播放界面
        prepareView.setClickStart();
        ImageView thumb = prepareView.findViewById(R.id.thumb);//封面图
        Glide.with(this).load(img).into(thumb);
        controller.addControlComponent(prepareView);

        controller.addControlComponent(new CompleteView(this));//自动完成播放界面

        controller.addControlComponent(new ErrorView(this));//错误界面

        TitleView titleView = new TitleView(this);//标题栏
        controller.addControlComponent(titleView);

        //根据是否为直播设置不同的底部控制条
            VodControlView vodControlView = new VodControlView(this);//点播控制条
            //是否显示底部进度条。默认显示
                vodControlView.showBottomProgress(false);
            controller.addControlComponent(vodControlView);


        GestureView gestureControlView = new GestureView(this);//滑动控制视图
        controller.addControlComponent(gestureControlView);
        //根据是否为直播决定是否需要滑动调节进度
//        controller.setCanChangePosition(false);

        //设置标题

        titleView.setTitle(title);

        //注意：以上组件如果你想单独定制，我推荐你把源码复制一份出来，然后改成你想要的样子。
        //改完之后再通过addControlComponent添加上去
        //你也可以通过addControlComponent添加一些你自己的组件，具体实现方式参考现有组件的实现。
        //这个组件不一定是View，请发挥你的想象力😃

        //如果你不需要单独配置各个组件，可以直接调用此方法快速添加以上组件
//            controller.addDefaultControlComponent(title, isLive);

        //竖屏也开启手势操作，默认关闭
            controller.setEnableInNormal(true);
        //滑动调节亮度，音量，进度，默认开启
//            controller.setGestureEnabled(false);
        //适配刘海屏，默认开启
//            controller.setAdaptCutout(false);
        //双击播放暂停，默认开启
//            controller.setDoubleTapTogglePlayEnabled(false);

        //在控制器上显示调试信息
//        controller.addControlComponent(new DebugInfoView(this));
        //在LogCat显示调试信息
//        controller.addControlComponent(new PlayerMonitor());

        //如果你不想要UI，不要设置控制器即可
        mVideoView.setVideoController(controller);

//        String url = intent.getStringExtra(IntentKeys.URL);

        //点击文件管理器中的视频，选择DKPlayer打开，将会走以下代码
//        if (TextUtils.isEmpty(url)
//                && Intent.ACTION_VIEW.equals(intent.getAction())) {
//            //获取intent中的视频地址
//            url = Utils.getFileFromContentUri(this, intent.getData());
//        }
//        mVideoView.setUrl(url);
//
//        //保存播放进度
////            mVideoView.setProgressManager(new ProgressManagerImpl());
//        //播放状态监听
//        mVideoView.addOnStateChangeListener(mOnStateChangeListener);
//
//        //临时切换播放核心，如需全局请通过VideoConfig配置，详见MyApplication
//        //使用IjkPlayer解码
////            mVideoView.setPlayerFactory(IjkPlayerFactory.create());
//        //使用ExoPlayer解码
////            mVideoView.setPlayerFactory(ExoMediaPlayerFactory.create());
//        //使用MediaPlayer解码
////            mVideoView.setPlayerFactory(AndroidMediaPlayerFactory.create());
//
//        //设置静音播放
////            mVideoView.setMute(true);
//
//        //从设置的position开始播放
////            mVideoView.skipPositionWhenPlay(10000);
//
//        mVideoView.start();


        getLinePlayURL(link);

    }


    private void getLinePlayURL(String url) {
        ThreadPoolProxyFactory.getNormalThreadPoolProxy().execute(new Runnable() {
            @Override
            public void run() {
                try {
//        OkGo.<String>get(url).headers("User-Agent", userAgent)
//                .execute(new StringCallback() {
//                    @Override
//                    public void onSuccess(Response<String> response) {
                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("User-Agent",userAgent);//tmap.put("token","tonken值");

//获取请求连接
                    Connection con = Jsoup.connect(url).headers(headers);
                    //解析请求结果
                    Document doc = con.get();
                    Elements docs = doc.select("td");
                    for (Element e:docs) {
                        String string = e.text();
                        if(string.contains("在线观看：") && string.contains("http")){
                            Log.e("在线观看::::",string);
                            Log.e("在线观看::::","************************************");
                            Log.e("在线观看::::",e.selectFirst("a").attr("href"));
                            Log.e("在线观看::::","************************************");
                        }
                    }
                    Element elements = docs.get(26);
                    String string = elements.text();
                    String href = elements.selectFirst("a").attr("href");
                    System.out.println( href);
                    if(href.isEmpty() || href == null || !href.contains("http")){
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getApplicationContext(), "没有在线播放地址！", Toast.LENGTH_SHORT).show();
                            }
                        });

                    }else {
                        Log.e("link:",link);
                        Log.e("href:",href);
                        initData(href);
                    }



                } catch (Exception e) {
                    Log.e("DetailActivity2getLinePlayURL", "run: 加载网页错误:" + e.getMessage());
//                    handler.sendEmptyMessage(10);
                }
            }
        });
    }









    private void initData(String url) {
        ThreadPoolProxyFactory.getNormalThreadPoolProxy().execute(new Runnable() {
            @Override
            public void run() {
                try {

                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("User-Agent",userAgent);//tmap.put("token","tonken值");

//获取请求连接
                    Connection con = Jsoup.connect(url).headers(headers);
                    //解析请求结果
                    Document doc = con.get();
                    Element element = doc.getElementsByClass("context").first();
                    // System.out.println(element);
                    Elements elements = element.getElementsByClass("widget box row");
                    int i = 1;
                    for (Element e : elements) {
                        ChanelParcel chanelParcel = new ChanelParcel();
                        Elements element2 = e.select("a");
                        if (element2 == null) {
                            continue;
                        }
                        chanelParcel.setChanel(e.getElementsByTag("h3").text());
                        List<EpisodeParcel> list = new ArrayList<>();
                        for (Element element3 : element2) {
                            EpisodeParcel episodeParcel = new EpisodeParcel();
                            String link = element3.absUrl("href");
                            episodeParcel.setLink(link);
                            String count=element3.text();
                            episodeParcel.setCount(count);
                            list.add(episodeParcel);
//                            System.out.println(j + "：" + element3.text()
//                                    + element3.absUrl("href"));
//                            j++;
                        }
                        chanelParcel.setEpisodeList(list);
                        System.out.println(e.getElementsByTag("h3").text() + "：" + i
                                + "   ");
                        listChanelParcel.add(chanelParcel);
                    }



//                    if (list.size() != 0) {
//                        Message obtain = Message.obtain();
//                        obtain.what = 0;
//                        obtain.obj = list;
//                        handler.sendMessage(obtain);
//                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if(listChanelParcel.size()>0){
                                episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listChanelParcel.get(0).getEpisodeList());
                            }
                            chanelAdapter.add(listChanelParcel);
                            chanelAdapter.notifyDataSetChanged();
                            episodeAdapter.notifyDataSetChanged();
                        }
                    });




//                    }
//                });


                } catch (Exception e) {
                    Log.e("DetailActivity2initData", "run: 加载网页错误:" + e.getMessage());
//                    handler.sendEmptyMessage(10);
                }
            }
        });
    }


    private VideoView.OnStateChangeListener mOnStateChangeListener = new VideoView.SimpleOnStateChangeListener() {
        @Override
        public void onPlayerStateChanged(int playerState) {
            switch (playerState) {
                case VideoView.PLAYER_NORMAL://小屏
                    break;
                case VideoView.PLAYER_FULL_SCREEN://全屏
                    break;
            }
        }

        @Override
        public void onPlayStateChanged(int playState) {
            switch (playState) {
                case VideoView.STATE_IDLE:
                    break;
                case VideoView.STATE_PREPARING:
                    break;
                case VideoView.STATE_PREPARED:
                    break;
                case VideoView.STATE_PLAYING:
                    //需在此时获取视频宽高
                    int[] videoSize = mVideoView.getVideoSize();
//                    L.d("视频宽：" + videoSize[0]);
//                    L.d("视频高：" + videoSize[1]);
                    break;
                case VideoView.STATE_PAUSED:
                    break;
                case VideoView.STATE_BUFFERING:
                    break;
                case VideoView.STATE_BUFFERED:
                    break;
                case VideoView.STATE_PLAYBACK_COMPLETED:
                    break;
                case VideoView.STATE_ERROR:
                    break;
            }
        }
    };

    @Override
    protected void onPause() {
        super.onPause();
        //如果视频还在准备就 activity 就进入了后台，建议直接将 VideoView release
        //防止进入后台后视频还在播放
        if (mVideoView.getCurrentPlayState() == VideoView.STATE_PREPARING) {
            mVideoView.release();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mVideoView.release();
    }
}