package me.tvspark.view.fragment;

import android.os.Bundle;
//import androidx.annotation.Nullable;
import androidx.annotation.Nullable;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.IndexListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.RecyclerFragment;
import me.tvspark.data.bean.IndexParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.model.WebSourceManager;
import me.tvspark.presenter.IndexPresenterImpl;
import me.tvspark.presenter.contract.IndexContract;
import me.tvspark.utils.CacheTask;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.listener.EndlessOnScrollListener;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import retrofit2.Call;

/* loaded from: classes.dex */
public class IndexFragment extends RecyclerFragment<IndexParcel, RecyclerView.LayoutManager, IndexContract.Presenter> implements NativeExpressAD.NativeExpressADListener, IndexContract.View {
    private static final String TAG = "IndexFragment";
    private NativeExpressAD QW;
    private List<NativeExpressADView> QX;
    private IndexListAdapter Ro;
    private List<IndexParcel> Rp = new ArrayList();
    private String imgReferer = "none";

    public static IndexFragment eH() {
        return new IndexFragment();
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        Wwwwwwwwwwwwwwwwwww(z && !this.Fl);
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.Fk || this.Ro == null) {
            return;
        }
        this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwww(false);
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.Ro != null) {
            this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwww(true);
        }
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mRecyclerView.setItemAnimator(null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.Fe);
        linearLayoutManager.setOrientation(1);
        setLayoutManager(linearLayoutManager);
        IndexListAdapter indexListAdapter = new IndexListAdapter(this.Fe, new ArrayList());
        indexListAdapter.Du = new IndexListAdapter.MoreClickListener() { // from class: me.tvspark.view.fragment.IndexFragment.1
            @Override // me.tvspark.adapter.IndexListAdapter.MoreClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IndexParcel indexParcel) {
                switch (indexParcel.getType()) {
                    case 1:
                        ((MainFragment) IndexFragment.this.getParentFragment()).Kkkk(1);
                        return;
                    case 2:
                        ((MainFragment) IndexFragment.this.getParentFragment()).Kkkk(2);
                        return;
                    case 3:
                        ((MainFragment) IndexFragment.this.getParentFragment()).Kkkk(3);
                        return;
                    case 4:
                        ((MainFragment) IndexFragment.this.getParentFragment()).Kkkk(4);
                        return;
                    default:
                        return;
                }
            }
        };
        this.Ro = indexListAdapter;
        setAdapter(this.Ro);
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        if (this.QW == null) {
            this.QW = new NativeExpressAD(this.Fe, new ADSize(-1, -2), "1106432147", "1020154552809591", this);
            this.QW.loadAD(1);
        }
        new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IS, new CacheTask.OnPostExecuteCallBack() { // from class: me.tvspark.view.fragment.IndexFragment.2
            @Override // me.tvspark.utils.CacheTask.OnPostExecuteCallBack
            public final void Kkkkkkkkk(String str) {
                ((IndexContract.Presenter) IndexFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, str, 0);
            }
        }).execute(new Void[0]);
        setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: me.tvspark.view.fragment.IndexFragment.3
            @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                IndexFragment.this.Wwwwwwwwwwwwwwwwwww(true);
            }
        });
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new EndlessOnScrollListener<IndexParcel>() { // from class: me.tvspark.view.fragment.IndexFragment.4
            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final boolean eE() {
                return false;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final Call<ResponseBody> Kkkkkkk(int i) {
                return ((IndexContract.Presenter) IndexFragment.this.Fi).dB();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.LayoutManager getLayoutManager() {
                return IndexFragment.this.getLayoutManager();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final SwipeRefreshLayout eC() {
                return IndexFragment.this.mRefreshLayout;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final List<IndexParcel> getItems() {
                return IndexFragment.this.items;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.Adapter getAdapter() {
                return IndexFragment.this.getAdapter();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseBody, i);
                ((IndexContract.Presenter) IndexFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, responseBody.string(), i);
            }
        });
        Wwwwwwwwwwwwwwwwwww(!this.Fl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwww(boolean z) {
        if (this.Fk && z) {
            this.mRefreshLayout.setRefreshing(true);
            if (WebSourceManager.dg() == null) {
                this.Fl = false;
                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, false, false);
                return;
            }
            this.imgReferer = WebSourceManager.dg().getImgReferer();
            WebSourceManager.IIlllllll(this.Fe);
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

    @Override // com.qq.e.ads.AbstractAD.BasicADListener
    public void onNoAD(AdError adError) {
        String.format("onNoAD, error code: %d, error msg: %s", Integer.valueOf(adError.getErrorCode()), adError.getErrorMsg());
    }

    @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
    public void onADLoaded(List<NativeExpressADView> list) {
        new StringBuilder("onADLoaded: ").append(list.size());
        if (list.isEmpty()) {
            return;
        }
        this.QX = list;
        if (this.Rp == null || this.Rp.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.Rp.size(); i++) {
            if (this.Rp.get(i).getType() == -1) {
                if (this.Rp.get(i).getVideoList().size() > 1) {
                    if (this.Rp.get(i).getVideoList().get(1).isADPos) {
                        return;
                    }
                    VideoParcel videoParcel = new VideoParcel();
                    videoParcel.setADPos(true);
                    videoParcel.setNativeExpressADView(this.QX.get(0));
                    videoParcel.setTitle("广告了解一下啊");
                    this.Rp.get(i).getVideoList().add(1, videoParcel);
                    this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rp, this.imgReferer);
                    return;
                } else if (this.Rp.get(i).getVideoList().size() == 0) {
                    VideoParcel videoParcel2 = new VideoParcel();
                    videoParcel2.setADPos(true);
                    videoParcel2.setNativeExpressADView(this.QX.get(0));
                    videoParcel2.setTitle("广告了解一下啊");
                    this.Rp.get(i).getVideoList().add(0, videoParcel2);
                    this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rp, this.imgReferer);
                    return;
                } else {
                    return;
                }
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

    @Override // me.tvspark.presenter.contract.IndexContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List<IndexParcel> list) {
        if (z) {
            this.Rp = list;
            if (this.QX != null && !this.QX.isEmpty()) {
                onADLoaded(this.QX);
            }
            this.Fv.NX = true;
            this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rp, this.imgReferer);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceDownload(ReqWebSourceEvent reqWebSourceEvent) {
        if (reqWebSourceEvent.Fx.equals(CApplication.URL_WEB_SOURCE_INDEX)) {
            if (reqWebSourceEvent.isSuccess) {
                Wwwwwwwwwwwwwwwwwww(!this.Fl);
            } else {
                this.mRefreshLayout.setRefreshing(false);
            }
        }
    }

    @Override // me.tvspark.presenter.contract.IndexContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<IndexParcel> list, String str, int i) {
        this.Fv.eD();
        this.Fl = true;
        this.Rp = list;
        if (this.Ro.getItemCount() == 0 || !this.Rp.isEmpty()) {
            if (this.QX != null && !this.QX.isEmpty()) {
                onADLoaded(this.QX);
            }
            this.Ro.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Rp, this.imgReferer);
        }
        if (TextUtils.isEmpty(str) || list.isEmpty() || i != 0) {
            return;
        }
        new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IS, str).execute(new Void[0]);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ IPresenter cQ() {
        return new IndexPresenterImpl();
    }
}
