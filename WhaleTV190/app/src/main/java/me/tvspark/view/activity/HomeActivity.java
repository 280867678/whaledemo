package me.tvspark.view.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.SparseArray;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import butterknife.BindView;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.presenter.ConfPresenterImpl;
import me.tvspark.presenter.contract.ConfContract;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.NoScrollViewPager;
import me.tvspark.view.fragment.LiveFrameFragment;
import me.tvspark.view.fragment.MainFragment;
import me.tvspark.view.fragment.MeFragment;
import me.tvspark.view.fragment.NewestFrameFragment;
import me.tvspark.view.fragment.ResourceFrameFragment;
import me.tvspark.R;

/* loaded from: classes.dex */
public class HomeActivity extends BaseActivity<ConfContract.Presenter> implements ConfContract.View {
    private MyViewPagerAdapter PA;
    private BaseFragment PC;
    private BaseFragment PD;
    private BaseFragment PE;
    private BaseFragment PF;
    private BaseFragment PG;
    @BindView(R.id.view_pager_main)
    NoScrollViewPager mViewPager;
    @BindView(R.id.rg_bottom)
    RadioGroup radioGroup;
    @BindView(R.id.rb_home)
    RadioButton rbHome;
    @BindView(R.id.rb_live)
    RadioButton rbLive;
    @BindView(R.id.rb_magnet)
    RadioButton rbMagnet;
    @BindView(R.id.rb_me)
    RadioButton rbMe;
    @BindView(R.id.rb_newest)
    RadioButton rbNewest;
    protected boolean PB = false;
    private SparseArray<BaseFragment> Ee = new SparseArray<>();
    private int Mp = 0;
    private Handler PH = new Handler() { // from class: me.tvspark.view.activity.HomeActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            HomeActivity.this.PB = false;
        }
    };

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_home;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return true;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        if (AppUtils.O00(this.Fe)) {
            System.exit(0);
        } else if (AppUtils.O000(getApplication()).equals("empty")) {
            System.exit(0);
        }
        Drawable drawable = getResources().getDrawable(R.drawable.rbtn_main_home_selector);
        drawable.setBounds(0, 0, ViewUtil.dpToPx(22), ViewUtil.dpToPx(22));
        this.rbHome.setCompoundDrawables(null, drawable, null, null);
        Drawable drawable2 = getResources().getDrawable(R.drawable.rbtn_main_newest_selector);
        drawable2.setBounds(0, 0, ViewUtil.dpToPx(22), ViewUtil.dpToPx(22));
        this.rbNewest.setCompoundDrawables(null, drawable2, null, null);
        Drawable drawable3 = getResources().getDrawable(R.drawable.rbtn_main_live_selector);
        drawable3.setBounds(0, 0, ViewUtil.dpToPx(22), ViewUtil.dpToPx(22));
        this.rbLive.setCompoundDrawables(null, drawable3, null, null);
        Drawable drawable4 = getResources().getDrawable(R.drawable.rbtn_main_magnet_selector);
        drawable4.setBounds(0, 0, ViewUtil.dpToPx(22), ViewUtil.dpToPx(22));
        this.rbMagnet.setCompoundDrawables(null, drawable4, null, null);
        Drawable drawable5 = getResources().getDrawable(R.drawable.rbtn_main_me_selector);
        drawable5.setBounds(0, 0, ViewUtil.dpToPx(22), ViewUtil.dpToPx(22));
        this.rbMe.setCompoundDrawables(null, drawable5, null, null);
        if (bundle == null) {
            this.PC = new MainFragment();
            this.PD = new NewestFrameFragment();
            this.PE = new LiveFrameFragment();
            this.PF = new ResourceFrameFragment();
            this.PG = new MeFragment();
        } else {
            this.PC = (MainFragment) this.Ff.getFragment(bundle, MainFragment.class.getName());
            this.PD = (NewestFrameFragment) this.Ff.getFragment(bundle, NewestFrameFragment.class.getName());
            this.PE = (LiveFrameFragment) this.Ff.getFragment(bundle, LiveFrameFragment.class.getName());
            this.PF = (ResourceFrameFragment) this.Ff.getFragment(bundle, ResourceFrameFragment.class.getName());
            this.PG = (MeFragment) this.Ff.getFragment(bundle, MeFragment.class.getName());
        }
        this.Ee.put(0, this.PC);
        this.Ee.put(1, this.PD);
        this.Ee.put(2, this.PE);
        this.Ee.put(3, this.PF);
        this.Ee.put(4, this.PG);
        this.PA = new MyViewPagerAdapter(this.Ff, this.Ee);
        this.mViewPager.setAdapter(this.PA);
        this.mViewPager.setOffscreenPageLimit(5);
        this.mViewPager.setNoScroll(true);
        this.radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: me.tvspark.view.activity.HomeActivity.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                HomeActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeActivity.this, i);
            }
        });
        this.radioGroup.check(R.id.rb_home);
        ((ConfContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwww(false);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.PB) {
            Process.killProcess(Process.myPid());
            return;
        }
        this.PB = true;
        Toast.makeText(this, "再按一次退出app", 0).show();
        this.PH.sendEmptyMessageDelayed(0, 3000L);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final /* synthetic */ ConfContract.Presenter cQ() {
        return new ConfPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeActivity homeActivity, int i) {
        switch (i) {
            case R.id.rb_home /* 2131230984 */:
                homeActivity.Mp = 0;
                break;
            case R.id.rb_live /* 2131230985 */:
                homeActivity.Mp = 2;
                break;
            case R.id.rb_magnet /* 2131230986 */:
                homeActivity.Mp = 3;
                break;
            case R.id.rb_me /* 2131230987 */:
                homeActivity.Mp = 4;
                break;
            case R.id.rb_newest /* 2131230988 */:
                homeActivity.Mp = 1;
                break;
        }
        homeActivity.mViewPager.setCurrentItem(homeActivity.Mp, false);
    }
}
