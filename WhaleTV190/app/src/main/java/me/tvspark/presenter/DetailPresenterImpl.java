package me.tvspark.presenter;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import com.hpplay.link.HpplayLinkControl;
import com.tencent.sonic.sdk.SonicSession;
import java.util.HashMap;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.bean.VideoDetailParcel;
import me.tvspark.data.sql.VideoCollectData;
import me.tvspark.data.sql.VideoHistoryData;
import me.tvspark.data.sql.WebSourceSeasonData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.content.AnalyzeSeason;
import me.tvspark.presenter.contract.DetailContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.ToastUtils;
import me.tvspark.utils.wrapper.dialog.DialogParse;
import okhttp3.ResponseBody;
import org.litepal.crud.callback.CountCallback;
import org.litepal.crud.callback.FindCallback;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class DetailPresenterImpl extends BasePresenterImpl<DetailContract.View> implements DetailContract.Presenter {
    private String Ig = "";
    private HashMap<String, String> Ih = new HashMap<>();
    private HpplayLinkControl Ii;
    private WebSourceSeasonData Ij;

    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
        if (this.Ih != null) {
            this.Ih.clear();
        }
        if (this.Ii != null) {
            this.Ii.castDisconnectDevice();
        }
        CApplication.nowPlayListParcel.clear();
    }

    @Override // me.tvspark.presenter.contract.DetailContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, int i) {
        new VideoCollectData(this.Ij.getWebSourceBaseUrl(), this.Ij.getImgReferer(), this.Ij.getWebSourceSiteName(), str, str2, str3, str4, i, System.currentTimeMillis()).saveAsync().listen(null);
    }

    @Override // me.tvspark.presenter.contract.DetailContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (cK()) {
            return;
        }
        ((DetailContract.View) this.EX).dE();
        if (WebSourceManager.dh() == null) {
            WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DetailContract.View) this.EX).getContext(), false, false);
            return;
        }
        WebSourceManager.IIllllll(((DetailContract.View) this.EX).getContext());
        this.Ig = str2;
        if (!TextUtils.isEmpty(str) && !WebSourceManager.dh().getWebSourceBaseUrl().equals(str)) {
            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, new FindCallback<WebSourceSeasonData>() { // from class: me.tvspark.presenter.DetailPresenterImpl.1
                @Override // org.litepal.crud.callback.FindCallback
                public /* synthetic */ void onFinish(WebSourceSeasonData webSourceSeasonData) {
                    WebSourceSeasonData webSourceSeasonData2 = webSourceSeasonData;
                    if (webSourceSeasonData2 != null) {
                        DetailPresenterImpl.this.Ij = webSourceSeasonData2;
                        DetailPresenterImpl.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailPresenterImpl.this.Ij);
                        return;
                    }
                    ((DetailContract.View) DetailPresenterImpl.this.EX).dF();
                }
            });
            return;
        }
        this.Ij = WebSourceManager.dh();
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ij);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceSeasonData webSourceSeasonData) {
        if (cK()) {
            return;
        }
        BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(webSourceSeasonData.getWebSourceBaseUrl(), webSourceSeasonData.getHttpUserAgent()).get(this.Ig).enqueue(new AnonymousClass2(webSourceSeasonData));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: me.tvspark.presenter.DetailPresenterImpl$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements Callback<ResponseBody> {
        final /* synthetic */ WebSourceSeasonData Im;

        AnonymousClass2(WebSourceSeasonData webSourceSeasonData) {
            this.Im = webSourceSeasonData;
        }

        @Override // retrofit2.Callback
        public void onResponse(final Call<ResponseBody> call, Response<ResponseBody> response) {
            try {
                new AnalyzeSeason(response.body().string(), this.Im, new AnalyzeSeason.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.DetailPresenterImpl.2.1
                    @Override // me.tvspark.model.content.AnalyzeSeason.OnPostExecuteCallBack
                    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, VideoDetailParcel videoDetailParcel) {
                        if (z) {
                            ((DetailContract.View) DetailPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoDetailParcel);
                        } else {
                            AnonymousClass2.this.onFailure(call, new Throwable());
                        }
                    }
                }).execute(new Void[0]);
            } catch (Exception e) {
                e.printStackTrace();
                onFailure(call, e);
            }
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<ResponseBody> call, Throwable th) {
            th.printStackTrace();
            ((DetailContract.View) DetailPresenterImpl.this.EX).dF();
        }
    }

    @Override // me.tvspark.presenter.contract.DetailContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final String str, final int i, final String str2, final String str3, final String str4, final String str5) {
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ig, new CountCallback() { // from class: me.tvspark.presenter.DetailPresenterImpl.3
            @Override // org.litepal.crud.callback.CountCallback
            public void onFinish(int i2) {
                if (i2 != 0) {
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailPresenterImpl.this.Ig, str4, str5, System.currentTimeMillis());
                } else {
                    new VideoHistoryData(DetailPresenterImpl.this.Ij.getWebSourceBaseUrl(), DetailPresenterImpl.this.Ij.getImgReferer(), DetailPresenterImpl.this.Ij.getWebSourceSiteName(), str, str2, str3, DetailPresenterImpl.this.Ig, str5, i, str4, System.currentTimeMillis()).saveAsync().listen(null);
                }
            }
        });
        if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww((Activity) ((DetailContract.View) this.EX).getContext())) {
            ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(((DetailContract.View) this.EX).getContext(), str5);
        } else {
            ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DetailContract.View) this.EX).getContext(), str5, true);
        }
    }

    @Override // me.tvspark.presenter.contract.DetailContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list, final String str, final int i, final String str2, final String str3, String str4, final String str5) {
        if (CApplication.isGoWebPlay && !AppUtils.dS()) {
            ActivityJump.Wwwwwwwwwwwwwwwwwwww(((DetailContract.View) this.EX).getContext(), str5);
            return;
        }
        if (this.Ii == null) {
            this.Ii = HpplayLinkControl.getInstance();
        }
        int i2 = (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JL) == 0 && this.Ij.isCanIframe()) ? 1 : 2;
        CApplication.nowPlayListParcel.setData(list, i, i2);
        try {
            final String str6 = TextUtils.isEmpty(str4) ? "" : str4;
            if (this.Ih.containsKey(str5)) {
                new DialogParse((Activity) ((DetailContract.View) this.EX).getContext()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ij.getWebSourceBaseUrl(), this.Ih.get(str5), str, str5, this.Ig, str6, SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JL), this.Ii);
                return;
            }
            DialogParse dialogParse = new DialogParse((Activity) ((DetailContract.View) this.EX).getContext(), i2, this.Ij.getWebSourceBaseUrl(), this.Ig, str5, str, str6, SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JL), this.Ij.isCanIframe(), false, this.Ii);
            dialogParse.MZ = new DialogParse.DialogDismissCallback() { // from class: me.tvspark.presenter.DetailPresenterImpl.5
                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.DialogDismissCallback
                public final void onDismiss() {
                    ((DetailContract.View) DetailPresenterImpl.this.EX).dG();
                }
            };
            dialogParse.MY = new DialogParse.PaseResultDialogCallback() { // from class: me.tvspark.presenter.DetailPresenterImpl.4
                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse dialogParse2) {
                }

                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i3, String str7, boolean z) {
                    if (!z && str7.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                        DetailPresenterImpl.this.Ih.put(str5, str7);
                    }
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailPresenterImpl.this.Ig, new CountCallback() { // from class: me.tvspark.presenter.DetailPresenterImpl.4.1
                        @Override // org.litepal.crud.callback.CountCallback
                        public void onFinish(int i4) {
                            if (i4 != 0) {
                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetailPresenterImpl.this.Ig, str6, str5, System.currentTimeMillis());
                            } else {
                                new VideoHistoryData(DetailPresenterImpl.this.Ij.getWebSourceBaseUrl(), DetailPresenterImpl.this.Ij.getImgReferer(), DetailPresenterImpl.this.Ij.getWebSourceSiteName(), str, str2, str3, DetailPresenterImpl.this.Ig, str5, i, str6, System.currentTimeMillis()).saveAsync().listen(null);
                            }
                        }
                    });
                }
            };
            dialogParse.eu();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // me.tvspark.presenter.contract.DetailContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final String str, final String str2, final String str3, final String str4) {
        new AlertDialog.Builder(((DetailContract.View) this.EX).getContext()).setTitle("报错反馈").setMessage("强烈建议先搜索试试其他网站源能否播放！！仍旧发送报错反馈吗？").setPositiveButton("换源搜", new DialogInterface.OnClickListener() { // from class: me.tvspark.presenter.DetailPresenterImpl.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DetailContract.View) DetailPresenterImpl.this.EX).getContext(), str, false, false);
            }
        }).setNegativeButton("发送", new DialogInterface.OnClickListener() { // from class: me.tvspark.presenter.DetailPresenterImpl.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((Activity) ((DetailContract.View) DetailPresenterImpl.this.EX).getContext(), "报错反馈", str + "<br/>" + str2 + "<br/><br/>" + str3 + "<br/>" + str4, null, new AppUtils.EmailCallback() { // from class: me.tvspark.presenter.DetailPresenterImpl.6.1
                    @Override // me.tvspark.utils.AppUtils.EmailCallback
                    public final void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
                    }

                    @Override // me.tvspark.utils.AppUtils.EmailCallback
                    public final void start() {
                        ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DetailContract.View) DetailPresenterImpl.this.EX).getContext(), "已发送");
                    }
                });
            }
        }).create().show();
    }
}
