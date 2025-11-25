package me.tvspark.presenter;

import android.text.TextUtils;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.model.content.AnalyzeSearch;
import me.tvspark.presenter.contract.SearchContract;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class SearchPresenterImpl extends BasePresenterImpl<SearchContract.View> implements SearchContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.SearchContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, final int i) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        new AnalyzeSearch(str, str2, new AnalyzeSearch.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.SearchPresenterImpl.1
            @Override // me.tvspark.model.content.AnalyzeSearch.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list) {
                ((SearchContract.View) SearchPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, i);
            }
        }).execute(new Void[0]);
    }

    @Override // me.tvspark.presenter.contract.SearchContract.Presenter
    public final Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, int i) {
        if (cK()) {
            return null;
        }
        return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(str3, str4).get(str.replace("{search}", str2).replace("{page}", String.valueOf(i)));
    }
}
