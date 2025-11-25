package me.tvspark.presenter.contract;

import java.util.List;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.VideoParcel;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public interface CategoryContract {

    /* loaded from: classes.dex */
    public interface Presenter extends IPresenter {
        void Kkkkkkkkkkkkk(int i);

        Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, GenreParcel genreParcel, GenreParcel genreParcel2, GenreParcel genreParcel3, int i2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, boolean z, String str, int i2);
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str, int i);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<GenreParcel> list, List<GenreParcel> list2, List<GenreParcel> list3, String str);
    }
}
