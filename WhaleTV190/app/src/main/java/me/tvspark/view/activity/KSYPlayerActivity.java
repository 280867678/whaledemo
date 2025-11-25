package me.tvspark.view.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import android.support.v4.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jzvd.JZMediaManager;
import cn.jzvd.Jzvd;
import com.stub.StubApp;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.EpisodeAdapter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.event.VideoPlayEvent;
import me.tvspark.data.sql.VideoPlayPosData;
import me.tvspark.presenter.PlayerPresenterImpl;
import me.tvspark.presenter.contract.PlayerContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.utils.wrapper.MyJzvdStd;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.R;
import org.greenrobot.eventbus.EventBus;
import org.litepal.crud.callback.CountCallback;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class KSYPlayerActivity extends BaseActivity<PlayerContract.Presenter> implements PlayerContract.View {
    private AdViewBanner MX;
    private boolean Nj;
    private EpisodeAdapter OO;
    private boolean PQ;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    private boolean isCanIframe;
    @BindView(R.id.llyt_airplay)
    LinearLayout llytAirplay;
    @BindView(R.id.llyt_operate)
    LinearLayout llytOperate;
    @BindView(R.id.llyt_parse)
    LinearLayout llytParse;
    @BindView(R.id.llyt_pcplay)
    LinearLayout llytPcplay;
    @BindView(R.id.llyt_third_player)
    LinearLayout llytThirdPlayer;
    @BindView(R.id.video)
    MyJzvdStd myJzvdStd;
    @BindView(R.id.rlyt_operate)
    RelativeLayout rlytOperate;
    @BindView(R.id.rv_episode)
    RecyclerView rvEpisode;
    @BindView(R.id.scroll)
    NestedScrollView scrollView;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    private String PK = "";
    private String detailUrl = "";
    private String PL = "";
    private String videoTitle = "";
    private String PM = "";
    private String PN = "";
    private boolean PO = false;
    private int PP = -1;

    static {
        StubApp.interface11(6559);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_player_ksy;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        GridLayoutManager gridLayoutManager;
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.PK, this.PL);
        this.toolbar.setTitleTextColor(ContextCompat.getColor(this, R.color.white));
        setSupportActionBar(this.toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_white);
        getSupportActionBar().setElevation(ViewUtil.dpToPx(4));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        this.rvEpisode.setNestedScrollingEnabled(false);
        if (CApplication.nowPlayListParcel.getEpisodeListPlay().isEmpty()) {
            this.rvEpisode.setVisibility(View.GONE);
        } else {
            this.rvEpisode.setVisibility(View.VISIBLE);
            if (CApplication.nowPlayListParcel.getVideoTypeInt() == 3) {
                gridLayoutManager = new GridLayoutManager(this.Fe, 2);
            } else {
                gridLayoutManager = new GridLayoutManager(this.Fe, 4);
            }
            this.rvEpisode.addItemDecoration(new GridSpanDecoration(ViewUtil.dpToPx(15)));
            this.rvEpisode.setNestedScrollingEnabled(false);
            this.rvEpisode.setLayoutManager(gridLayoutManager);
            EpisodeAdapter episodeAdapter = new EpisodeAdapter(this.Fe, CApplication.nowPlayListParcel.getEpisodeListPlay(), true);
            episodeAdapter.Dc = new EpisodeAdapter.OnItemClickListener() { // from class: me.tvspark.view.activity.KSYPlayerActivity.1
                @Override // me.tvspark.adapter.EpisodeAdapter.OnItemClickListener
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i) {
                    KSYPlayerActivity.this.PP = i;
                    if (!KSYPlayerActivity.this.PK.equals(episodeParcel.getLink()) || KSYPlayerActivity.this.PQ) {
                        KSYPlayerActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this);
                        ((PlayerContract.Presenter) KSYPlayerActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PN, KSYPlayerActivity.this.videoTitle, episodeParcel.getLink(), KSYPlayerActivity.this.detailUrl, episodeParcel.getCount(), KSYPlayerActivity.this.isCanIframe, 7, 2);
                    }
                }
            };
            this.OO = episodeAdapter;
            this.rvEpisode.setAdapter(this.OO);
        }
        if (this.Nj) {
            this.rvEpisode.setVisibility(View.GONE);
        }
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.MX = new AdViewBanner(this);
        AdViewBanner adViewBanner = this.MX;
        adViewBanner.Li = "1106432147";
        adViewBanner.Lj = "6090456532505555";
        adViewBanner.ek();
        this.flytBanner.addView(this.MX);
        this.myJzvdStd.setCallBack(new AnonymousClass2());
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.PK, this.PM, this.PL);
    }

    /* renamed from: me.tvspark.view.activity.KSYPlayerActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements MyJzvdStd.CallBack {
        AnonymousClass2() {
        }

        @Override // me.tvspark.utils.wrapper.MyJzvdStd.CallBack
        public final void Illlllllllllll() {
            KSYPlayerActivity.this.PQ = true;
            KSYPlayerActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this);
        }

        @Override // me.tvspark.utils.wrapper.MyJzvdStd.CallBack
        public final void Kkkkkkkkkkkkkkkkkkkkkkkkk() {
            if (KSYPlayerActivity.this.Nj) {
                return;
            }
            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PK, new CountCallback() { // from class: me.tvspark.view.activity.KSYPlayerActivity.2.1
                @Override // org.litepal.crud.callback.CountCallback
                public void onFinish(int i) {
                    if (i != 0) {
                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PK, new FindCallback<VideoPlayPosData>() { // from class: me.tvspark.view.activity.KSYPlayerActivity.2.1.1
                            @Override // org.litepal.crud.callback.FindCallback
                            public /* synthetic */ void onFinish(VideoPlayPosData videoPlayPosData) {
                                VideoPlayPosData videoPlayPosData2 = videoPlayPosData;
                                if (videoPlayPosData2 != null) {
                                    long quitTime = videoPlayPosData2.getQuitTime();
                                    if (quitTime != 0) {
                                        KSYPlayerActivity.this.myJzvdStd.IIlllllll = quitTime;
                                    }
                                }
                            }
                        });
                    } else {
                        new VideoPlayPosData(KSYPlayerActivity.this.PK, KSYPlayerActivity.this.PL, KSYPlayerActivity.this.videoTitle, KSYPlayerActivity.this.PM, 0L).saveAsync().listen(null);
                    }
                }
            });
        }

        @Override // me.tvspark.utils.wrapper.MyJzvdStd.CallBack
        public final void Kkkkkkkkkkkkkkkkkkkkkk() {
            KSYPlayerActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this);
        }

        @Override // me.tvspark.utils.wrapper.MyJzvdStd.CallBack
        public final void en() {
            if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.Fe) && !TextUtils.isEmpty(KSYPlayerActivity.this.PN)) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.Fe, KSYPlayerActivity.this.PL, KSYPlayerActivity.this.videoTitle, KSYPlayerActivity.this.PM, KSYPlayerActivity.this.PN, KSYPlayerActivity.this.detailUrl, KSYPlayerActivity.this.PK, KSYPlayerActivity.this.isCanIframe, KSYPlayerActivity.this.Nj);
            } else {
                ActivityJump.Wwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.Fe, KSYPlayerActivity.this.PL);
            }
            KSYPlayerActivity.this.finish();
        }

        @Override // me.tvspark.utils.wrapper.MyJzvdStd.CallBack
        public final void Kkkkkkkkkkkkkkkkkkkk() {
            if (KSYPlayerActivity.this.Nj) {
                return;
            }
            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PK, new CountCallback() { // from class: me.tvspark.view.activity.KSYPlayerActivity.2.2
                @Override // org.litepal.crud.callback.CountCallback
                public void onFinish(int i) {
                    if (i != 0) {
                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PK, KSYPlayerActivity.this.PL, 0L);
                    } else {
                        new VideoPlayPosData(KSYPlayerActivity.this.PK, KSYPlayerActivity.this.PL, KSYPlayerActivity.this.videoTitle, KSYPlayerActivity.this.PM, 0L).saveAsync().listen(null);
                    }
                }
            });
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, final String str, final String str2, String str3) {
        getWindow().addFlags(128);
        this.myJzvdStd.setKeepScreenOn(true);
        if (!z && !this.Nj) {
            if (this.PP != -1) {
                if (this.OO != null) {
                    this.OO.Kkkkkkkkkkkkkkkkk(this.PP);
                }
                EventBus.fg().Wwww(new VideoPlayEvent(this.detailUrl, str2, str, this.PP));
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.detailUrl, new CountCallback() { // from class: me.tvspark.view.activity.KSYPlayerActivity.4
                    @Override // org.litepal.crud.callback.CountCallback
                    public void onFinish(int i) {
                        if (i != 0) {
                            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.detailUrl, str2, str, System.currentTimeMillis());
                        }
                    }
                });
            }
        } else if (this.OO != null) {
            this.OO.Wwwwwwww(str2);
        }
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, str, str2, str3);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (Jzvd.Wwwwwwww()) {
            return;
        }
        super.onBackPressed();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, String str2, String str3) {
        this.PM = str2;
        this.PK = str;
        this.PL = str3;
        TextView textView = this.tvTitle;
        textView.setText(this.videoTitle + " - " + this.PM);
        getSupportActionBar().setTitle(this.PM);
        if (z) {
            MyJzvdStd myJzvdStd = this.myJzvdStd;
            String str4 = this.PL;
            myJzvdStd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str4, this.videoTitle + " - " + this.PM);
        } else {
            MyJzvdStd myJzvdStd2 = this.myJzvdStd;
            String str5 = this.PL;
            myJzvdStd2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str5, this.videoTitle + " - " + this.PM);
        }
        this.myJzvdStd.Wwww();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            this.toolbar.setVisibility(View.GONE);
            this.llytOperate.setVisibility(View.GONE);
            this.flytBanner.setVisibility(View.GONE);
        } else if (configuration.orientation == 1) {
            this.toolbar.setVisibility(View.VISIBLE);
            this.llytOperate.setVisibility(View.VISIBLE);
            this.flytBanner.setVisibility(View.VISIBLE);
        }
        getWindow().addFlags(128);
        this.myJzvdStd.setKeepScreenOn(true);
    }

    @OnClick({R.id.llyt_parse, R.id.llyt_airplay, R.id.llyt_pcplay, R.id.llyt_third_player})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.llyt_airplay) {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.videoTitle, this.PK, this.detailUrl, this.PM, this.isCanIframe, 1, 2);
        } else if (id == R.id.llyt_parse) {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.videoTitle, this.PK, this.detailUrl, this.PM, this.isCanIframe, -1, 2);
        } else if (id == R.id.llyt_pcplay) {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.videoTitle, this.PK, this.detailUrl, this.PM, this.isCanIframe, 3, 2);
        } else if (id != R.id.llyt_third_player) {
        } else {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.videoTitle, this.PK, this.detailUrl, this.PM, this.isCanIframe, 2, 2);
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dP() {
        this.PQ = false;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().addFlags(128);
        this.myJzvdStd.setKeepScreenOn(true);
        this.myJzvdStd.em();
        try {
            Jzvd.Wwwwww();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getWindow().clearFlags(128);
        this.myJzvdStd.setKeepScreenOn(false);
        try {
            Jzvd.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            Jzvd.Wwwww();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Jzvd.Wwwwwwwww();
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dM() {
        try {
            if (JZMediaManager.isPlaying()) {
                this.PO = true;
                Jzvd.Wwwww();
            }
        } catch (Exception unused) {
            Jzvd.Wwwww();
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dN() {
        if (this.PO) {
            Jzvd.Wwwwww();
            this.PO = false;
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, int i, String str3) {
        if (i == 7) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, str, str2, str3);
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dO() {
        Toast.makeText(this.Fe, (int) R.string.parse_error, 1).show();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_player, menu);
        menu.findItem(R.id.action_webview).setVisible(this.Nj);
        menu.findItem(R.id.action_refresh).setVisible(false);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_webview && this.Nj) {
            if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe)) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.PK);
            } else {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.PK, true);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final /* synthetic */ PlayerContract.Presenter cQ() {
        return new PlayerPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity kSYPlayerActivity) {
        if (kSYPlayerActivity.Nj) {
            return;
        }
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(kSYPlayerActivity.PK, new CountCallback() { // from class: me.tvspark.view.activity.KSYPlayerActivity.3
            @Override // org.litepal.crud.callback.CountCallback
            public void onFinish(int i) {
                long j;
                try {
                    j = JZMediaManager.Wwwwwwwwwwwwwwwww();
                } catch (Exception e) {
                    e.printStackTrace();
                    j = 0;
                }
                if (j != 0) {
                    if (i != 0) {
                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KSYPlayerActivity.this.PK, KSYPlayerActivity.this.PL, j);
                    } else {
                        new VideoPlayPosData(KSYPlayerActivity.this.PK, KSYPlayerActivity.this.PL, KSYPlayerActivity.this.videoTitle, KSYPlayerActivity.this.PM, j).saveAsync().listen(null);
                    }
                }
            }
        });
    }
}
