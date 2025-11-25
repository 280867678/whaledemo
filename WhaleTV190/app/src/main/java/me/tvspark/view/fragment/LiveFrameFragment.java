package me.tvspark.view.fragment;

import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import androidx.fragment.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.Toolbar;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.OnClick;
import com.androidkun.xtablayout.XTabLayout;
import com.tencent.smtt.sdk.TbsConfig;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.selectionLayout.SelectionLayout;
import me.tvspark.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class LiveFrameFragment extends BaseFragment {
    private MyFragmentPagerAdapter RA;
    @BindView(R.id.llyt_retry)
    LinearLayout llytRetry;
    @BindView(R.id.app_bar)
    AppBarLayout mAppBarLayout;
    @BindView(R.id.pb_all)
    ProgressBar pbAll;
    @BindView(R.id.slOverall)
    SelectionLayout slOverall;
    @BindView(R.id.tablayout)
    XTabLayout tablayout;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.viewpager)
    ViewPager viewpager;
    private List<String> Rz = new ArrayList();
    private SparseArray<BaseFragment> Ee = new SparseArray<>();
    private int RB = 0;
    private List<String> RC = new ArrayList();
    private List<Integer> RD = new ArrayList();

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_live_frame;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            eJ();
        }
    }

    private void eJ() {
        if (this.Fk) {
            if (WebSourceManager.dk() == null || WebSourceManager.dk().isEmpty()) {
                this.llytRetry.setVisibility(View.GONE);
                this.pbAll.setVisibility(View.VISIBLE);
                this.viewpager.setVisibility(View.GONE);
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, false, false);
            } else if (this.Ee.size() == 0) {
                this.llytRetry.setVisibility(View.GONE);
                this.pbAll.setVisibility(View.GONE);
                this.viewpager.setVisibility(View.VISIBLE);
                WebSourceManager.IIlll(this.Fe);
                for (int i = 0; i < WebSourceManager.dk().size(); i++) {
                    this.Ee.put(i, LiveContentFragment.Kkkkk(i));
                    this.Rz.add(WebSourceManager.dk().get(i).getWebSourceSiteName());
                    this.tablayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.tablayout.Il().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rz.get(i)));
                }
                this.RA = new MyFragmentPagerAdapter(this, getChildFragmentManager(), this.Ee, (byte) 0);
                this.viewpager.setOffscreenPageLimit(4);
                this.viewpager.setAdapter(this.RA);
                this.tablayout.setupWithViewPager(this.viewpager);
            } else {
                this.llytRetry.setVisibility(View.GONE);
                this.pbAll.setVisibility(View.GONE);
                this.viewpager.setVisibility(View.VISIBLE);
                for (int i2 = 0; i2 < this.Ee.size(); i2++) {
                    ((LiveContentFragment) this.Ee.valueAt(i2)).eI();
                }
            }
        }
    }

    @OnClick({R.id.llyt_retry})
    public void onViewClicked(View view) {
        if (view.getId() != R.id.llyt_retry) {
            return;
        }
        eJ();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.toolbar.setTitle("");
        this.RD.clear();
        this.RD.add(1);
        this.RD.add(2);
        this.RD.add(5);
        this.RD.add(6);
        this.RD.add(3);
        this.RD.add(0);
        this.RD.add(4);
        this.RD.add(8);
        this.RC.clear();
        this.RC.add("投屏播放");
        this.RC.add("三方播放");
        this.RC.add("QQ  播放");
        this.RC.add("UC  播放");
        this.RC.add("电脑播放");
        this.RC.add("X5   播放");
        this.RC.add("KSY 播放");
        this.RC.add("网页 播放");
        switch (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JM, 0)) {
            case 0:
                if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe)) {
                    this.RB = 5;
                    break;
                } else {
                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JM, 4);
                    this.RB = 6;
                    break;
                }
            case 1:
                this.RB = 0;
                break;
            case 2:
                this.RB = 1;
                break;
            case 3:
                this.RB = 4;
                break;
            case 4:
                this.RB = 6;
                break;
            case 5:
                this.RB = 2;
                break;
            case 6:
                this.RB = 3;
                break;
            case 7:
            default:
                this.RB = 6;
                break;
            case 8:
                this.RB = 7;
                break;
        }
        this.slOverall.removeAllViews();
        if (this.RB >= this.RC.size()) {
            this.RB = 0;
        }
        this.slOverall.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(R.layout.layout_selection, false, 15, this.RB, -9, this.RC);
        this.slOverall.setOnSelectListener(new SelectionLayout.OnSelectListener() { // from class: me.tvspark.view.fragment.LiveFrameFragment.1
            @Override // me.tvspark.utils.wrapper.selectionLayout.SelectionLayout.OnSelectListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, TextView textView) {
                if (((Integer) LiveFrameFragment.this.RD.get(i)).intValue() != 0 || AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveFrameFragment.this.Fe)) {
                    if (((Integer) LiveFrameFragment.this.RD.get(i)).intValue() != 6 || AppUtils.Wwwwwwwwwwwwwwww(LiveFrameFragment.this.Fe, "com.UCMobile")) {
                        if (((Integer) LiveFrameFragment.this.RD.get(i)).intValue() != 5 || AppUtils.Wwwwwwwwwwwwwwww(LiveFrameFragment.this.Fe, TbsConfig.APP_QB)) {
                            LiveFrameFragment.this.RB = i;
                        } else {
                            Toast.makeText(LiveFrameFragment.this.Fe, (int) R.string.qq_uninstall, 0).show();
                            textView.setText((CharSequence) LiveFrameFragment.this.RC.get(LiveFrameFragment.this.RB));
                        }
                    } else {
                        Toast.makeText(LiveFrameFragment.this.Fe, (int) R.string.uc_uninstall, 0).show();
                        textView.setText((CharSequence) LiveFrameFragment.this.RC.get(LiveFrameFragment.this.RB));
                    }
                } else {
                    Toast.makeText(LiveFrameFragment.this.Fe, (int) R.string.x5_failure, 0).show();
                    LiveFrameFragment.this.RB = 6;
                    textView.setText((CharSequence) LiveFrameFragment.this.RC.get(LiveFrameFragment.this.RB));
                }
                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JM, LiveFrameFragment.this.RD.get(LiveFrameFragment.this.RB));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class MyFragmentPagerAdapter extends MyViewPagerAdapter {
        /* synthetic */ MyFragmentPagerAdapter(LiveFrameFragment liveFrameFragment, FragmentManager fragmentManager, SparseArray sparseArray, byte b) {
            this(fragmentManager, sparseArray);
        }

        private MyFragmentPagerAdapter(FragmentManager fragmentManager, SparseArray<BaseFragment> sparseArray) {
            super(fragmentManager, sparseArray);
        }

        @Override // android.support.v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return (CharSequence) LiveFrameFragment.this.Rz.get(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_LIVE)) {
            if (reqWebSourceEvent.isSuccess) {
                eJ();
                return;
            }
            this.pbAll.setVisibility(View.GONE);
            this.llytRetry.setVisibility(View.VISIBLE);
            this.viewpager.setVisibility(View.GONE);
        }
    }
}
