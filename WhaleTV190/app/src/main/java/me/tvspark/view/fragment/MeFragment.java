package me.tvspark.view.fragment;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.design.widget.AppBarLayout;
import android.support.v4.app.NotificationCompat;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import me.tvspark.CApplication;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.ConfPresenterImpl;
import me.tvspark.presenter.contract.ConfContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.ToastUtils;
import me.tvspark.utils.wrapper.dialog.DialogLines;
import me.tvspark.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class MeFragment extends BaseFragment<ConfContract.Presenter> implements ConfContract.View {
    private Handler RS = new Handler() { // from class: me.tvspark.view.fragment.MeFragment.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 400) {
                MeFragment.Wwwwwwwwwwwwwwwwwwwwwwww(MeFragment.this);
            }
            super.handleMessage(message);
        }
    };
    @BindView(R.id.app_bar)
    AppBarLayout appBar;
    @BindView(R.id.llyt_about)
    LinearLayout llytAbout;
    @BindView(R.id.llyt_app_rec)
    LinearLayout llytAppRec;
    @BindView(R.id.llyt_collect)
    LinearLayout llytCollect;
    @BindView(R.id.llyt_debug)
    LinearLayout llytDebug;
    @BindView(R.id.llyt_history)
    LinearLayout llytHistory;
    @BindView(R.id.llyt_notice)
    LinearLayout llytNotice;
    @BindView(R.id.llyt_share)
    LinearLayout llytShare;
    @BindView(R.id.llyt_source_change)
    LinearLayout llytSourceChange;
    @BindView(R.id.llyt_update)
    LinearLayout llytUpdate;
    @BindView(R.id.tv_source_change)
    TextView tvSourceChange;
    @BindView(R.id.tv_version)
    TextView tvVersion;
    @BindView(R.id.tv_x5)
    TextView tvX5;

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_me;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        TextView textView = this.tvVersion;
        textView.setText("v" + AppUtils.dR());
        if (AppUtils.dS()) {
            this.llytDebug.setVisibility(View.VISIBLE);
        } else {
            this.llytDebug.setVisibility(View.GONE);
        }
        if (WebSourceManager.dg() != null) {
            this.tvSourceChange.setText(WebSourceManager.dg().getWebSourceSiteName());
        }
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe)) {
            this.tvX5.setText("已加载");
        } else {
            this.tvX5.setText("手动初始化");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        this.tvSourceChange.setText(changeBaseUrlEvent.webSourceSiteName);
    }

    @OnClick({R.id.llyt_clear_source, R.id.llyt_edit_source, R.id.llyt_email, R.id.llyt_notice, R.id.llyt_x5, R.id.llyt_app_rec, R.id.llyt_source_change, R.id.llyt_collect, R.id.llyt_history, R.id.llyt_update, R.id.llyt_share, R.id.llyt_about})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.llyt_about /* 2131230914 */:
                ActivityJump.O00000(this.Fe);
                return;
            case R.id.llyt_app_rec /* 2131230918 */:
                ActivityJump.O0000000(this.Fe);
                return;
            case R.id.llyt_clear_source /* 2131230921 */:
                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, "");
                LitePalUtils.eb();
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, "清除完成，重启生效");
                return;
            case R.id.llyt_collect /* 2131230922 */:
                ActivityJump.O000000000(this.Fe);
                return;
            case R.id.llyt_edit_source /* 2131230925 */:
                ActivityJump.O0000000000(this.Fe);
                return;
            case R.id.llyt_email /* 2131230926 */:
                ActivityJump.O000000(this.Fe);
                return;
            case R.id.llyt_history /* 2131230927 */:
                ActivityJump.O00000000(this.Fe);
                return;
            case R.id.llyt_notice /* 2131230931 */:
                if (TextUtils.isEmpty(CApplication.versionParcel.getNoticeUrl())) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, "https://www.zybuluo.com/whaletv/note/1400779", false);
                    return;
                } else {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, CApplication.versionParcel.getNoticeUrl(), false);
                    return;
                }
            case R.id.llyt_share /* 2131230942 */:
                this.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(true);
                ((ConfContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwww(false);
                return;
            case R.id.llyt_source_change /* 2131230943 */:
                new DialogLines(this.Fe).er();
                return;
            case R.id.llyt_update /* 2131230946 */:
                this.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(true);
                ((ConfContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwww(true);
                return;
            case R.id.llyt_x5 /* 2131230947 */:
                if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe)) {
                    Toast.makeText(this.Fe, "当前X5内核已初始化，无需手动操作", 1).show();
                    return;
                } else {
                    new AlertDialog.Builder(this.Fe).setTitle("手动初始化X5内核").setItems(new String[]{"※以下两种方式任选其一※", "1、【浏览器加载】", "一般点击跳转显示网页后手动强退APP再重启APP后就可以了，无效可再点击网页中的[安装线上内核]", "2、【直接下载】", "直接下载内核后会自动重启尝试安装"}, new DialogInterface.OnClickListener() { // from class: me.tvspark.view.fragment.MeFragment.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            switch (i) {
                                case 0:
                                    Toast.makeText(MeFragment.this.Fe, "一种方式无效的请尝试另外一种，Android P目前暂时不支持内核加载", 1).show();
                                    return;
                                case 1:
                                case 2:
                                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(MeFragment.this.Fe, "http://debugtbs.qq.com");
                                    return;
                                case 3:
                                case 4:
                                    MeFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeFragment.this);
                                    return;
                                default:
                                    return;
                            }
                        }
                    }).create().show();
                    return;
                }
            default:
                return;
        }
    }

    @Override // me.tvspark.presenter.contract.ConfContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        this.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_INDEX) && reqWebSourceEvent.isSuccess) {
            this.tvSourceChange.setText(reqWebSourceEvent.Fy);
        }
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ ConfContract.Presenter cQ() {
        return new ConfPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeFragment meFragment) {
        meFragment.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(true);
        TbsDownloader.startDownload(meFragment.Fe);
        QbSdk.setTbsListener(new TbsListener() { // from class: me.tvspark.view.fragment.MeFragment.2
            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadFinish(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadProgress(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onInstallFinish(int i) {
                if (i == 200 || i == 220 || i == 221) {
                    MeFragment.this.Fe.runOnUiThread(new Runnable() { // from class: me.tvspark.view.fragment.MeFragment.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MeFragment.this.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(false);
                            MeFragment.this.RS.sendEmptyMessageDelayed(400, 3000L);
                            AlertDialog.Builder builder = new AlertDialog.Builder(MeFragment.this.Fe);
                            builder.setTitle("X5 内核");
                            builder.setMessage("X5 内核安装成功，即将进行重启...");
                            builder.create().show();
                        }
                    });
                } else {
                    MeFragment.this.Fe.runOnUiThread(new Runnable() { // from class: me.tvspark.view.fragment.MeFragment.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MeFragment.this.Fe.Wwwwwwwwwwwwwwwwwwwwwwww(false);
                            Toast.makeText(MeFragment.this.Fe, "初始化失败，请重试！多次失败后请卸载APP重新安装重试！", 1).show();
                        }
                    });
                }
            }
        });
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwww(MeFragment meFragment) {
        try {
            ((AlarmManager) meFragment.Fe.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 1000, PendingIntent.getActivity(meFragment.Fe.getBaseContext(), 0, new Intent(meFragment.Fe.getIntent()), meFragment.Fe.getIntent().getFlags()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.exit(34377);
    }
}
