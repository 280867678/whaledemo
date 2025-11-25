package me.tvspark.presenter;

import android.text.TextUtils;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.content.AnalyzeCategory;
import me.tvspark.presenter.contract.NewestContract;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class NewestPresenterImpl extends BasePresenterImpl<NewestContract.View> implements NewestContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.NewestContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final boolean z, String str, final int i, int i2) {
        if (z && TextUtils.isEmpty(str)) {
            return;
        }
        new AnalyzeCategory(str, i2, new AnalyzeCategory.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.NewestPresenterImpl.1
            @Override // me.tvspark.model.content.AnalyzeCategory.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str2) {
                if (z) {
                    ((NewestContract.View) NewestPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwww(list);
                } else {
                    ((NewestContract.View) NewestPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, str2, i);
                }
            }
        }).execute(new Void[0]);
    }

    @Override // me.tvspark.presenter.contract.NewestContract.Presenter
    public final Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, int i) {
        String replace;
        if (cK()) {
            return null;
        }
        if (i == 1 && !TextUtils.isEmpty(str)) {
            replace = str.replace("{id1}", str3).replace("{id2}", str4).replace("{page}", String.valueOf(i));
        } else {
            replace = str2.replace("{id1}", str3).replace("{id2}", str4).replace("{page}", String.valueOf(i));
        }
        return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.di().getWebSourceBaseUrl(), WebSourceManager.di().getHttpUserAgent()).get(replace);
    }
}
