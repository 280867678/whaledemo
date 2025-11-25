package me.tvspark.utils.wrapper.listener;

//import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
//import android.support.v7.widget.StaggeredGridLayoutManager;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public abstract class BasicOnScrollListener<I> extends RecyclerView.OnScrollListener {
    private long NV;
    public boolean NX;
    boolean NT = false;
    private int NU = 5;
    public int Mp = 0;
    private boolean NW = false;

    public abstract Call<ResponseBody> Kkkkkkk(int i);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
    }

    public abstract SwipeRefreshLayout eC();

    public boolean eE() {
        return true;
    }

    public abstract RecyclerView.Adapter getAdapter();

    public abstract List<I> getItems();

    public abstract RecyclerView.LayoutManager getLayoutManager();

    static /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BasicOnScrollListener basicOnScrollListener) {
        int i = basicOnScrollListener.Mp;
        basicOnScrollListener.Mp = i + 1;
        return i;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(final long j) {
        final int i = this.Mp;
        Call<ResponseBody> Kkkkkkk = Kkkkkkk(i + 1);
        if (Kkkkkkk != null) {
            Kkkkkkk.enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.utils.wrapper.listener.BasicOnScrollListener.1
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (j == BasicOnScrollListener.this.NV && i == BasicOnScrollListener.this.Mp) {
                        try {
                            BasicOnScrollListener.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(response.body(), BasicOnScrollListener.this.Mp);
                            BasicOnScrollListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BasicOnScrollListener.this);
                        } catch (Throwable th) {
                            onFailure(call, th);
                        }
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable th) {
                    BasicOnScrollListener.this.NT = false;
                    BasicOnScrollListener.this.eC().setRefreshing(false);
                }
            });
            return;
        }
        this.NT = false;
        eC().setRefreshing(false);
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        int findFirstVisibleItemPosition;
        super.onScrolled(recyclerView, i, i2);
        if (!this.NT) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            if (layoutManager != null) {
                int childCount = recyclerView.getChildCount();
                int itemCount = layoutManager.getItemCount();
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    findFirstVisibleItemPosition = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0];
                } else if (layoutManager instanceof GridLayoutManager) {
                    findFirstVisibleItemPosition = ((GridLayoutManager) layoutManager).findFirstVisibleItemPosition();
                } else {
                    findFirstVisibleItemPosition = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : 0;
                }
                if (itemCount - childCount <= findFirstVisibleItemPosition + this.NU) {
                    z = true;
                    if (z && eE() && !this.NX) {
                        this.NX = false;
                        long currentTimeMillis = System.currentTimeMillis();
                        this.NV = currentTimeMillis;
                        Wwwwwwwwwwwwwwwwwwwwwwwww(currentTimeMillis);
                        this.NT = true;
                        return;
                    }
                }
            }
            z = false;
            if (z) {
                this.NX = false;
                long currentTimeMillis2 = System.currentTimeMillis();
                this.NV = currentTimeMillis2;
                Wwwwwwwwwwwwwwwwwwwwwwwww(currentTimeMillis2);
                this.NT = true;
                return;
            }
        }
        this.NX = false;
    }

    public final void refresh() {
        this.NT = true;
        this.NT = false;
        this.NU = 5;
        this.Mp = 0;
        this.NX = false;
        int size = getItems().size();
        if (size > 0) {
            getItems().clear();
            getAdapter().notifyItemRangeRemoved(0, size);
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.NV = currentTimeMillis;
        Wwwwwwwwwwwwwwwwwwwwwwwww(currentTimeMillis);
    }

    public final void eD() {
        this.NT = false;
        eC().setRefreshing(false);
    }
}
