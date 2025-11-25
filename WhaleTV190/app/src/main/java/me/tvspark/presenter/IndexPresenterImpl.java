package me.tvspark.presenter;

import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.IndexParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.content.AnalyzeIndex;
import me.tvspark.presenter.contract.IndexContract;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class IndexPresenterImpl extends BasePresenterImpl<IndexContract.View> implements IndexContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.IndexContract.Presenter
    public final Call<ResponseBody> dB() {
        if (cK()) {
            return null;
        }
        return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dg().getWebSourceBaseUrl(), WebSourceManager.dg().getHttpUserAgent()).get(WebSourceManager.dg().getWebIndexUrl());
    }

    @Override // me.tvspark.presenter.contract.IndexContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final boolean z, String str, final int i) {
        new AnalyzeIndex(str, new AnalyzeIndex.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.IndexPresenterImpl.1
            @Override // me.tvspark.model.content.AnalyzeIndex.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z2, List<IndexParcel> list, String str2) {
                if (z) {
                    ((IndexContract.View) IndexPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z2, list);
                } else {
                    ((IndexContract.View) IndexPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, str2, i);
                }
            }
        }).execute(new Void[0]);
    }
}
