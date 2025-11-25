package me.tvspark.presenter.contract;

import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.bean.IndexParcel;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public interface IndexContract {

    /* loaded from: classes.dex */
    public interface Presenter extends IPresenter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, int i);

        Call<ResponseBody> dB();
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<IndexParcel> list, String str, int i);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List<IndexParcel> list);
    }
}
