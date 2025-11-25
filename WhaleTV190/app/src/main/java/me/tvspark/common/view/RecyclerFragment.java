package me.tvspark.common.view;

import android.os.Bundle;
//import androidx.annotation.Nullable;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import  androidx.recyclerview.widget.RecyclerView;
import  androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import butterknife.BindView;
import java.util.ArrayList;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.utils.wrapper.listener.BasicOnScrollListener;
import me.tvspark.R;

/* loaded from: classes.dex */
public abstract class RecyclerFragment<I, LM extends RecyclerView.LayoutManager, T extends IPresenter> extends BaseFragment<T> {
    private SwipeRefreshLayout.OnRefreshListener Fu;
    public BasicOnScrollListener Fv;
    public ArrayList<I> items = new ArrayList<>();
    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerView;
    @BindView(R.id.refresh_layout)
    public SwipeRefreshLayout mRefreshLayout;

    @Override // me.tvspark.common.view.BaseFragment
    protected final int cO() {
        return R.layout.fragment_recycler;
    }

    public final void setLayoutManager(LM lm) {
        this.mRecyclerView.setLayoutManager(lm);
    }

    public final LM getLayoutManager() {
        if (this.mRecyclerView == null) {
            return null;
        }
        try {
            return (LM) this.mRecyclerView.getLayoutManager();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void setAdapter(RecyclerView.Adapter adapter) {
        this.mRecyclerView.setAdapter(adapter);
    }

    public final RecyclerView.Adapter getAdapter() {
        if (this.mRecyclerView == null) {
            return null;
        }
        return this.mRecyclerView.getAdapter();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mRefreshLayout.setColorSchemeColors(ContextCompat.getColor(getContext(), R.color.googleBlue), ContextCompat.getColor(getContext(), R.color.googleGreen), ContextCompat.getColor(getContext(), R.color.googleRed), ContextCompat.getColor(getContext(), R.color.googleYellow));
        if (bundle != null) {
            if (getLayoutManager() != null) {
                getLayoutManager().onRestoreInstanceState(bundle.getParcelable("LayoutManagerState"));
            }
            ArrayList arrayList = (ArrayList) bundle.getSerializable("Items");
            if (this.items.size() > 0) {
                this.items.clear();
            }
            this.items.addAll(arrayList);
            getAdapter().notifyDataSetChanged();
            if (this.Fv != null) {
                this.Fv.Mp = bundle.getBundle("ScrollListenerState").getInt("CurrentPage");
            }
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BasicOnScrollListener basicOnScrollListener) {
        RecyclerView recyclerView = this.mRecyclerView;
        this.Fv = basicOnScrollListener;
        recyclerView.addOnScrollListener(basicOnScrollListener);
    }

    public final void setOnRefreshListener(SwipeRefreshLayout.OnRefreshListener onRefreshListener) {
        SwipeRefreshLayout swipeRefreshLayout = this.mRefreshLayout;
        this.Fu = onRefreshListener;
        swipeRefreshLayout.setOnRefreshListener(onRefreshListener);
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable("Items", this.items);
        if (getLayoutManager() != null) {
            bundle.putParcelable("LayoutManagerState", getLayoutManager().onSaveInstanceState());
        }
        if (this.Fv != null) {
            BasicOnScrollListener basicOnScrollListener = this.Fv;
            Bundle bundle2 = new Bundle();
            bundle2.putInt("CurrentPage", basicOnScrollListener.Mp);
            bundle.putBundle("ScrollListenerState", bundle2);
        }
        super.onSaveInstanceState(bundle);
    }
}
