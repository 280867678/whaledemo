package me.tvspark.view.fragment;

import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import androidx.fragment.app.FragmentTransaction;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.BindView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.selectionLayout.SelectionLayout;
import me.tvspark.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class NewestFrameFragment extends BaseFragment {
    private boolean Rf;
    private NewestContentFragment Sr;
    @BindView(R.id.flyt_content)
    FrameLayout flytContent;
    @BindView(R.id.app_bar)
    AppBarLayout mAppBarLayout;
    @BindView(R.id.slOverall)
    SelectionLayout slOverall;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    private int RB = 0;
    private List<String> St = new ArrayList();
    private String Sm = "";
    private String Sn = "";
    private List<String> Su = new ArrayList();
    private List<String> Sv = new ArrayList();
    private List<Integer> Sw = new ArrayList();

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_newest;
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final IPresenter cQ() {
        return null;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z2) {
        if (this.Fk && z) {
            if (WebSourceManager.di() == null) {
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, false, false);
                return;
            }
            WebSourceManager.IIlllll(this.Fe);
            Wwwwwwwwwwwwwwwwww(z2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        this.Rf = false;
        this.RB = 0;
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JJ, Integer.valueOf(this.RB));
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getUserVisibleHint(), true);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.RB = SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JJ);
        this.toolbar.setTitle("");
        this.toolbar.inflateMenu(R.menu.menu_main);
        Menu menu = this.toolbar.getMenu();
        menu.findItem(R.id.action_history).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.NewestFrameFragment.1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.O00000000(NewestFrameFragment.this.Fe);
                return false;
            }
        });
        menu.findItem(R.id.action_collect).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.NewestFrameFragment.2
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.O000000000(NewestFrameFragment.this.Fe);
                return false;
            }
        });
        menu.findItem(R.id.action_search).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: me.tvspark.view.fragment.NewestFrameFragment.3
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewestFrameFragment.this.Fe, "", true, false);
                return false;
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwww(boolean z) {
        if (!this.Rf || z) {
            if (WebSourceManager.di() == null) {
                return;
            }
            List list = (List) JSON.parseObject(WebSourceManager.di().getJsonNewestName(), new TypeReference<List<String>>() { // from class: me.tvspark.view.fragment.NewestFrameFragment.4
            }, new Feature[0]);
            List list2 = (List) JSON.parseObject(WebSourceManager.di().getJsonNewestId1(), new TypeReference<List<String>>() { // from class: me.tvspark.view.fragment.NewestFrameFragment.5
            }, new Feature[0]);
            List list3 = (List) JSON.parseObject(WebSourceManager.di().getJsonNewestId2(), new TypeReference<List<String>>() { // from class: me.tvspark.view.fragment.NewestFrameFragment.6
            }, new Feature[0]);
            List list4 = (List) JSON.parseObject(WebSourceManager.di().getJsonNewestType(), new TypeReference<List<Integer>>() { // from class: me.tvspark.view.fragment.NewestFrameFragment.7
            }, new Feature[0]);
            this.Sm = WebSourceManager.di().getWebNewestUrlP1();
            this.Sn = WebSourceManager.di().getWebNewestUrlCommon();
            if (list != null && !list.isEmpty()) {
                this.Rf = true;
                this.St.clear();
                this.St.addAll(list);
                this.Su.clear();
                this.Su.addAll(list2);
                this.Sv.clear();
                this.Sv.addAll(list3);
                this.Sw.clear();
                this.Sw.addAll(list4);
            }
            this.slOverall.removeAllViews();
            this.slOverall.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(R.layout.layout_selection, true, 18, this.RB, 0, this.St);
            this.slOverall.setOnSelectListener(new SelectionLayout.OnSelectListener() { // from class: me.tvspark.view.fragment.NewestFrameFragment.8
                @Override // me.tvspark.utils.wrapper.selectionLayout.SelectionLayout.OnSelectListener
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, TextView textView) {
                    NewestFrameFragment.this.RB = i;
                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JJ, Integer.valueOf(i));
                    if (NewestFrameFragment.this.Sr != null) {
                        NewestFrameFragment.this.Sr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, NewestFrameFragment.this.St.isEmpty() ? "" : (String) NewestFrameFragment.this.St.get(NewestFrameFragment.this.RB), NewestFrameFragment.this.Sm, NewestFrameFragment.this.Sn, NewestFrameFragment.this.Su.isEmpty() ? "" : (String) NewestFrameFragment.this.Su.get(NewestFrameFragment.this.RB), NewestFrameFragment.this.Sv.isEmpty() ? "" : (String) NewestFrameFragment.this.Sv.get(NewestFrameFragment.this.RB), NewestFrameFragment.this.Sw.isEmpty() ? 0 : ((Integer) NewestFrameFragment.this.Sw.get(NewestFrameFragment.this.RB)).intValue());
                    }
                }
            });
        }
        if (this.Sr == null) {
            FragmentTransaction beginTransaction = this.Fe.getSupportFragmentManager().beginTransaction();
            this.Sr = NewestContentFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.St.isEmpty() ? "" : this.St.get(this.RB), this.Sm, this.Sn, this.Su.isEmpty() ? "" : this.Su.get(this.RB), this.Sv.isEmpty() ? "" : this.Sv.get(this.RB), this.Sw.isEmpty() ? 0 : this.Sw.get(this.RB).intValue(), WebSourceManager.di().getImgReferer());
            beginTransaction.replace(R.id.flyt_content, this.Sr);
            beginTransaction.commit();
            return;
        }
        this.Sr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, this.St.isEmpty() ? "" : this.St.get(this.RB), this.Sm, this.Sn, this.Su.isEmpty() ? "" : this.Su.get(this.RB), this.Sv.isEmpty() ? "" : this.Sv.get(this.RB), this.Sw.isEmpty() ? 0 : this.Sw.get(this.RB).intValue());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_CATEGORY) && reqWebSourceEvent.isSuccess) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getUserVisibleHint(), false);
        }
    }
}
