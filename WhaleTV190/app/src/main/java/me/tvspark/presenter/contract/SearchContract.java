package me.tvspark.presenter.contract;

import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.bean.VideoParcel;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public interface SearchContract {

    /* loaded from: classes.dex */
    public interface Presenter extends IPresenter {
        Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, int i);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, int i);
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, int i);
    }
}
