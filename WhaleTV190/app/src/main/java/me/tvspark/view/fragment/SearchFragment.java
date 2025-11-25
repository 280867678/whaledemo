package me.tvspark.view.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import com.qq.e.ads.cfg.DownAPPConfirmPolicy;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.tvspark.adapter.SearchListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.RecyclerFragment;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.presenter.SearchPresenterImpl;
import me.tvspark.presenter.contract.SearchContract;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.utils.wrapper.listener.EndlessOnScrollListener;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class SearchFragment extends RecyclerFragment<VideoParcel, RecyclerView.LayoutManager, SearchContract.Presenter> implements NativeExpressAD.NativeExpressADListener, SearchContract.View {
    private static final String TAG = "SearchFragment";
    private NativeExpressAD QW;
    private List<NativeExpressADView> QX;
    private SearchListAdapter SH;
    private String SI;
    private String SJ;
    private String SK;
    private String baseUrl;
    private List<VideoParcel> SB = new ArrayList();
    private final int[] QU = {3, 8, 12, 17, 21, 27, 34, 41};
    private final int QV = this.QU.length;
    private HashMap<NativeExpressADView, Integer> QY = new HashMap<>();
    private String imgReferer = "none";

    public static SearchFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, String str5) {
        SearchFragment searchFragment = new SearchFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_string", str);
        bundle.putString("key_string_one", str2);
        bundle.putString("key_string_three", str3);
        bundle.putString("key_string_4", str4);
        bundle.putString("key_string_5", str5);
        searchFragment.setArguments(bundle);
        return searchFragment;
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.SI = arguments.getString("key_string");
            this.SJ = arguments.getString("key_string_one");
            this.baseUrl = arguments.getString("key_string_three");
            this.SK = arguments.getString("key_string_4");
            this.imgReferer = arguments.getString("key_string_5");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.Fk && this.SH.getItemCount() == 0) {
            eJ();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        if (this.mRefreshLayout == null) {
            return;
        }
        this.mRefreshLayout.post(new Runnable() { // from class: me.tvspark.view.fragment.SearchFragment.1
            @Override // java.lang.Runnable
            public void run() {
                if (SearchFragment.this.SB != null) {
                    SearchFragment.this.SB.clear();
                }
                SearchFragment.this.mRefreshLayout.setRefreshing(true);
                SearchFragment.this.Fv.refresh();
            }
        });
    }

    public final void Illl(String str) {
        this.SJ = str;
        if (this.SH != null) {
            this.SH.cJ();
        }
        eJ();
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
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.Fe, 3);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: me.tvspark.view.fragment.SearchFragment.2
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return i == 0 ? 3 : 1;
            }
        });
        setLayoutManager(gridLayoutManager);
        SearchListAdapter searchListAdapter = new SearchListAdapter(this.items, this.Fe, this.baseUrl, this.imgReferer);
        searchListAdapter.EO = new SearchListAdapter.GetedIMGWidthHeightCallback() { // from class: me.tvspark.view.fragment.SearchFragment.3
            @Override // me.tvspark.adapter.SearchListAdapter.GetedIMGWidthHeightCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2) {
                SearchFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchFragment.this, i, i2);
            }
        };
        this.SH = searchListAdapter;
        setAdapter(this.SH);
        this.mRecyclerView.addItemDecoration(new GridSpanDecoration(ViewUtil.dpToPx(6)));
        setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: me.tvspark.view.fragment.SearchFragment.4
            @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                SearchFragment.this.eJ();
            }
        });
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new EndlessOnScrollListener<VideoParcel>() { // from class: me.tvspark.view.fragment.SearchFragment.5
            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final Call<ResponseBody> Kkkkkkk(int i) {
                return ((SearchContract.Presenter) SearchFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchFragment.this.SI, SearchFragment.this.SJ, SearchFragment.this.baseUrl, SearchFragment.this.SK, i);
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.LayoutManager getLayoutManager() {
                return SearchFragment.this.getLayoutManager();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final SwipeRefreshLayout eC() {
                return SearchFragment.this.mRefreshLayout;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final List<VideoParcel> getItems() {
                return SearchFragment.this.items;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.Adapter getAdapter() {
                return SearchFragment.this.getAdapter();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseBody, i);
                ((SearchContract.Presenter) SearchFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchFragment.this.baseUrl, responseBody.string(), i);
            }
        });
        eJ();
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
        if (this.SH != null) {
            int intValue = this.QY.get(nativeExpressADView).intValue();
            SearchListAdapter searchListAdapter = this.SH;
            searchListAdapter.Cw.remove(intValue);
            searchListAdapter.notifyItemRemoved(intValue);
            searchListAdapter.notifyItemRangeChanged(0, searchListAdapter.Cw.size() - 1);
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

    @Override // me.tvspark.presenter.contract.SearchContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, int i) {
        this.Fv.eD();
        if ((i == 0 && !this.items.isEmpty() && list.isEmpty()) || list == null || list.isEmpty() || AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.SB, list)) {
            return;
        }
        this.SB.clear();
        this.SB.addAll(list);
        if (i == 0) {
            this.items.clear();
        }
        this.items.addAll(list);
        if (this.items != null && !this.items.isEmpty() && this.QX != null && !this.QX.isEmpty()) {
            onADLoaded(this.QX);
        }
        SearchListAdapter searchListAdapter = this.SH;
        List list2 = this.items;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        searchListAdapter.Cw.clear();
        searchListAdapter.Cw.addAll(list2);
        searchListAdapter.notifyDataSetChanged();
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ IPresenter cQ() {
        return new SearchPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchFragment searchFragment, int i, int i2) {
        if (searchFragment.QW != null || ViewUtil.Kkkkkkkkkkkk(i) == 0 || ViewUtil.Kkkkkkkkkkkk(i2) == 0) {
            return;
        }
        searchFragment.QW = new NativeExpressAD(searchFragment.Fe, new ADSize(ViewUtil.Kkkkkkkkkkkk(i), ViewUtil.Kkkkkkkkkkkk(i2) + 10), "1106432147", "1090055542102513", searchFragment);
        searchFragment.QW.setDownAPPConfirmPolicy(DownAPPConfirmPolicy.Default);
        searchFragment.QW.loadAD(searchFragment.QV);
    }
}
