package me.tvspark.presenter;

import android.text.TextUtils;
import com.hpplay.link.HpplayLinkControl;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.bean.LiveParcel;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.model.content.AnalyzeLive;
import me.tvspark.presenter.contract.LiveContract;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.dialog.DialogParse;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class LivePresenterImpl extends BasePresenterImpl<LiveContract.View> implements LiveContract.Presenter {
    private WebSourceLiveData HS;
    private String IB = "";
    private List<LiveParcel> IC = new ArrayList();
    private HpplayLinkControl Ii;

    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
        if (this.Ii != null) {
            this.Ii.castDisconnectDevice();
        }
    }

    @Override // me.tvspark.presenter.contract.LiveContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceLiveData webSourceLiveData) {
        this.HS = webSourceLiveData;
        if (this.Ii == null) {
            this.Ii = HpplayLinkControl.getInstance();
        }
        if (this.IC == null || this.IC.isEmpty()) {
            Kkkkkkkkkkkk(webSourceLiveData.getWebSourceBaseUrl());
        }
    }

    public final void Kkkkkkkkkkkk(String str) {
        if (cK()) {
            return;
        }
        if (TextUtils.isEmpty(this.IB)) {
            ((LiveContract.View) this.EX).dH();
        } else {
            ((LiveContract.View) this.EX).dJ();
        }
        BaseModelImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.HS.getWebSourceBaseUrl(), this.HS.getHttpUserAgent()).get(str).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.presenter.LivePresenterImpl.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                new AnalyzeLive(((LiveContract.View) LivePresenterImpl.this.EX).getContext(), LivePresenterImpl.this.HS, LivePresenterImpl.this.IB, response, new AnalyzeLive.OnPostExecuteCallBack() { // from class: me.tvspark.presenter.LivePresenterImpl.1.1
                    @Override // me.tvspark.model.content.AnalyzeLive.OnPostExecuteCallBack
                    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List<LiveParcel> list, String str2) {
                        try {
                            if (LivePresenterImpl.this.HS.isAllGeted()) {
                                LivePresenterImpl.this.IC.clear();
                                LivePresenterImpl.this.IC.addAll(list);
                                if (str2.equals(LivePresenterImpl.this.IB)) {
                                    LivePresenterImpl.this.IB = list.get(0).getChanelName();
                                    ((LiveContract.View) LivePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LivePresenterImpl.this.IB, LivePresenterImpl.this.IC, list.get(0).getEpisodeList());
                                }
                            } else if (z && !TextUtils.isEmpty(str2)) {
                                for (int i = 0; i < LivePresenterImpl.this.IC.size(); i++) {
                                    if (((LiveParcel) LivePresenterImpl.this.IC.get(i)).getChanelName().equals(str2)) {
                                        ((LiveParcel) LivePresenterImpl.this.IC.get(i)).setEpisodeList(list);
                                        if (str2.equals(LivePresenterImpl.this.IB)) {
                                            ((LiveContract.View) LivePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LivePresenterImpl.this.IB, LivePresenterImpl.this.IC, list);
                                            return;
                                        } else {
                                            ((LiveContract.View) LivePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwww(LivePresenterImpl.this.IC);
                                            return;
                                        }
                                    }
                                }
                            } else if (list != null && !list.isEmpty()) {
                                LivePresenterImpl.this.IC.clear();
                                LivePresenterImpl.this.IC.addAll(list);
                                if (str2.equals(LivePresenterImpl.this.IB)) {
                                    LivePresenterImpl.this.IB = list.get(0).getChanelName();
                                    ((LiveContract.View) LivePresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LivePresenterImpl.this.IB, LivePresenterImpl.this.IC);
                                    LivePresenterImpl.this.Kkkkkkkkkkkk(list.get(0).getChanelUrl());
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (LivePresenterImpl.this.HS.isAllGeted()) {
                                ((LiveContract.View) LivePresenterImpl.this.EX).dI();
                            } else if (TextUtils.isEmpty(str2)) {
                                ((LiveContract.View) LivePresenterImpl.this.EX).dI();
                            } else {
                                ((LiveContract.View) LivePresenterImpl.this.EX).dK();
                            }
                        }
                    }
                }).execute(new Void[0]);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                th.printStackTrace();
                if (LivePresenterImpl.this.HS.isAllGeted()) {
                    ((LiveContract.View) LivePresenterImpl.this.EX).dI();
                } else if (TextUtils.isEmpty(LivePresenterImpl.this.IB)) {
                    ((LiveContract.View) LivePresenterImpl.this.EX).dI();
                } else {
                    ((LiveContract.View) LivePresenterImpl.this.EX).dK();
                }
            }
        });
    }

    @Override // me.tvspark.presenter.contract.LiveContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveParcel liveParcel) {
        this.IB = liveParcel.getChanelName();
        if (liveParcel.getEpisodeList().isEmpty()) {
            ((LiveContract.View) this.EX).Kkkkkkkkkk(this.IB);
            Kkkkkkkkkkkk(liveParcel.getChanelUrl());
            return;
        }
        ((LiveContract.View) this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.IB, this.IC, liveParcel.getEpisodeList());
    }

    @Override // me.tvspark.presenter.contract.LiveContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveParcel liveParcel) {
        DialogParse dialogParse = new DialogParse((BaseActivity) ((LiveContract.View) this.EX).getContext(), 2, this.HS.getWebSourceBaseUrl(), liveParcel.getChanelUrl(), liveParcel.getChanelUrl(), liveParcel.getChanelName(), "直播", SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JM), false, true, this.Ii);
        dialogParse.MZ = new DialogParse.DialogDismissCallback() { // from class: me.tvspark.presenter.LivePresenterImpl.2
            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.DialogDismissCallback
            public final void onDismiss() {
                ((LiveContract.View) LivePresenterImpl.this.EX).dL();
            }
        };
        dialogParse.eu();
    }
}
