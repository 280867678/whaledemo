package me.tvspark.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.jaeger.library.StatusBarUtil;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.R;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.fragment.LiveFrameFragment;
import me.tvspark.fragment.MainFragment;
import me.tvspark.fragment.MeFragment;
import me.tvspark.fragment.NewestFrameFragment;
import me.tvspark.fragment.ResourceFrameFragment;
import me.tvspark.utils.ViewUtil;
import me.tvspark.wrapper.NoScrollViewPager;

public class HomeActivity extends AppCompatActivity {
    private SparseArray<Fragment> Ee = new SparseArray<>();
    protected FragmentManager Ff = getSupportFragmentManager();
    private Fragment PC;
    private Fragment PD;
    private Fragment PE;
    private Fragment PF;
    private Fragment PG;
    public MyViewPagerAdapter PA;
    @BindView(R.id.view_pager_main)
    public NoScrollViewPager mViewPager;
    @BindView(R.id.rg_bottom)
    public RadioGroup radioGroup;
    @BindView(R.id.rb_home)
    public RadioButton rbHome;
    @BindView(R.id.rb_live)
    public RadioButton rbLive;
    @BindView(R.id.rb_magnet)
    public RadioButton rbMagnet;
    @BindView(R.id.rb_me)
    public RadioButton rbMe;
    @BindView(R.id.rb_newest)
    public RadioButton rbNewest;

    public int index = 0;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_home);
        //        设置状态栏全透明
//        StatusBarUtil.setTransparent(HomeActivity.this);
//        StatusBarUtil.setColor(HomeActivity.this,R.drawable.bg_index_top_bar);
        ButterKnife.bind(this);
        Drawable drawable = getResources().getDrawable(R.drawable.rbtn_main_home_selector);
        drawable.setBounds(0, 0, ViewUtil.dpToPx(20), ViewUtil.dpToPx(20));
        this.rbHome.setCompoundDrawables(null, drawable, null, null);
        Drawable drawable2 = getResources().getDrawable(R.drawable.rbtn_main_newest_selector);
        drawable2.setBounds(0, 0, ViewUtil.dpToPx(21), ViewUtil.dpToPx(21));
        this.rbNewest.setCompoundDrawables(null, drawable2, null, null);
        Drawable drawable3 = getResources().getDrawable(R.drawable.rbtn_main_live_selector);
        drawable3.setBounds(0, 0, ViewUtil.dpToPx(21), ViewUtil.dpToPx(21));
        this.rbLive.setCompoundDrawables(null, drawable3, null, null);
        Drawable drawable4 = getResources().getDrawable(R.drawable.rbtn_main_magnet_selector);
        drawable4.setBounds(0, 0, ViewUtil.dpToPx(20), ViewUtil.dpToPx(20));
        this.rbMagnet.setCompoundDrawables(null, drawable4, null, null);
        Drawable drawable5 = getResources().getDrawable(R.drawable.rbtn_main_me_selector);
        drawable5.setBounds(0, 0, ViewUtil.dpToPx(20), ViewUtil.dpToPx(20));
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
        this.radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            /* class me.tvspark.view.activity.HomeActivity.AnonymousClass1 */

            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                int i2;
                HomeActivity homeActivity = HomeActivity.this;
                switch (i) {
                    case R.id.rb_home /* 2131362399 */:
                        homeActivity.index = 0;
                        break;
                    case R.id.rb_live /* 2131362400 */:
                        i2 = 2;
                        homeActivity.index = i2;
                        break;
                    case R.id.rb_magnet /* 2131362401 */:
                        i2 = 3;
                        homeActivity.index = i2;
                        break;
                    case R.id.rb_me /* 2131362402 */:
                        i2 = 4;
                        homeActivity.index = i2;
                        break;
                    case R.id.rb_newest /* 2131362403 */:
                        i2 = 1;
                        homeActivity.index = i2;
                        break;
                }
                homeActivity.mViewPager.setCurrentItem(homeActivity.index, false);
            }
        });
        this.radioGroup.check(R.id.rb_home);
//        ((ConfContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwww(false);
    }
}