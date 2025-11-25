package me.tvspark.presenter;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.ResourceParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.content.AnalyzeDownload;
import me.tvspark.presenter.contract.ResourceContract;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* loaded from: classes.dex */
public class ResourcePresenterImpl extends BasePresenterImpl<ResourceContract.View> implements ResourceContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.ResourceContract.Presenter
    public final void Kkkkkkkkkkk(String str) {
        new AnalyzeDownload(str, new AnalyzeDownload.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.ResourcePresenterImpl.1
            @Override // me.tvspark.model.content.AnalyzeDownload.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str2) {
                ((ResourceContract.View) ResourcePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwww(list);
            }
        }).execute(new Void[0]);
    }

    @Override // me.tvspark.presenter.contract.ResourceContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ResponseBody responseBody, final int i) {
        new AnalyzeDownload(responseBody, i, z, new AnalyzeDownload.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.ResourcePresenterImpl.2
            @Override // me.tvspark.model.content.AnalyzeDownload.OnPostExecuteCallBack
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str) {
                ((ResourceContract.View) ResourcePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list, str, i);
            }
        }).execute(new Void[0]);
    }

    @Override // me.tvspark.presenter.contract.ResourceContract.Presenter
    public final Call<ResponseBody> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, int i) {
        String replace;
        String replace2;
        String encode;
        if (cK()) {
            return null;
        }
        if (z) {
            String webSearchListUrlP1 = WebSourceManager.dj().getWebSearchListUrlP1();
            String webSearchListUrl = WebSourceManager.dj().getWebSearchListUrl();
            if (!TextUtils.isEmpty(WebSourceManager.dj().getSearchPostFix())) {
                if (!TextUtils.isEmpty(WebSourceManager.dj().getCharset())) {
                    try {
                        encode = URLEncoder.encode(str, WebSourceManager.dj().getCharset());
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                    MediaType parse = MediaType.parse("text");
                    return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dj().getWebSourceBaseUrl(), WebSourceManager.dj().getHttpUserAgent()).searchDownloadResource(webSearchListUrl, RequestBody.create(parse, WebSourceManager.dj().getSearchPostFix() + encode));
                }
                encode = str;
                MediaType parse2 = MediaType.parse("text");
                return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dj().getWebSourceBaseUrl(), WebSourceManager.dj().getHttpUserAgent()).searchDownloadResource(webSearchListUrl, RequestBody.create(parse2, WebSourceManager.dj().getSearchPostFix() + encode));
            }
            if (i == 1 && !TextUtils.isEmpty(webSearchListUrlP1)) {
                replace2 = webSearchListUrlP1.replace("{search}", str).replace("{page}", String.valueOf(i));
            } else {
                replace2 = webSearchListUrl.replace("{search}", str).replace("{page}", String.valueOf(i));
            }
            return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dj().getWebSourceBaseUrl(), WebSourceManager.dj().getHttpUserAgent()).get(replace2);
        }
        String webIndexListUrlP1 = WebSourceManager.dj().getWebIndexListUrlP1();
        String webIndexListUrl = WebSourceManager.dj().getWebIndexListUrl();
        if (i == 1 && !TextUtils.isEmpty(webIndexListUrlP1)) {
            replace = webIndexListUrlP1.replace("{page}", String.valueOf(i));
        } else {
            replace = webIndexListUrl.replace("{page}", String.valueOf(i));
        }
        return BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceManager.dj().getWebSourceBaseUrl(), WebSourceManager.dj().getHttpUserAgent()).get(replace);
    }
}
