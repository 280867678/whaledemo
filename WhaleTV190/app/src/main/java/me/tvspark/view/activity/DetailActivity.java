package me.tvspark.view.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.widget.NestedScrollView;
import androidx.appcompat.app.AlertDialog;
import  androidx.recyclerview.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import com.getbase.floatingactionbutton.FloatingActionButton;
import com.getbase.floatingactionbutton.FloatingActionsMenu;
import com.stub.StubApp;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.sonic.sdk.SonicSession;
import java.util.Collections;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.ChanelAdapter;
import me.tvspark.adapter.EpisodeAdapter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.bean.VideoDetailParcel;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.event.VideoPlayEvent;
import me.tvspark.data.sql.VideoHistoryData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.DetailPresenterImpl;
import me.tvspark.presenter.contract.DetailContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.utils.wrapper.AppBarStateChangeListener;
import me.tvspark.utils.wrapper.ExpandableTextView;
import me.tvspark.utils.wrapper.dialog.DialogVideoDownload;
import me.tvspark.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.litepal.crud.callback.CountCallback;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class DetailActivity extends BaseActivity<DetailContract.Presenter> implements DetailContract.View {
    private AdViewBanner MX;
    private ChanelAdapter OM;
    private EpisodeAdapter OO;
    private VideoDetailParcel OP;
    private TextView[] OQ;
    private String OR;
    private String OS;
    private boolean OT;
    @BindView(R.id.app_bar)
    AppBarLayout appBarLayout;
    private String baseUrl;
    @BindView(R.id.collapsing_toolbar)
    CollapsingToolbarLayout collapsingToolbar;
    private String detailUrl = "http://m.baiyug.cn/?m=vod-play-id-73524-src-1-num-1.html";
    @BindView(R.id.fab_douban)
    FloatingActionButton fabDouban;
    @BindView(R.id.fab_down)
    FloatingActionButton fabDown;
    @BindView(R.id.fab_layout)
    FloatingActionsMenu fabLayout;
    @BindView(R.id.fab_search)
    FloatingActionButton fabSearch;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    @BindView(R.id.iv_cover_bg)
    ImageView ivCovetBg;
    @BindView(R.id.iv_poster)
    ImageView ivPoster;
    @BindView(R.id.llyt_play_type_info)
    LinearLayout llytPlayTypeInfo;
    @BindView(R.id.llyt_sequence)
    LinearLayout llytSequence;
    @BindView(R.id.rv_chanel)
    RecyclerView rvChanel;
    @BindView(R.id.rv_episode)
    RecyclerView rvEpisode;
    @BindView(R.id.scroll)
    NestedScrollView scrollView;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_1)
    TextView tv1;
    @BindView(R.id.tv_2)
    TextView tv2;
    @BindView(R.id.tv_3)
    TextView tv3;
    @BindView(R.id.tv_4)
    TextView tv4;
    @BindView(R.id.tv_5)
    TextView tv5;
    @BindView(R.id.expand_text_view)
    ExpandableTextView tvDesc;
    @BindView(R.id.tv_last_episode)
    TextView tvLastEpisode;
    @BindView(R.id.tv_no_desc)
    TextView tvNoDesc;
    @BindView(R.id.tv_play_type)
    TextView tvPlayType;
    @BindView(R.id.tv_sequence)
    TextView tvSequence;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    private int videoTypeInt;

    static {
        StubApp.interface11(6520);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_detail;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    /* renamed from: me.tvspark.view.activity.DetailActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 extends AppBarStateChangeListener {
        AnonymousClass1() {
        }

        @Override // me.tvspark.utils.wrapper.AppBarStateChangeListener
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppBarStateChangeListener.State state) {
            if (state == AppBarStateChangeListener.State.EXPANDED) {
                DetailActivity.this.getSupportActionBar().setTitle("详情");
            } else if (state != AppBarStateChangeListener.State.COLLAPSED || TextUtils.isEmpty(DetailActivity.this.OR)) {
            } else {
                DetailActivity.this.getSupportActionBar().setTitle(DetailActivity.this.OR);
            }
        }
    }

    /* renamed from: me.tvspark.view.activity.DetailActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements ChanelAdapter.OnItemClickListener {
        AnonymousClass2() {
        }

        @Override // me.tvspark.adapter.ChanelAdapter.OnItemClickListener
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list) {
            DetailActivity.this.OO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list);
        }
    }

    /* renamed from: me.tvspark.view.activity.DetailActivity$4  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass4 implements EpisodeAdapter.OnItemClickListener {
        AnonymousClass4() {
        }

        @Override // me.tvspark.adapter.EpisodeAdapter.OnItemClickListener
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final EpisodeParcel episodeParcel, final List<EpisodeParcel> list, int i) {
            if (DetailActivity.this.cK()) {
                return;
            }
            if (!SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JV, true)) {
                ((DetailContract.Presenter) DetailActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, DetailActivity.this.OR, DetailActivity.this.videoTypeInt, DetailActivity.this.OS, DetailActivity.this.OP.getDesc(), episodeParcel.getCount(), episodeParcel.getLink());
                return;
            }
            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JV, Boolean.FALSE);
            new AlertDialog.Builder(DetailActivity.this.Fe).setTitle("播放").setMessage(R.string.long_click_episode).setPositiveButton("了解", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.DetailActivity.4.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                    ((DetailContract.Presenter) DetailActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, DetailActivity.this.OR, DetailActivity.this.videoTypeInt, DetailActivity.this.OS, DetailActivity.this.OP.getDesc(), episodeParcel.getCount(), episodeParcel.getLink());
                }
            }).create().show();
        }
    }

    /* renamed from: me.tvspark.view.activity.DetailActivity$3  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass3 implements EpisodeAdapter.OnItemLongClickListener {
        AnonymousClass3() {
        }

        @Override // me.tvspark.adapter.EpisodeAdapter.OnItemLongClickListener
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel) {
            ((DetailContract.Presenter) DetailActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailActivity.this.OR, DetailActivity.this.videoTypeInt, DetailActivity.this.OS, DetailActivity.this.OP.getDesc(), episodeParcel.getCount(), episodeParcel.getLink());
        }
    }

    /* renamed from: me.tvspark.view.activity.DetailActivity$5  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass5 implements NestedScrollView.OnScrollChangeListener {
        AnonymousClass5() {
        }

        @Override // android.support.v4.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            if (i2 == 0) {
                DetailActivity.this.fabLayout.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).start();
            } else if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                DetailActivity.this.fabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
                DetailActivity.this.fabLayout.animate().translationY(DetailActivity.this.fabLayout.getHeight() + ((CoordinatorLayout.LayoutParams) DetailActivity.this.fabLayout.getLayoutParams()).bottomMargin).setInterpolator(new LinearInterpolator()).start();
            }
        }
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.detailUrl, new FindCallback<VideoHistoryData>() { // from class: me.tvspark.view.activity.DetailActivity.6
            @Override // org.litepal.crud.callback.FindCallback
            public /* synthetic */ void onFinish(VideoHistoryData videoHistoryData) {
                VideoHistoryData videoHistoryData2 = videoHistoryData;
                if (videoHistoryData2 != null) {
                    String lastEpisode = videoHistoryData2.getLastEpisode();
                    if (TextUtils.isEmpty(lastEpisode)) {
                        DetailActivity.this.tvLastEpisode.setText("上次看到：无");
                    } else {
                        DetailActivity.this.tvLastEpisode.setText("上次看到：".concat(String.valueOf(lastEpisode)));
                    }
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPlayVideo(VideoPlayEvent videoPlayEvent) {
        int position = videoPlayEvent.getPosition();
        if (!videoPlayEvent.getDetailUrl().equals(this.detailUrl) || this.OO == null || this.OO.getItemCount() <= position) {
            return;
        }
        this.OO.Kkkkkkkkkkkkkkkkk(position);
    }

    @OnClick({R.id.llyt_play_type_info, R.id.tv_play_type, R.id.fab_down, R.id.fab_search, R.id.fab_douban, R.id.llyt_sequence})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.fab_douban /* 2131230823 */:
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwww(this.Fe, this.OR);
                this.fabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
                return;
            case R.id.fab_down /* 2131230824 */:
                if (this.OP != null && this.OP.getDownloadList() != null && !this.OP.getDownloadList().isEmpty()) {
                    DialogVideoDownload dialogVideoDownload = new DialogVideoDownload(this.Fe, this.OP.getDownloadList());
                    if (!dialogVideoDownload.MI.isShowing()) {
                        dialogVideoDownload.MI.setCanceledOnTouchOutside(true);
                        dialogVideoDownload.MI.setCancelable(true);
                        dialogVideoDownload.MI.show();
                        Window window = dialogVideoDownload.MI.getWindow();
                        window.setWindowAnimations(R.style.BotomInOutDialogStyle);
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.gravity = 80;
                        attributes.width = -1;
                        window.setAttributes(attributes);
                        window.setContentView(dialogVideoDownload.MH);
                    }
                } else {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.OR, false, true);
                }
                this.fabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
                return;
            case R.id.fab_search /* 2131230828 */:
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.OR, false, false);
                this.fabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
                return;
            case R.id.llyt_play_type_info /* 2131230936 */:
                AlertDialog.Builder builder = new AlertDialog.Builder(this.Fe);
                builder.setTitle("播放模式说明");
                builder.setMessage(R.string.play_type);
                builder.setCancelable(true);
                builder.create().show();
                return;
            case R.id.llyt_sequence /* 2131230941 */:
                EpisodeAdapter episodeAdapter = this.OO;
                Collections.reverse(episodeAdapter.CS);
                if (episodeAdapter.CJ < episodeAdapter.CS.size()) {
                    episodeAdapter.Df = episodeAdapter.CS.get(episodeAdapter.CJ);
                }
                episodeAdapter.notifyDataSetChanged();
                this.OM.cE();
                if (this.tvSequence.getText().toString().equals("倒序")) {
                    this.tvSequence.setText("正序");
                    return;
                } else {
                    this.tvSequence.setText("倒序");
                    return;
                }
            case R.id.tv_play_type /* 2131231140 */:
                AlertDialog.Builder builder2 = new AlertDialog.Builder(this.Fe);
                builder2.setTitle("选择默认播放模式");
                String str = "复制播放链接";
                String str2 = "使用投屏播放";
                String str3 = "QQ浏览器播放";
                String str4 = "UC浏览器播放";
                String str5 = "电脑浏览器播放";
                String str6 = "极速播放器 (X5)";
                String str7 = "倍速播放器 (KSY)";
                String str8 = "手机第三方播放器";
                int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 0);
                if (!this.OT && Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 0) {
                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 4);
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 4;
                }
                switch (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                    case -1:
                        str = "复制播放链接      √";
                        break;
                    case 0:
                        str6 = "极速播放器 (X5)      √";
                        break;
                    case 1:
                        str2 = "使用投屏播放      √";
                        break;
                    case 2:
                        str8 = "手机第三方播放器      √";
                        break;
                    case 3:
                        str5 = "电脑浏览器播放      √";
                        break;
                    case 4:
                    default:
                        str7 = "倍速播放器 (KSY)      √";
                        break;
                    case 5:
                        str3 = "QQ浏览器播放      √";
                        break;
                    case 6:
                        str4 = "UC浏览器播放      √";
                        break;
                }
                builder2.setItems(new String[]{str, str2, str3, str4, str5, str6, str7, str8}, new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.DetailActivity.7
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        switch (i) {
                            case 0:
                                DetailActivity.this.tvPlayType.setText("复制播放链接");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, -1);
                                return;
                            case 1:
                                DetailActivity.this.tvPlayType.setText("使用投屏播放");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 1);
                                return;
                            case 2:
                                if (!AppUtils.Wwwwwwwwwwwwwwww(DetailActivity.this.Fe, TbsConfig.APP_QB)) {
                                    Toast.makeText(DetailActivity.this.Fe, "请先安装手机QQ浏览器", 1).show();
                                    return;
                                }
                                DetailActivity.this.tvPlayType.setText("QQ浏览器播放");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 5);
                                return;
                            case 3:
                                if (!AppUtils.Wwwwwwwwwwwwwwww(DetailActivity.this.Fe, "com.UCMobile")) {
                                    Toast.makeText(DetailActivity.this.Fe, "请先安装手机UC浏览器", 1).show();
                                    return;
                                }
                                DetailActivity.this.tvPlayType.setText("UC浏览器播放");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 6);
                                return;
                            case 4:
                                DetailActivity.this.tvPlayType.setText("电脑浏览器播放");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 3);
                                return;
                            case 5:
                                if (DetailActivity.this.OT) {
                                    DetailActivity.this.tvPlayType.setText("极速播放器 (X5)");
                                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 0);
                                    return;
                                }
                                DetailActivity.this.tvPlayType.setText("倍速播放器 (KSY)");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 4);
                                Toast.makeText(DetailActivity.this.Fe, DetailActivity.this.getString(R.string.x5_failure), 1).show();
                                return;
                            case 6:
                                DetailActivity.this.tvPlayType.setText("倍速播放器 (KSY)");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 4);
                                return;
                            case 7:
                                DetailActivity.this.tvPlayType.setText("第三方播放器");
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JL, 2);
                                return;
                            default:
                                return;
                        }
                    }
                });
                builder2.setCancelable(true);
                builder2.create().show();
                return;
            default:
                return;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.fabLayout.kF) {
            super.onBackPressed();
        } else {
            this.fabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(final Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detail, menu);
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.detailUrl, new CountCallback() { // from class: me.tvspark.view.activity.DetailActivity.8
            @Override // org.litepal.crud.callback.CountCallback
            public void onFinish(int i) {
                if (i != 0) {
                    menu.findItem(R.id.action_collect).setIcon(R.drawable.ic_collected);
                } else {
                    menu.findItem(R.id.action_collect).setIcon(R.drawable.ic_collected_no);
                }
            }
        });
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(final MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId != R.id.action_collect) {
            if (itemId == R.id.action_report) {
                String str = "00";
                String str2 = "##";
                if (this.OO != null) {
                    str = this.OO.cF().getCount();
                    str2 = this.OO.cF().getLink();
                }
                ((DetailContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.OR, this.detailUrl, str, str2);
            }
        } else if (this.OP == null) {
            Toast.makeText(this.Fe, "获取失败", 0).show();
        } else {
            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.detailUrl, new CountCallback() { // from class: me.tvspark.view.activity.DetailActivity.9
                @Override // org.litepal.crud.callback.CountCallback
                public void onFinish(int i) {
                    if (i != 0) {
                        LitePalUtils.Kk(DetailActivity.this.detailUrl);
                        menuItem.setIcon(R.drawable.ic_collected_no);
                        return;
                    }
                    ((DetailContract.Presenter) DetailActivity.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailActivity.this.OR, DetailActivity.this.OS, DetailActivity.this.OP.getDesc(), DetailActivity.this.detailUrl, DetailActivity.this.videoTypeInt);
                    menuItem.setIcon(R.drawable.ic_collected);
                }
            });
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // me.tvspark.presenter.contract.DetailContract.View
    public final void dE() {
        Wwwwwwwwwwwwwwwwwwwwwwww(true);
    }

    @Override // me.tvspark.presenter.contract.DetailContract.View
    public final void dF() {
        Wwwwwwwwwwwwwwwwwwwwwwww(false);
        Toast.makeText(this.Fe, "请求失败", 0).show();
    }

    @Override // me.tvspark.presenter.contract.DetailContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDetailParcel videoDetailParcel) {
        Wwwwwwwwwwwwwwwwwwwwwwww(false);
        if (videoDetailParcel == null) {
            return;
        }
        if (TextUtils.isEmpty(this.baseUrl)) {
            this.baseUrl = WebSourceManager.dh().getWebSourceBaseUrl();
        }
        this.OP = videoDetailParcel;
        for (int i = 0; i < this.OP.getTvsList().size(); i++) {
            if (i < this.OQ.length) {
                this.OQ[i].setText(this.OP.getTvsList().get(i));
            }
        }
        if (!TextUtils.isEmpty(this.OP.getTitle())) {
            this.OR = this.OP.getTitle();
            this.tvTitle.setText(this.OR);
        }
        if (TextUtils.isEmpty(this.OP.getDesc()) || this.OP.getDesc().length() < 5) {
            this.tvDesc.setText("");
            this.tvDesc.setVisibility(View.GONE);
            this.tvNoDesc.setVisibility(View.VISIBLE);
        } else {
            this.tvDesc.setText(this.OP.getDesc());
            this.tvDesc.setVisibility(View.VISIBLE);
            this.tvNoDesc.setVisibility(View.GONE);
        }
        if (!this.OP.getChanelList().isEmpty()) {
            this.OO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.OP.getChanelList().get(0).getEpisodeList());
            ChanelAdapter chanelAdapter = this.OM;
            List<ChanelParcel> chanelList = this.OP.getChanelList();
            if (chanelList != null && !chanelList.isEmpty()) {
                chanelAdapter.CS.clear();
                chanelAdapter.CS.addAll(chanelList);
                chanelAdapter.notifyDataSetChanged();
            }
        }
        this.fabLayout.setVisibility(View.VISIBLE);
        if (!TextUtils.isEmpty(this.OP.getCoverUrl()) && this.OP.getCoverUrl().startsWith(SonicSession.OFFLINE_MODE_HTTP) && !this.OP.getCoverUrl().equals(this.OS)) {
            this.OS = this.OP.getCoverUrl();
        }
        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.OS, this.ivPoster, WebSourceManager.dh().getImgReferer());
        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, this.OS, this.ivCovetBg, WebSourceManager.dh().getImgReferer());
        if (this.MX != null) {
            this.flytBanner.removeAllViews();
            this.flytBanner.addView(this.MX);
        }
    }

    @Override // me.tvspark.presenter.contract.DetailContract.View
    public final void dG() {
        cR();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_SEASON)) {
            if (reqWebSourceEvent.isSuccess) {
                ((DetailContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwww(this.baseUrl, this.detailUrl);
            } else {
                dF();
            }
        }
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final /* synthetic */ DetailContract.Presenter cQ() {
        return new DetailPresenterImpl();
    }
}
