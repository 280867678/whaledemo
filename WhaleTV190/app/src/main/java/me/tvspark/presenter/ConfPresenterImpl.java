package me.tvspark.presenter;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.alibaba.fastjson.JSON;
import com.tencent.sonic.sdk.SonicSession;
import me.tvspark.CApplication;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.data.bean.VersionParcel;
import me.tvspark.presenter.contract.ConfContract;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.BuglyUtil;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.R;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class ConfPresenterImpl extends BasePresenterImpl<ConfContract.View> implements ConfContract.Presenter {
    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
    }

    @Override // me.tvspark.presenter.contract.ConfContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwww(final boolean z) {
        if (cK()) {
            return;
        }
        if (z) {
            BuglyUtil.dT();
        }
        BaseModelImpl.Wwwwwww(CApplication.CHECK_VERSION_URL).get(CApplication.CHECK_VERSION_URL).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.presenter.ConfPresenterImpl.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    final VersionParcel versionParcel = (VersionParcel) JSON.parseObject(response.body().string(), VersionParcel.class);
                    if (versionParcel != null) {
                        CApplication.versionParcel = versionParcel;
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.tvspark.presenter.ConfPresenterImpl.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (z) {
                                    ConfPresenterImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl.this, versionParcel, false);
                                } else {
                                    ConfPresenterImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl.this, versionParcel.getShareUrl());
                                }
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                th.printStackTrace();
            }
        });
    }

    @Override // me.tvspark.presenter.contract.ConfContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwww(final boolean z) {
        if (cK()) {
            return;
        }
        if (CApplication.versionParcel == null || z) {
            BaseModelImpl.Wwwwwww(CApplication.CHECK_VERSION_URL).get(CApplication.CHECK_VERSION_URL).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.presenter.ConfPresenterImpl.2
                @Override // retrofit2.Callback
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    try {
                        VersionParcel versionParcel = (VersionParcel) JSON.parseObject(response.body().string(), VersionParcel.class);
                        if (versionParcel != null) {
                            CApplication.versionParcel = versionParcel;
                            ConfPresenterImpl.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(versionParcel, z);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // retrofit2.Callback
                public void onFailure(Call<ResponseBody> call, Throwable th) {
                    th.printStackTrace();
                }
            });
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.versionParcel, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final VersionParcel versionParcel, boolean z) {
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(versionParcel);
        if (z) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: me.tvspark.presenter.ConfPresenterImpl.3
            @Override // java.lang.Runnable
            public void run() {
                ConfPresenterImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl.this, versionParcel);
                ConfPresenterImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl.this, versionParcel, true);
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionParcel versionParcel) {
        CApplication.isGoWebPlay = versionParcel.isGoWebPlay();
        CApplication.VIP_PARSE_URL = versionParcel.getVpUrl();
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JN, Integer.valueOf(versionParcel.getAd_type()));
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JO, Integer.valueOf(versionParcel.getData_type()));
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JP, versionParcel.getData_pic());
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JQ, versionParcel.getData_url());
        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JR, versionParcel.getHostIndex());
        if (versionParcel.getbWords() != null) {
            LitePalUtils.Kkkk(JSON.toJSONString(versionParcel.getbWords()));
        }
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl confPresenterImpl, final VersionParcel versionParcel, boolean z) {
        ((ConfContract.View) confPresenterImpl.EX).Wwwwwwwwwwwwwwwwwwwwwwww(false);
        if (versionParcel.getLatestVersionCode() > 0) {
            ((ConfContract.View) confPresenterImpl.EX).getContext();
            if (AppUtils.dQ() < versionParcel.getLatestVersionCode()) {
                String str = "新版本：" + versionParcel.getLatestVersionName();
                if (versionParcel.getChangelog() != null) {
                    str = str + "\n\n更新日志：\n\n" + versionParcel.getChangelog() + "\n";
                }
                new AlertDialog.Builder(((ConfContract.View) confPresenterImpl.EX).getContext()).setTitle("发现更新").setMessage(str).setNegativeButton("忽略", (DialogInterface.OnClickListener) null).setPositiveButton("去下载", new DialogInterface.OnClickListener() { // from class: me.tvspark.presenter.ConfPresenterImpl.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwww(((ConfContract.View) ConfPresenterImpl.this.EX).getContext(), versionParcel.getDownloadUrl());
                        dialogInterface.dismiss();
                    }
                }).create().show();
                return;
            }
        }
        if (z) {
            return;
        }
        Toast.makeText(((ConfContract.View) confPresenterImpl.EX).getContext(), "已是最新版本", 0).show();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl confPresenterImpl, String str) {
        ((ConfContract.View) confPresenterImpl.EX).Wwwwwwwwwwwwwwwwwwwwwwww(false);
        ActivityJump.Wwwwwwwwwwwwwwwwwwwww(((ConfContract.View) confPresenterImpl.EX).getContext(), ((ConfContract.View) confPresenterImpl.EX).getContext().getResources().getString(R.string.share_msg) + str);
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConfPresenterImpl confPresenterImpl, final VersionParcel versionParcel) {
        String str;
        ((ConfContract.View) confPresenterImpl.EX).Wwwwwwwwwwwwwwwwwwwwwwww(false);
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JS, 0);
        if (versionParcel.getnType().equals("wforce") || versionParcel.getnFlag() > Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JS, Integer.valueOf(versionParcel.getnFlag()));
            if (versionParcel.getnType().startsWith("wforce")) {
                str = "";
            } else if (versionParcel.getnType().startsWith("wdetail")) {
                str = "详情";
            } else {
                str = versionParcel.getnType().startsWith(SonicSession.OFFLINE_MODE_HTTP) ? "详情" : "确定";
            }
            final AlertDialog create = new AlertDialog.Builder(((ConfContract.View) confPresenterImpl.EX).getContext()).setTitle("通知").setMessage(versionParcel.getnContent()).setCancelable(!versionParcel.getnType().equals("wforce")).setPositiveButton(str, (DialogInterface.OnClickListener) null).create();
            create.show();
            create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.presenter.ConfPresenterImpl.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (versionParcel.getnType().startsWith("wforce")) {
                        return;
                    }
                    if (versionParcel.getnType().startsWith("wdetail")) {
                        if (TextUtils.isEmpty(versionParcel.getNoticeUrl())) {
                            ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConfContract.View) ConfPresenterImpl.this.EX).getContext(), "https://www.zybuluo.com/whaletv/note/1400779", false);
                        } else {
                            ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConfContract.View) ConfPresenterImpl.this.EX).getContext(), versionParcel.getNoticeUrl(), false);
                        }
                        create.dismiss();
                        return;
                    }
                    if (versionParcel.getnType().startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwww(((ConfContract.View) ConfPresenterImpl.this.EX).getContext(), versionParcel.getnType());
                    }
                    create.dismiss();
                }
            });
        }
    }
}
