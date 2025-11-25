package me.tvspark.presenter.contract;

import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.bean.ResourceParcel;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public interface ResourceContract {

    /* loaded from: classes.dex */
    public interface Presenter extends IPresenter {
        void Kkkkkkkkkkk(String str);

        Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, int i);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ResponseBody responseBody, int i);
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str, int i);
    }
}
