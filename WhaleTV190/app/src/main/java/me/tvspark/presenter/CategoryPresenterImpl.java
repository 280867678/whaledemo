package me.tvspark.presenter;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.content.AnalyzeCategory;
import me.tvspark.presenter.contract.CategoryContract;
import okhttp3.ResponseBody;
import org.litepal.util.Const;
import retrofit2.Call;

/* loaded from: classes.dex */
public class CategoryPresenterImpl extends BasePresenterImpl<CategoryContract.View> implements CategoryContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.Presenter
    public final void Kkkkkkkkkkkkk(int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str = "none";
        if (WebSourceManager.di() != null) {
            str = WebSourceManager.di().getImgReferer();
            switch (i) {
                case 1:
                    arrayList.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonMovieName(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.1
                    }, new Feature[0]));
                    arrayList2.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonMovieId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.2
                    }, new Feature[0]));
                    break;
                case 2:
                    arrayList.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonTVName(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.3
                    }, new Feature[0]));
                    arrayList2.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonTVId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.4
                    }, new Feature[0]));
                    break;
                case 3:
                    arrayList.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonArtName(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.7
                    }, new Feature[0]));
                    arrayList2.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonArtId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.8
                    }, new Feature[0]));
                    break;
                case 4:
                    arrayList.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonAnimName(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.5
                    }, new Feature[0]));
                    arrayList2.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonAnimId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.6
                    }, new Feature[0]));
                    break;
            }
            arrayList4.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonAreaNameId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.9
            }, new Feature[0]));
            if (!TextUtils.isEmpty(WebSourceManager.di().getJsonAreaName())) {
                arrayList3.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonAreaName(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.10
                }, new Feature[0]));
            }
            if (arrayList3.isEmpty()) {
                arrayList3.addAll(arrayList4);
            }
            arrayList5.addAll((Collection) JSON.parseObject(WebSourceManager.di().getJsonYearNameId(), new TypeReference<List<String>>() { // from class: me.tvspark.presenter.CategoryPresenterImpl.11
            }, new Feature[0]));
        }
        ArrayList arrayList6 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                if (i2 < arrayList2.size()) {
                    GenreParcel genreParcel = new GenreParcel();
                    genreParcel.setName((String) arrayList.get(i2));
                    genreParcel.setLink((String) arrayList2.get(i2));
                    arrayList6.add(genreParcel);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            try {
                if (i3 < arrayList3.size()) {
                    GenreParcel genreParcel2 = new GenreParcel();
                    if (TextUtils.isEmpty((CharSequence) arrayList3.get(i3))) {
                        genreParcel2.setName("全部");
                    } else {
                        genreParcel2.setName((String) arrayList3.get(i3));
                    }
                    genreParcel2.setLink((String) arrayList4.get(i3));
                    arrayList7.add(genreParcel2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (int i4 = 0; i4 < arrayList5.size(); i4++) {
            try {
                GenreParcel genreParcel3 = new GenreParcel();
                if (TextUtils.isEmpty((CharSequence) arrayList5.get(i4))) {
                    genreParcel3.setName("全部");
                } else {
                    genreParcel3.setName((String) arrayList5.get(i4));
                }
                genreParcel3.setLink((String) arrayList5.get(i4));
                arrayList8.add(genreParcel3);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        ((CategoryContract.View) this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList6, arrayList7, arrayList8, str);
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, final boolean z, String str, final int i2) {
        new AnalyzeCategory(str, i, new AnalyzeCategory.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.CategoryPresenterImpl.12
            @Override // me.tvspark.model.content.AnalyzeCategory.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str2) {
                if (z) {
                    ((CategoryContract.View) CategoryPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwww(list);
                } else {
                    ((CategoryContract.View) CategoryPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, str2, i2);
                }
            }
        }).execute(new Void[0]);
    }

    @Override // me.tvspark.presenter.contract.CategoryContract.Presenter
    public final Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, GenreParcel genreParcel, GenreParcel genreParcel2, GenreParcel genreParcel3, int i2) {
        if (cK()) {
            return null;
        }
        String str = "";
        String str2 = "";
        String str3 = "";
        String str4 = "";
        switch (i) {
            case 1:
                str2 = WebSourceManager.di().getWebMovieUrlSpecial();
                str3 = WebSourceManager.di().getWebMovieUrlP1();
                str4 = WebSourceManager.di().getWebMovieUrlCommon();
                break;
            case 2:
                str2 = WebSourceManager.di().getWebTVUrlSpecial();
                str3 = WebSourceManager.di().getWebTVUrlP1();
                str4 = WebSourceManager.di().getWebTVUrlCommon();
                break;
            case 3:
                str2 = WebSourceManager.di().getWebArtUrlSpecial();
                str3 = WebSourceManager.di().getWebArtUrlP1();
                str4 = WebSourceManager.di().getWebArtUrlCommon();
                break;
            case 4:
                str2 = WebSourceManager.di().getWebAnimUrlSpecial();
                str3 = WebSourceManager.di().getWebAnimUrlP1();
                str4 = WebSourceManager.di().getWebAnimUrlCommon();
                break;
        }
        if (!TextUtils.isEmpty(str2)) {
            String str5 = "";
            String str6 = "";
            for (String str7 : str2.trim().split("\\*")) {
                String[] split = str7.split("@");
                String str8 = split[0];
                char c = 65535;
                int hashCode = str8.hashCode();
                if (hashCode != 3002509) {
                    if (hashCode != 3575610) {
                        if (hashCode == 3704893 && str8.equals("year")) {
                            c = 1;
                        }
                    } else if (str8.equals(Const.TableSchema.COLUMN_TYPE)) {
                        c = 0;
                    }
                } else if (str8.equals("area")) {
                    c = 2;
                }
                switch (c) {
                    case 0:
                        str5 = genreParcel.getLink();
                        break;
                    case 1:
                        str5 = genreParcel3.getLink();
                        break;
                    case 2:
                        str5 = genreParcel2.getLink();
                        break;
                }
                if (str5.equals(split[1])) {
                    str6 = split[2].replace("{type}", genreParcel.getLink()).replace("{year}", genreParcel3.getLink()).replace("{area}", genreParcel2.getLink()).replace("{page}", String.valueOf(i2));
                }
            }
            str = str6;
        }
        if (TextUtils.isEmpty(str) && i2 == 1 && !TextUtils.isEmpty(str3)) {
            str = str3.replace("{type}", genreParcel.getLink()).replace("{year}", genreParcel3.getLink()).replace("{area}", genreParcel2.getLink()).replace("{page}", String.valueOf(i2));
            return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.di().getWebSourceBaseUrl(), WebSourceManager.di().getHttpUserAgent()).get(str);
        }
        if (TextUtils.isEmpty(str)) {
            str = str4.replace("{type}", genreParcel.getLink()).replace("{year}", genreParcel3.getLink()).replace("{area}", genreParcel2.getLink()).replace("{page}", String.valueOf(i2));
        }
        return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.di().getWebSourceBaseUrl(), WebSourceManager.di().getHttpUserAgent()).get(str);
    }
}
