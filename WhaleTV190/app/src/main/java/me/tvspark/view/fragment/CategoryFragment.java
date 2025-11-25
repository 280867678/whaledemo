package me.tvspark.view.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import com.qq.e.ads.cfg.DownAPPConfirmPolicy;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.MovieTvAnimArtListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.RecyclerFragment;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.CategoryPresenterImpl;
import me.tvspark.presenter.contract.CategoryContract;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.CacheTask;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.utils.wrapper.listener.EndlessOnScrollListener;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import retrofit2.Call;

/* loaded from: classes.dex */
public class CategoryFragment extends RecyclerFragment<VideoParcel, RecyclerView.LayoutManager, CategoryContract.Presenter> implements NativeExpressAD.NativeExpressADListener, CategoryContract.View {
    private static final String TAG = "CategoryFragment";
    private MovieTvAnimArtListAdapter QR;
    private int QS;
    private NativeExpressAD QW;
    private List<NativeExpressADView> QX;
    private GridLayoutManager Rc;
    private boolean Rf;
    private VideoParcel QT = new VideoParcel();
    private final int[] QU = {3, 5, 12, 16, 23, 28, 34, 41};
    private final int QV = this.QU.length;
    private HashMap<NativeExpressADView, Integer> QY = new HashMap<>();
    private GenreParcel QZ = new GenreParcel();
    private GenreParcel Ra = new GenreParcel();
    private GenreParcel Rb = new GenreParcel();
    private List<VideoParcel> Rd = new ArrayList();
    private String Re = "";
    private String imgReferer = "none";

    public static CategoryFragment Kkkkkk(int i) {
        CategoryFragment categoryFragment = new CategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_integer", i);
        categoryFragment.setArguments(bundle);
        return categoryFragment;
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.QS = arguments.getInt("key_integer");
        }
        ((CategoryContract.Presenter) this.Fi).Kkkkkkkkkkkkk(this.QS);
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<GenreParcel> list, List<GenreParcel> list2, List<GenreParcel> list3, String str) {
        this.imgReferer = str;
        if (this.QR != null) {
            this.QR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, true);
        }
        this.QT.setCategory(true);
        this.QT.setAreaList(list2);
        this.QT.setYearList(list3);
        this.QT.setTypeList(list);
        if (!list.isEmpty()) {
            this.QZ = list.get(0);
            this.Re = this.QZ.getName();
            this.Rf = true;
        }
        if (!list2.isEmpty()) {
            this.Ra = list2.get(0);
        }
        if (list3.isEmpty()) {
            return;
        }
        this.Rb = list3.get(0);
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Wwwwwwwwwwwwwwwwwww(z && !this.Fl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwww(boolean z) {
        if (this.Fk && z) {
            this.mRefreshLayout.setRefreshing(true);
            if (WebSourceManager.di() == null) {
                this.Fl = false;
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, false, false);
                return;
            }
            if (!this.Rf) {
                ((CategoryContract.Presenter) this.Fi).Kkkkkkkkkkkkk(this.QS);
            }
            WebSourceManager.IIlllll(this.Fe);
            this.Fv.refresh();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {
        Wwwwwwwwwwwwwwwwwww(getUserVisibleHint());
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.QX != null) {
            for (NativeExpressADView nativeExpressADView : this.QX) {
                nativeExpressADView.destroy();
            }
        }
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mRecyclerView.setItemAnimator(null);
        this.Rc = new GridLayoutManager(this.Fe, 3);
        this.Rc.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: me.tvspark.view.fragment.CategoryFragment.1
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return i == 0 ? 3 : 1;
            }
        });
        setLayoutManager(this.Rc);
        MovieTvAnimArtListAdapter movieTvAnimArtListAdapter = new MovieTvAnimArtListAdapter(this.items, this.Fe, this.QZ, this.Ra, this.Rb);
        movieTvAnimArtListAdapter.DI = new MovieTvAnimArtListAdapter.OnCategoryClickListener() { // from class: me.tvspark.view.fragment.CategoryFragment.4
            @Override // me.tvspark.adapter.MovieTvAnimArtListAdapter.OnCategoryClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel, GenreParcel genreParcel2, GenreParcel genreParcel3) {
                CategoryFragment.this.QZ = genreParcel;
                CategoryFragment.this.Ra = genreParcel2;
                CategoryFragment.this.Rb = genreParcel3;
                CategoryFragment.this.mRecyclerView.smoothScrollToPosition(0);
                CategoryFragment.this.Wwwwwwwwwwwwwwwwwww(true);
            }
        };
        movieTvAnimArtListAdapter.DJ = new MovieTvAnimArtListAdapter.OnMoreCategoryClickListener() { // from class: me.tvspark.view.fragment.CategoryFragment.3
            @Override // me.tvspark.adapter.MovieTvAnimArtListAdapter.OnMoreCategoryClickListener
            public final void cH() {
                CategoryFragment.this.Rc.scrollToPositionWithOffset(0, 0);
            }
        };
        movieTvAnimArtListAdapter.DN = new MovieTvAnimArtListAdapter.GetedIMGWidthHeightCallback() { // from class: me.tvspark.view.fragment.CategoryFragment.2
            @Override // me.tvspark.adapter.MovieTvAnimArtListAdapter.GetedIMGWidthHeightCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2) {
                CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment.this, i, i2);
            }
        };
        this.QR = movieTvAnimArtListAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.imgReferer, false);
        setAdapter(this.QR);
        CacheTask cacheTask = new CacheTask(this.Fe);
        cacheTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IU + this.QS, new CacheTask.OnPostExecuteCallBack() { // from class: me.tvspark.view.fragment.CategoryFragment.5
            @Override // me.tvspark.utils.CacheTask.OnPostExecuteCallBack
            public final void Kkkkkkkkk(String str) {
                ((CategoryContract.Presenter) CategoryFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment.this.QS, true, str, 0);
            }
        }).execute(new Void[0]);
        this.mRecyclerView.addItemDecoration(new GridSpanDecoration(ViewUtil.dpToPx(6)));
        setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: me.tvspark.view.fragment.CategoryFragment.6
            @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                CategoryFragment.this.Wwwwwwwwwwwwwwwwwww(true);
            }
        });
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new EndlessOnScrollListener<VideoParcel>() { // from class: me.tvspark.view.fragment.CategoryFragment.7
            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final Call<ResponseBody> Kkkkkkk(int i) {
                return ((CategoryContract.Presenter) CategoryFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment.this.QS, CategoryFragment.this.QZ, CategoryFragment.this.Ra, CategoryFragment.this.Rb, i);
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.LayoutManager getLayoutManager() {
                return CategoryFragment.this.getLayoutManager();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final SwipeRefreshLayout eC() {
                return CategoryFragment.this.mRefreshLayout;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final List<VideoParcel> getItems() {
                return CategoryFragment.this.items;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.Adapter getAdapter() {
                return CategoryFragment.this.getAdapter();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseBody, i);
                ((CategoryContract.Presenter) CategoryFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment.this.QS, false, responseBody.string(), i);
            }
        });
    }

    @Override // com.qq.e.ads.AbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        String.format("onNoAD, error code: %d, error msg: %s", Integer.valueOf(adError.getErrorCode()), adError.getErrorMsg());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADLoaded(List<NativeExpressADView> list) {
        int i;
        new StringBuilder("onADLoaded: ").append(list.size());
        this.QX = list;
        for (int i2 = 0; i2 < this.QX.size(); i2++) {
            if (i2 < this.QU.length && (i = this.QU[i2]) < this.items.size() && !((VideoParcel) this.items.get(i)).isADPos) {
                this.QY.put(this.QX.get(i2), Integer.valueOf(i));
                VideoParcel videoParcel = new VideoParcel();
                videoParcel.setADPos(true);
                videoParcel.setNativeExpressADView(this.QX.get(i2));
                this.items.add(i, videoParcel);
            }
        }
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onRenderFail(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onRenderFail: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onRenderSuccess: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADExposure(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADExposure: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADClicked(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADClicked: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADClosed(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADClosed: ").append(nativeExpressADView.toString());
        if (this.QR != null) {
            int intValue = this.QY.get(nativeExpressADView).intValue();
            MovieTvAnimArtListAdapter movieTvAnimArtListAdapter = this.QR;
            movieTvAnimArtListAdapter.Cw.remove(intValue);
            movieTvAnimArtListAdapter.notifyItemRemoved(intValue);
            movieTvAnimArtListAdapter.notifyItemRangeChanged(0, movieTvAnimArtListAdapter.Cw.size() - 1);
        }
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADLeftApplication: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADOpenOverlay(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADOpenOverlay: ").append(nativeExpressADView.toString());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADCloseOverlay(NativeExpressADView nativeExpressADView) {
        new StringBuilder("onADCloseOverlay: ").append(nativeExpressADView.toString());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_CATEGORY)) {
            boolean z = false;
            if (reqWebSourceEvent.isSuccess) {
                if (getUserVisibleHint() && !this.Fl) {
                    z = true;
                }
                Wwwwwwwwwwwwwwwwwww(z);
                return;
            }
            this.mRefreshLayout.setRefreshing(false);
        }
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list) {
        this.items.add(this.QT);
        this.items.addAll(list);
        if (this.QX != null && !this.QX.isEmpty()) {
            onADLoaded(this.QX);
        }
        this.Fv.NX = true;
        this.QR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items);
        this.QR.notifyDataSetChanged();
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str, int i) {
        this.Fv.eD();
        this.Fl = true;
        if (i != 0 || this.items.isEmpty() || !list.isEmpty()) {
            if (list == null || list.isEmpty()) {
                if (i == 0) {
                    this.Rd.clear();
                    this.items.clear();
                    this.items.add(this.QT);
                    this.QR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items);
                    this.QR.notifyItemRangeChanged(1, this.QR.getItemCount());
                }
            } else if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rd, list)) {
                return;
            } else {
                this.Rd.clear();
                this.Rd.addAll(list);
                if (i == 0) {
                    this.items.clear();
                    this.items.add(this.QT);
                }
                this.items.addAll(list);
                if (this.items != null && !this.items.isEmpty() && this.QX != null && !this.QX.isEmpty()) {
                    onADLoaded(this.QX);
                }
                this.QR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items);
                this.QR.notifyDataSetChanged();
            }
        }
        if (TextUtils.isEmpty(str) || list.isEmpty() || !this.QZ.getName().equals(this.Re) || i != 0) {
            return;
        }
        CacheTask cacheTask = new CacheTask(this.Fe);
        cacheTask.Wwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IU + this.QS, str).execute(new Void[0]);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ IPresenter cQ() {
        return new CategoryPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CategoryFragment categoryFragment, int i, int i2) {
        if (categoryFragment.QW != null || ViewUtil.Kkkkkkkkkkkk(i) == 0 || ViewUtil.Kkkkkkkkkkkk(i2) == 0) {
            return;
        }
        categoryFragment.QW = new NativeExpressAD(categoryFragment.Fe, new ADSize(ViewUtil.Kkkkkkkkkkkk(i), ViewUtil.Kkkkkkkkkkkk(i2) + 10), "1106432147", "7040457582702502", categoryFragment);
        categoryFragment.QW.setDownAPPConfirmPolicy(DownAPPConfirmPolicy.Default);
        categoryFragment.QW.loadAD(categoryFragment.QV);
    }
}
