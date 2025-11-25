package me.tvspark.view.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.TabLayout;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import android.support.v4.view.ViewPager;
import androidx.appcompat.app.AlertDialog;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import me.tvspark.CApplication;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.dialog.DialogLines;
import me.tvspark.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class MainFragment extends BaseFragment {
    private MyFragmentPagerAdapter RJ;
    private IndexFragment RL;
    private CategoryFragment RM;
    private CategoryFragment RN;
    private CategoryFragment RO;
    private CategoryFragment RP;
    @BindView(R.id.app_bar)
    AppBarLayout mAppBarLayout;
    @BindView(R.id.rlyt_line)
    RelativeLayout rlytLine;
    @BindView(R.id.tablayout)
    TabLayout tablayout;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_line)
    TextView tvLine;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.viewpager)
    ViewPager viewpager;
    private SparseArray<BaseFragment> Ee = new SparseArray<>();
    private String[] RK = {"首页", "电影", "剧集", "综艺", "动漫"};

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_main;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.toolbar.inflateMenu(R.menu.menu_main);
        Menu menu = this.toolbar.getMenu();
        menu.findItem(R.id.action_history).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.MainFragment.1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.O00000000(MainFragment.this.Fe);
                return false;
            }
        });
        menu.findItem(R.id.action_collect).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.MainFragment.2
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.O000000000(MainFragment.this.Fe);
                return false;
            }
        });
        menu.findItem(R.id.action_search).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.MainFragment.3
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MainFragment.this.Fe, "", true, false);
                return false;
            }
        });
        this.RL = IndexFragment.eH();
        this.Ee.put(0, this.RL);
        this.tablayout.addTab(this.tablayout.newTab().setText(this.RK[0]));
        this.RM = CategoryFragment.Kkkkkk(1);
        this.Ee.put(1, this.RM);
        this.tablayout.addTab(this.tablayout.newTab().setText(this.RK[1]));
        this.RN = CategoryFragment.Kkkkkk(2);
        this.Ee.put(2, this.RN);
        this.tablayout.addTab(this.tablayout.newTab().setText(this.RK[2]));
        this.RP = CategoryFragment.Kkkkkk(3);
        this.Ee.put(3, this.RP);
        this.tablayout.addTab(this.tablayout.newTab().setText(this.RK[3]));
        this.RO = CategoryFragment.Kkkkkk(4);
        this.Ee.put(4, this.RO);
        this.tablayout.addTab(this.tablayout.newTab().setText(this.RK[4]));
        this.RJ = new MyFragmentPagerAdapter(this, getChildFragmentManager(), this.Ee, (byte) 0);
        this.viewpager.setOffscreenPageLimit(5);
        this.viewpager.setAdapter(this.RJ);
        this.tablayout.setupWithViewPager(this.viewpager);
        this.viewpager.setCurrentItem(0);
        if (WebSourceManager.dg() != null) {
            String webSourceSiteName = WebSourceManager.dg().getWebSourceSiteName();
            if (!TextUtils.isEmpty(webSourceSiteName)) {
                this.tvLine.setText(webSourceSiteName);
                this.tvLine.setTextColor(ContextCompat.getColor(this.Fe, R.color.white));
                this.tvName.setTextColor(ContextCompat.getColor(this.Fe, R.color.white));
            } else {
                this.tvLine.setTextColor(ContextCompat.getColor(this.Fe, R.color.red));
                this.tvName.setTextColor(ContextCompat.getColor(this.Fe, R.color.red));
            }
        } else {
            this.tvLine.setTextColor(ContextCompat.getColor(this.Fe, R.color.red));
            this.tvName.setTextColor(ContextCompat.getColor(this.Fe, R.color.red));
        }
        this.rlytLine.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.view.fragment.MainFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                new DialogLines(MainFragment.this.Fe).er();
            }
        });
    }

    public final void Kkkk(int i) {
        if (i < this.Ee.size()) {
            this.viewpager.setCurrentItem(i, false);
        }
    }

    /* loaded from: classes.dex */
    class MyFragmentPagerAdapter extends MyViewPagerAdapter {
        /* synthetic */ MyFragmentPagerAdapter(MainFragment mainFragment, FragmentManager fragmentManager, SparseArray sparseArray, byte b) {
            this(fragmentManager, sparseArray);
        }

        private MyFragmentPagerAdapter(FragmentManager fragmentManager, SparseArray<BaseFragment> sparseArray) {
            super(fragmentManager, sparseArray);
        }

        @Override // android.support.v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return MainFragment.this.RK[i];
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        String string;
        if (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JW, true)) {
            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JW, Boolean.FALSE);
            if (CApplication.versionParcel != null && !TextUtils.isEmpty(CApplication.versionParcel.getMianze())) {
                string = CApplication.versionParcel.getMianze();
            } else {
                string = this.Fe.getResources().getString(R.string.mianzeInstall);
            }
            new AlertDialog.Builder(this.Fe).setTitle("说明").setMessage(string).setPositiveButton("了解", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.fragment.MainFragment.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    new DialogLines(MainFragment.this.Fe).er();
                }
            }).create().show();
        }
        this.tvLine.setText(changeBaseUrlEvent.webSourceSiteName);
        this.tvLine.setTextColor(ContextCompat.getColor(this.Fe, R.color.white));
        this.tvName.setTextColor(ContextCompat.getColor(this.Fe, R.color.white));
    }
}
