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
import java.util.HashMap;
import java.util.List;
import me.tvspark.adapter.OtherListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.RecyclerFragment;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.presenter.NewestPresenterImpl;
import me.tvspark.presenter.contract.NewestContract;
import me.tvspark.utils.CacheTask;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.utils.wrapper.listener.EndlessOnScrollListener;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class NewestContentFragment extends RecyclerFragment<VideoParcel, RecyclerView.LayoutManager, NewestContract.Presenter> implements NativeExpressAD.NativeExpressADListener, NewestContract.View {
    private static final String TAG = "NewestContentFragment";
    private NativeExpressAD QW;
    private List<NativeExpressADView> QX;
    private OtherListAdapter Sk;
    private String Sl;
    private String Sm;
    private String Sn;
    private String So;
    private String Sp;
    private int type;
    private final int[] QU = {3, 8, 12, 17, 21, 27, 34, 41};
    private final int QV = this.QU.length;
    private HashMap<NativeExpressADView, Integer> QY = new HashMap<>();
    private String imgReferer = "none";

    public static NewestContentFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        NewestContentFragment newestContentFragment = new NewestContentFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_string", str);
        bundle.putString("key_string_one", str2);
        bundle.putString("key_string_two", str3);
        bundle.putString("key_string_three", str4);
        bundle.putString("key_string_4", str5);
        bundle.putString("key_string_5", str6);
        bundle.putInt("key_integer", i);
        newestContentFragment.setArguments(bundle);
        return newestContentFragment;
    }

    @Override // me.tvspark.common.view.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.Sl = arguments.getString("key_string");
            this.Sm = arguments.getString("key_string_one");
            this.Sn = arguments.getString("key_string_two");
            this.So = arguments.getString("key_string_three");
            this.Sp = arguments.getString("key_string_4");
            this.imgReferer = arguments.getString("key_string_5");
            this.type = arguments.getInt("key_integer");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        if (getUserVisibleHint() && this.Fk) {
            this.mRecyclerView.smoothScrollToPosition(0);
            this.mRefreshLayout.setRefreshing(true);
            this.Fv.refresh();
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, String str2, String str3, String str4, String str5, int i) {
        this.Sl = str;
        this.Sm = str2;
        this.Sn = str3;
        this.So = str4;
        this.Sp = str5;
        this.type = i;
        if (z) {
            eJ();
        } else if (this.Sk.getItemCount() == 0) {
            eJ();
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

    @Override // me.tvspark.common.view.BaseFragment
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.mRecyclerView.setItemAnimator(null);
        setLayoutManager(new GridLayoutManager(this.Fe, 3));
        OtherListAdapter otherListAdapter = new OtherListAdapter(true, this.items, this.Fe, false, this.imgReferer);
        otherListAdapter.Ei = new OtherListAdapter.GetedIMGWidthHeightCallback() { // from class: me.tvspark.view.fragment.NewestContentFragment.1
            @Override // me.tvspark.adapter.OtherListAdapter.GetedIMGWidthHeightCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2) {
                NewestContentFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewestContentFragment.this, i, i2);
            }
        };
        this.Sk = otherListAdapter;
        setAdapter(this.Sk);
        new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IR, new CacheTask.OnPostExecuteCallBack() { // from class: me.tvspark.view.fragment.NewestContentFragment.2
            @Override // me.tvspark.utils.CacheTask.OnPostExecuteCallBack
            public final void Kkkkkkkkk(String str) {
                ((NewestContract.Presenter) NewestContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, str, 0, NewestContentFragment.this.type);
            }
        }).execute(new Void[0]);
        this.mRecyclerView.addItemDecoration(new GridSpanDecoration(ViewUtil.dpToPx(6)));
        setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: me.tvspark.view.fragment.NewestContentFragment.3
            @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public void onRefresh() {
                NewestContentFragment.this.eJ();
            }
        });
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new EndlessOnScrollListener<VideoParcel>() { // from class: me.tvspark.view.fragment.NewestContentFragment.4
            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final Call<ResponseBody> Kkkkkkk(int i) {
                NewestContract.Presenter presenter = (NewestContract.Presenter) NewestContentFragment.this.Fi;
                String unused = NewestContentFragment.this.Sl;
                return presenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewestContentFragment.this.Sm, NewestContentFragment.this.Sn, NewestContentFragment.this.So, NewestContentFragment.this.Sp, i);
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.LayoutManager getLayoutManager() {
                return NewestContentFragment.this.getLayoutManager();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final SwipeRefreshLayout eC() {
                return NewestContentFragment.this.mRefreshLayout;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final List<VideoParcel> getItems() {
                return NewestContentFragment.this.items;
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final RecyclerView.Adapter getAdapter() {
                return NewestContentFragment.this.getAdapter();
            }

            @Override // me.tvspark.utils.wrapper.listener.BasicOnScrollListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody, int i) throws Exception {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseBody, i);
                ((NewestContract.Presenter) NewestContentFragment.this.Fi).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, responseBody.string(), i, NewestContentFragment.this.type);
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
        if (this.Sk != null) {
            int intValue = this.QY.get(nativeExpressADView).intValue();
            OtherListAdapter otherListAdapter = this.Sk;
            otherListAdapter.Cw.remove(intValue);
            otherListAdapter.notifyItemRemoved(intValue);
            otherListAdapter.notifyItemRangeChanged(0, otherListAdapter.Cw.size() - 1);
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

    @Override // me.tvspark.presenter.contract.NewestContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list) {
        this.items.addAll(list);
        if (this.QX != null && !this.QX.isEmpty()) {
            onADLoaded(this.QX);
        }
        this.Sk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items);
    }

    @Override // me.tvspark.presenter.contract.NewestContract.View
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str, int i) {
        this.Fv.eD();
        if ((i != 0 || this.items.isEmpty() || !list.isEmpty()) && list != null && !list.isEmpty()) {
            if (i == 0) {
                this.items.clear();
            }
            this.items.addAll(list);
            if (this.items != null && !this.items.isEmpty() && this.QX != null && !this.QX.isEmpty()) {
                onADLoaded(this.QX);
            }
            this.Sk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.items);
        }
        if (TextUtils.isEmpty(str) || list.isEmpty() || i != 0) {
            return;
        }
        new CacheTask(this.Fe).Wwwwwwwwwwwwwwwwwwwwwwww(CacheTask.IR, str).execute(new Void[0]);
    }

    @Override // me.tvspark.common.view.BaseFragment
    public final /* synthetic */ IPresenter cQ() {
        return new NewestPresenterImpl();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewestContentFragment newestContentFragment, int i, int i2) {
        if (newestContentFragment.QW != null || ViewUtil.Kkkkkkkkkkkk(i) == 0 || ViewUtil.Kkkkkkkkkkkk(i2) == 0) {
            return;
        }
        newestContentFragment.QW = new NativeExpressAD(newestContentFragment.Fe, new ADSize(ViewUtil.Kkkkkkkkkkkk(i), ViewUtil.Kkkkkkkkkkkk(i2) + 10), "1106432147", "1090055542102513", newestContentFragment);
        newestContentFragment.QW.setDownAPPConfirmPolicy(DownAPPConfirmPolicy.Default);
        newestContentFragment.QW.loadAD(newestContentFragment.QV);
    }
}
