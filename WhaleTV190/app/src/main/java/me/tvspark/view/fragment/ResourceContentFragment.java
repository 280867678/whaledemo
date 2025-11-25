package me.tvspark.view.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import me.tvspark.adapter.ResourceListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.RecyclerFragment;
import me.tvspark.data.bean.ResourceParcel;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.ResourcePresenterImpl;
import me.tvspark.presenter.contract.ResourceContract;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.CacheTask;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.listener.EndlessOnScrollListener;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import retrofit2.Call;

/* loaded from: classes.dex */
public class ResourceContentFragment extends RecyclerFragment<ResourceParcel, RecyclerView.LayoutManager, ResourceContract.Presenter> implements NativeExpressAD.NativeExpressADListener, ResourceContract.View {
    private static final String TAG = "ResourceContentFragment";
    private NativeExpressAD QW;
    private List<NativeExpressADView> QX;
    private ResourceListAdapter Sz;
    private boolean HF = false;
    private String SA = "";
    private final int[] QU = {3, 8, 12, 17, 21};
    private final int QV = this.QU.length;
    private HashMap<NativeExpressADView, Integer> QY = new HashMap<>();
    private List<ResourceParcel> SB = new ArrayList();

    public static ResourceContentFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        ResourceContentFragment resourceContentFragment = new ResourceContentFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_string", str);
        bundle.putBoolean("key_boolean", z);
        resourceContentFragment.setArguments(bundle);
        return resourceContentFragment;
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.HF = arguments.getBoolean("key_boolean");
            if (this.HF) {
                this.SA = arguments.getString("key_string");
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Wwwwwwwwwwwwwwwwwww(z && !this.Fl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwww(boolean z) {
        if (this.Fk && this.mRefreshLayout != null && z) {
            if (this.SB != null) {
                this.SB.clear();
            }
            this.mRefreshLayout.setRefreshing(true);
            if (WebSourceManager.dj() == null) {
                this.Fl = false;
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, false, false);
                return;
            }
            WebSourceManager.IIllll(this.Fe);
            this.Fv.refresh();
        }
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

    public final void eK() {
        Wwwwwwwwwwwwwwwwwww(true);
    }

    public final void Illl(String str) {
        this.SA = str;
        if (this.Sz != null) {
            this.Sz.cI();
        }
        Wwwwwwwwwwwwwwwwwww(true);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mRecyclerView.setItemAnimator(null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.Fe);
        linearLayoutManager.setOrientation(1);
        setLayoutManager(linearLayoutManager);
        this.Sz = new ResourceListAdapter(this.items, this.Fe, this.HF, this.HF ? WebSourceManager.dj().getWebSourceBaseUrl() : "");
        setAdapter(this.Sz);
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        ADSize aDSize = new ADSize(-1, -2);
        if (this.QW == null) {
            this.QW = new NativeExpressAD(this.Fe, aDSize, "1106432147", "8070053542406636", this);
            this.QW.setDownAPPConfirmPolicy(DownAPPConfirmPolicy.Default);
            this.QW.loadAD(this.QV);
        }
        if (!this.HF) {
            new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IT, new CacheTask.OnPostExecuteCallBack() { // from class: me.tvspark.view.fragment.ResourceContentFragment.1
                @Override // me.tvspark.utils.CacheTask.OnPostExecuteCallBack
                public final void Kkkkkkkkk(String str) {
                    ((ResourceContract.Presenter) ResourceContentFragment.this.Fi).Kkkkkkkkkkk(str);
                }
            }).execute(new Void[0]);
        }
        setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: me.tvspark.view.fragment.ResourceContentFragment.2
            @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                ResourceContentFragment.this.Wwwwwwwwwwwwwwwwwww(true);
            }
        });
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new EndlessOnScrollListener<ResourceParcel>() { // from class: me.tvspark.view.fragment.ResourceContentFragment.3
            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final Call<ResponseBody> Kkkkkkk(int i) {
                return ((ResourceContract.Presenter) ResourceContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceContentFragment.this.HF, ResourceContentFragment.this.SA, i);
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.LayoutManager getLayoutManager() {
                return ResourceContentFragment.this.getLayoutManager();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final SwipeRefreshLayout eC() {
                return ResourceContentFragment.this.mRefreshLayout;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final List<ResourceParcel> getItems() {
                return ResourceContentFragment.this.items;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.Adapter getAdapter() {
                return ResourceContentFragment.this.getAdapter();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseBody, i);
                ((ResourceContract.Presenter) ResourceContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceContentFragment.this.HF, responseBody, i);
            }
        });
        if (!this.HF || this.Fl) {
            return;
        }
        Wwwwwwwwwwwwwwwwwww(true);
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
            if (i2 < this.QU.length && (i = this.QU[i2]) < this.items.size() && !((ResourceParcel) this.items.get(i)).isADPos) {
                this.QY.put(this.QX.get(i2), Integer.valueOf(i));
                ResourceParcel resourceParcel = new ResourceParcel();
                resourceParcel.setADPos(true);
                resourceParcel.setNativeExpressADView(this.QX.get(i2));
                this.items.add(i, resourceParcel);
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
        if (this.Sz != null) {
            int intValue = this.QY.get(nativeExpressADView).intValue();
            ResourceListAdapter resourceListAdapter = this.Sz;
            resourceListAdapter.Cw.remove(intValue);
            resourceListAdapter.notifyItemRemoved(intValue);
            resourceListAdapter.notifyItemRangeChanged(0, resourceListAdapter.Cw.size() - 1);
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
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_DOWNLOAD)) {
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

    @Override // me.tvspark.presenter.contract.ResourceContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list) {
        this.items.addAll(list);
        if (this.QX != null && !this.QX.isEmpty()) {
            onADLoaded(this.QX);
        }
        if (WebSourceManager.dj() != null) {
            this.Sz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items, WebSourceManager.dj().getWebSourceBaseUrl());
        }
    }

    @Override // me.tvspark.presenter.contract.ResourceContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str, int i) {
        this.Fv.eD();
        this.Fl = true;
        if ((i != 0 || this.items.isEmpty() || !list.isEmpty()) && !list.isEmpty()) {
            if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.SB, list)) {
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
            this.Sz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items, WebSourceManager.dj().getWebSourceBaseUrl());
        }
        if (this.HF || TextUtils.isEmpty(str) || list.isEmpty() || i != 0) {
            return;
        }
        new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IT, str).execute(new Void[0]);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ IPresenter cQ() {
        return new ResourcePresenterImpl();
    }
}
