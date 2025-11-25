package me.tvspark.view.activity;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import com.qq.e.ads.interstitial.AbstractInterstitialADListener;
import com.qq.e.ads.interstitial.InterstitialAD;
import com.qq.e.comm.util.AdError;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.sdk.WebView;
import com.tencent.sonic.sdk.SonicSession;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.EpisodeAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseWebActivity;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.event.VideoPlayEvent;
import me.tvspark.presenter.PlayerPresenterImpl;
import me.tvspark.presenter.contract.PlayerContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.FileUtil;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.R;
import org.greenrobot.eventbus.EventBus;
import org.litepal.crud.callback.CountCallback;

/* loaded from: classes.dex */
public class X5PlayerActivity extends BaseWebActivity<PlayerContract.Presenter> implements PlayerContract.View {
    private AdViewBanner MX;
    private boolean Nj;
    private EpisodeAdapter OO;
    private String PK;
    private String PM;
    private String PN;
    private int PP = -1;
    private String QL;
    private InterstitialAD QM;
    private String detailUrl;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    private boolean isCanIframe;
    @BindView(R.id.llyt_airplay)
    LinearLayout llytAirplay;
    @BindView(R.id.llyt_content)
    LinearLayout llytContent;
    @BindView(R.id.llyt_third_player)
    LinearLayout llytThirdPlayer;
    @BindView(R.id.webView)
    WebView mWebView;
    @BindView(R.id.pbar)
    ProgressBar pbar;
    @BindView(R.id.rlyt_operate)
    RelativeLayout rlytOperate;
    @BindView(R.id.rv_episode)
    RecyclerView rvEpisode;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    private String videoTitle;

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_player_x5;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dP() {
    }

    @Override // me.tvspark.common.view.BaseWebActivity, me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        GridLayoutManager gridLayoutManager;
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        getWindow().setFormat(-3);
        this.QL = getIntent().getStringExtra("key_string");
        this.videoTitle = getIntent().getStringExtra("key_string_one");
        this.PM = getIntent().getStringExtra("key_string_two");
        this.PN = getIntent().getStringExtra("key_string_three");
        this.detailUrl = getIntent().getStringExtra("key_string_4");
        this.PK = getIntent().getStringExtra("key_string_5");
        this.isCanIframe = getIntent().getBooleanExtra("key_boolean", true);
        this.Nj = getIntent().getBooleanExtra("key_boolean_one", false);
        if (this.QL.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.PK, this.QL);
        }
        this.toolbar.setTitleTextColor(ContextCompat.getColor(this.Fe, R.color.white));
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
            episodeAdapter.Dc = new EpisodeAdapter.OnItemClickListener() { // from class: me.tvspark.view.activity.X5PlayerActivity.1
                @Override // me.tvspark.adapter.EpisodeAdapter.OnItemClickListener
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i) {
                    X5PlayerActivity.this.PP = i;
                    if (X5PlayerActivity.this.PK.equals(episodeParcel.getLink())) {
                        return;
                    }
                    ((PlayerContract.Presenter) X5PlayerActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(X5PlayerActivity.this.PN, X5PlayerActivity.this.videoTitle, episodeParcel.getLink(), X5PlayerActivity.this.detailUrl, episodeParcel.getCount(), X5PlayerActivity.this.isCanIframe, 7, CApplication.nowPlayListParcel.getSnifferType());
                }
            };
            this.OO = episodeAdapter;
            this.rvEpisode.setAdapter(this.OO);
        }
        if (this.Nj) {
            this.rvEpisode.setVisibility(View.GONE);
        }
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.MX = new AdViewBanner(this.Fe);
        AdViewBanner adViewBanner = this.MX;
        adViewBanner.Li = "1106432147";
        adViewBanner.Lj = "6090456532505555";
        adViewBanner.ek();
        this.flytBanner.addView(this.MX);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.PK, this.PM, this.QL);
        if (this.QM == null) {
            this.QM = new InterstitialAD(this, "1106432147", "5000159562409536");
        }
        this.QM.setADListener(new AbstractInterstitialADListener() { // from class: me.tvspark.view.activity.X5PlayerActivity.3
            @Override // com.qq.e.ads.interstitial.InterstitialADListener
            public void onADReceive() {
                X5PlayerActivity.this.QM.show();
            }

            @Override // com.qq.e.ads.interstitial.InterstitialADListener
            public void onNoAD(AdError adError) {
                String.format("LoadInterstitialAd Fail, error code: %d, error msg: %s", Integer.valueOf(adError.getErrorCode()), adError.getErrorMsg());
            }
        });
        this.QM.loadAD();
    }

    @OnClick({R.id.llyt_airplay, R.id.llyt_third_player, R.id.llyt_parse, R.id.llyt_pcplay})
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, String str2, String str3) {
        this.PM = str2;
        this.PK = str;
        if (str3.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
            String str4 = new String(FileUtil.Kkkkkkk("video_play.html"));
            this.QL = str4.replace("#title#", this.videoTitle + "-" + this.PM).replace("#url#", str3);
        } else {
            this.QL = str3;
        }
        TextView textView = this.tvTitle;
        textView.setText(this.videoTitle + " - " + this.PM);
        getSupportActionBar().setTitle(this.PM);
        if (z) {
            if (this.OO != null) {
                this.OO.Wwwwwwww(this.PM);
            }
        } else {
            if (this.OO != null) {
                this.OO.Kkkkkkkkkkkkkkkkk(this.PP);
            }
            if (!this.Nj) {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.detailUrl, new CountCallback() { // from class: me.tvspark.view.activity.X5PlayerActivity.2
                    @Override // org.litepal.crud.callback.CountCallback
                    public void onFinish(int i) {
                        if (i != 0) {
                            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(X5PlayerActivity.this.detailUrl, X5PlayerActivity.this.PM, X5PlayerActivity.this.PK, System.currentTimeMillis());
                        }
                    }
                });
                EventBus.fg().Wwww(new VideoPlayEvent(this.detailUrl, this.PM, this.PK, this.PP));
            }
        }
        stopLoading();
        Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.QL);
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final WebView cS() {
        return this.mWebView;
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webView);
        IX5WebViewExtension x5WebViewExtension = webView.getX5WebViewExtension();
        if (x5WebViewExtension != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("DefaultVideoScreen", 1);
            x5WebViewExtension.invokeMiscMethod("setVideoParams", bundle);
        }
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebView webView) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(webView);
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: me.tvspark.view.activity.X5PlayerActivity.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void Kkkkkkkkkkkkkkk(int i) {
        if (i > 60) {
            this.pbar.setVisibility(View.GONE);
        }
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final String cT() {
        return this.videoTitle + "-" + this.PM;
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cU() {
        this.pbar.setVisibility(View.VISIBLE);
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cV() {
        this.pbar.setVisibility(View.GONE);
        Wwwwwwwwwwwwwwwwwwwwwwww(false);
    }

    @Override // me.tvspark.common.view.BaseWebActivity
    public final void cW() {
        this.pbar.setVisibility(View.GONE);
        Wwwwwwwwwwwwwwwwwwwwwwww(false);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_player, menu);
        menu.findItem(R.id.action_webview).setVisible(this.Nj);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_refresh) {
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, this.PK, "");
            ((PlayerContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.PN, this.videoTitle, this.PK, this.detailUrl, this.PM, this.isCanIframe, 7, 2);
        } else if (itemId == R.id.action_webview && this.Nj) {
            if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe)) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.PK);
            } else {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.PK, true);
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dM() {
        try {
            this.mWebView.getX5WebViewExtension().deactive();
        } catch (Exception e) {
            e.printStackTrace();
            this.mWebView.onPause();
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.View
    public final void dN() {
        try {
            this.mWebView.getX5WebViewExtension().active();
        } catch (Exception e) {
            e.printStackTrace();
            this.mWebView.onResume();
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

    @Override // me.tvspark.common.view.BaseActivity
    public final /* synthetic */ IPresenter cQ() {
        return new PlayerPresenterImpl();
    }
}
