package me.tvspark.view.fragment;

import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.OnClick;
import java.util.List;
import me.tvspark.adapter.LiveListAdapter;
import me.tvspark.common.view.BaseFragment;
import me.tvspark.data.bean.LiveParcel;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.LivePresenterImpl;
import me.tvspark.presenter.contract.LiveContract;
import me.tvspark.R;

/* loaded from: classes.dex */
public class LiveContentFragment extends BaseFragment<LiveContract.Presenter> implements LiveContract.View {
    private WebSourceLiveData HS;
    private LiveListAdapter Rr;
    private LiveListAdapter Rs;
    private LiveParcel Rt;
    @BindView(R.id.llyt_all)
    LinearLayout llytAll;
    @BindView(R.id.llyt_all_retry)
    LinearLayout llytAllRetry;
    @BindView(R.id.llyt_right_retry)
    LinearLayout llytRightRetry;
    @BindView(R.id.pb_all)
    ProgressBar pbAll;
    @BindView(R.id.pb_right)
    ProgressBar pbRight;
    @BindView(R.id.rv_channel)
    RecyclerView rvChannel;
    @BindView(R.id.rv_episode)
    RecyclerView rvEpisode;

    @Override // me.tvspark.common.view.BaseFragment
    public final int cO() {
        return R.layout.fragment_live_content;
    }

    public static LiveContentFragment Kkkkk(int i) {
        LiveContentFragment liveContentFragment = new LiveContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_integer", i);
        liveContentFragment.setArguments(bundle);
        return liveContentFragment;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        eI();
    }

    public final void eI() {
        if (getUserVisibleHint() && this.Fk && this.HS != null) {
            ((LiveContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.HS);
        }
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.HS = WebSourceManager.dk().get(getArguments().getInt("key_integer"));
        LiveListAdapter liveListAdapter = new LiveListAdapter(this.Fe, true);
        liveListAdapter.DA = new LiveListAdapter.OnItemClickListener() { // from class: me.tvspark.view.fragment.LiveContentFragment.1
            @Override // me.tvspark.adapter.LiveListAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveParcel liveParcel) {
                LiveContentFragment.this.Rt = liveParcel;
                ((LiveContract.Presenter) LiveContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveParcel);
            }
        };
        this.Rr = liveListAdapter;
        LiveListAdapter liveListAdapter2 = new LiveListAdapter(this.Fe, false);
        liveListAdapter2.DA = new LiveListAdapter.OnItemClickListener() { // from class: me.tvspark.view.fragment.LiveContentFragment.2
            @Override // me.tvspark.adapter.LiveListAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveParcel liveParcel) {
                ((LiveContract.Presenter) LiveContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveParcel);
            }
        };
        this.Rs = liveListAdapter2;
        this.rvChannel.setAdapter(this.Rr);
        this.rvChannel.setLayoutManager(new LinearLayoutManager(this.Fe));
        this.rvEpisode.setAdapter(this.Rs);
        this.rvEpisode.setLayoutManager(new LinearLayoutManager(this.Fe));
        eI();
    }

    @OnClick({R.id.llyt_right_retry, R.id.llyt_all_retry})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.llyt_all_retry) {
            eI();
        } else if (id == R.id.llyt_right_retry && this.Rt != null) {
            ((LiveContract.Presenter) this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rt);
        }
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void dH() {
        this.llytAll.setVisibility(View.GONE);
        this.pbAll.setVisibility(View.VISIBLE);
        this.llytAllRetry.setVisibility(View.GONE);
        this.llytRightRetry.setVisibility(View.GONE);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void dI() {
        this.llytAll.setVisibility(View.GONE);
        this.pbAll.setVisibility(View.GONE);
        this.llytAllRetry.setVisibility(View.VISIBLE);
        this.llytRightRetry.setVisibility(View.GONE);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, List<LiveParcel> list) {
        this.llytAll.setVisibility(View.VISIBLE);
        this.pbAll.setVisibility(View.GONE);
        this.pbRight.setVisibility(View.VISIBLE);
        this.rvEpisode.setVisibility(View.GONE);
        this.llytAllRetry.setVisibility(View.GONE);
        this.llytRightRetry.setVisibility(View.GONE);
        this.Rr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, list);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwww(List<LiveParcel> list) {
        LiveListAdapter liveListAdapter = this.Rr;
        if (list != null) {
            liveListAdapter.Cw.clear();
            liveListAdapter.Cw.addAll(list);
        }
        liveListAdapter.notifyDataSetChanged();
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void Kkkkkkkkkk(String str) {
        LiveListAdapter liveListAdapter = this.Rr;
        liveListAdapter.DC = str;
        liveListAdapter.notifyDataSetChanged();
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void dJ() {
        this.llytAll.setVisibility(View.VISIBLE);
        this.pbAll.setVisibility(View.GONE);
        this.pbRight.setVisibility(View.VISIBLE);
        this.rvEpisode.setVisibility(View.GONE);
        this.llytAllRetry.setVisibility(View.GONE);
        this.llytRightRetry.setVisibility(View.GONE);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void dK() {
        this.llytAll.setVisibility(View.VISIBLE);
        this.pbAll.setVisibility(View.GONE);
        this.pbRight.setVisibility(View.GONE);
        this.rvEpisode.setVisibility(View.GONE);
        this.llytAllRetry.setVisibility(View.GONE);
        this.llytRightRetry.setVisibility(View.VISIBLE);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, List<LiveParcel> list, List<LiveParcel> list2) {
        this.llytAll.setVisibility(View.VISIBLE);
        this.pbAll.setVisibility(View.GONE);
        this.pbRight.setVisibility(View.GONE);
        this.rvEpisode.setVisibility(View.VISIBLE);
        this.llytAllRetry.setVisibility(View.GONE);
        this.llytRightRetry.setVisibility(View.GONE);
        this.Rs.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, list2);
        this.Rr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, list);
    }

    @Override // me.tvspark.presenter.contract.LiveContract.View
    public final void dL() {
        cR();
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ LiveContract.Presenter cQ() {
        return new LivePresenterImpl();
    }
}
