package me.tvspark.utils.wrapper.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.hpplay.callback.HpplayWindowPlayCallBack;
import com.hpplay.link.HpplayLinkControl;
import com.tencent.sonic.sdk.SonicSession;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.ParsingAdapter;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.ToastUtils;
import me.tvspark.utils.UIUtil;
import me.tvspark.utils.wifitransfer.Defaults;
import me.tvspark.utils.wifitransfer.ServerRunner;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.utils.wrapper.dialog.GoWebUrl;
import me.tvspark.R;

/* loaded from: classes.dex */
public class DialogParse {
    private HpplayLinkControl Ii;
    private View MH;
    private Dialog MI;
    private Activity MJ;
    private AdViewBanner MX;
    public PaseResultDialogCallback MY;
    public DialogDismissCallback MZ;
    public PlayerOperateCallback Na;
    private String Nb;
    private String Nc;
    private String Nd;
    private String Ne;
    private String Nf;
    private String Ng;
    private int Nh;
    private boolean Ni;
    private boolean Nj;
    private PaseResultSnifferCallback Nk;
    private GoIframe Nl;
    private GoWebUrl Nm;
    private List<String> Nn;
    private ParsingAdapter No;
    private String baseUrl;
    private String detailUrl;
    private String episodeNum;
    private String episodeUrl;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    private boolean isCanIframe;
    @BindView(R.id.llyt_pc_play)
    LinearLayout llytPcPlay;
    private HpplayWindowPlayCallBack mHpplayWindowPlayCallBack;
    @BindView(R.id.rv_progress)
    RecyclerView rvProgress;
    private int snifferType;
    @BindView(R.id.tv_dialog_title)
    TextView tvDialogTitle;
    @BindView(R.id.tv_ip)
    TextView tvIp;
    private String videoTitle;

    /* loaded from: classes.dex */
    public interface DialogDismissCallback {
        void onDismiss();
    }

    /* loaded from: classes.dex */
    public interface PaseResultDialogCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, String str, boolean z);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse dialogParse);
    }

    /* loaded from: classes.dex */
    public interface PaseResultSnifferCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, String str);

        void ey();
    }

    /* loaded from: classes.dex */
    public interface PlayerOperateCallback {
        void dC();

        void dD();
    }

    public DialogParse(Activity activity) {
        this.snifferType = 2;
        this.videoTitle = "";
        this.episodeNum = "";
        this.detailUrl = "";
        this.baseUrl = "";
        this.Nb = "嗅探中";
        this.Nc = "嗅探失败";
        this.Nd = "嗅探完";
        this.Ne = "需校对";
        this.Nf = "开始网页嗅探...";
        this.Ng = "开始网页嗅探...";
        this.Ni = false;
        this.mHpplayWindowPlayCallBack = null;
        this.MJ = activity;
        this.MH = LayoutInflater.from(activity).inflate(R.layout.dialog_air_play, (ViewGroup) null);
        ButterKnife.bind(this, this.MH);
        es();
        et();
        ev();
    }

    public DialogParse(Activity activity, int i, String str, String str2, String str3, String str4, String str5, int i2, boolean z, boolean z2, HpplayLinkControl hpplayLinkControl) {
        this.snifferType = 2;
        this.videoTitle = "";
        this.episodeNum = "";
        this.detailUrl = "";
        this.baseUrl = "";
        this.Nb = "嗅探中";
        this.Nc = "嗅探失败";
        this.Nd = "嗅探完";
        this.Ne = "需校对";
        this.Nf = "开始网页嗅探...";
        this.Ng = "开始网页嗅探...";
        this.Ni = false;
        this.mHpplayWindowPlayCallBack = null;
        this.MJ = activity;
        this.detailUrl = str2;
        this.baseUrl = str;
        this.isCanIframe = z;
        this.videoTitle = str4;
        this.episodeNum = str5;
        this.episodeUrl = str3;
        this.Nh = i2;
        this.Ii = hpplayLinkControl;
        this.snifferType = i;
        this.Nj = z2;
        if (i2 == 8) {
            if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity)) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(activity, str3);
                return;
            } else {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity, str3, true);
                return;
            }
        }
        this.MH = LayoutInflater.from(activity).inflate(R.layout.dialog_air_play, (ViewGroup) null);
        ButterKnife.bind(this, this.MH);
        es();
        et();
        ev();
    }

    private void es() {
        this.Nl = new GoIframe(this.MJ, this.baseUrl, this.detailUrl, this.episodeUrl, this.videoTitle, this.episodeNum, this.Nh, this.isCanIframe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void et() {
        this.Nm = new GoWebUrl(this.MJ, this.episodeUrl, this.videoTitle, this.episodeNum, this.Nh, new GoWebUrl.SnifferCallback() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.1
            @Override // me.tvspark.utils.wrapper.dialog.GoWebUrl.SnifferCallback
            public final void Illllllllllll(String str) {
                if (DialogParse.this.Nn == null) {
                    DialogParse.this.Nn = new ArrayList();
                }
                DialogParse.this.Nn.add(str);
            }

            @Override // me.tvspark.utils.wrapper.dialog.GoWebUrl.SnifferCallback
            public final void Illlllllllll(String str) {
                if (DialogParse.this.No != null) {
                    DialogParse.this.No.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, str);
                    DialogParse.this.rvProgress.scrollToPosition(DialogParse.this.No.getItemCount() - 1);
                }
            }
        });
    }

    public final DialogParse eu() {
        if (this.MI != null && !this.MI.isShowing()) {
            if (this.Nh == 0 && !AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ)) {
                if (SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JI, true)) {
                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JI, Boolean.FALSE);
                    new AlertDialog.Builder(this.MJ).setTitle("提示").setMessage(this.MJ.getString(R.string.x5_failure)).setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            DialogParse.this.Nh = 4;
                            DialogParse.this.snifferType = 2;
                            DialogParse.this.Wwwwwwwwwwwwwwwwwwww(true);
                        }
                    }).create().show();
                } else {
                    this.Nh = 4;
                    this.snifferType = 2;
                }
            }
            Wwwwwwwwwwwwwwwwwwww(true);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwww(boolean z) {
        if (z) {
            Kkkkkkkk(this.snifferType);
        }
        if (this.Na != null) {
            this.Na.dC();
        }
        this.MI.show();
        Window window = this.MI.getWindow();
        window.setWindowAnimations(R.style.BotomInOutDialogStyle);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        window.setAttributes(attributes);
        window.setContentView(this.MH);
        this.MI.getWindow().clearFlags(131080);
        this.MI.getWindow().setSoftInputMode(18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Kkkkkkkk(int i) {
        this.snifferType = i;
        if (i == 1) {
            if (this.Nl == null) {
                es();
            }
            this.Nl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Nk);
        } else {
            if (this.Nm == null) {
                et();
            }
            this.Nm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Nk);
        }
        if (this.Nj) {
            this.No.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.Ng);
            this.tvDialogTitle.setText(this.Nb);
        } else {
            this.No.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.Nf);
            this.tvDialogTitle.setText(this.Nb);
        }
        return true;
    }

    private void ev() {
        this.MI = new Dialog(this.MJ, R.style.Dialog_style);
        this.MI.requestWindowFeature(1);
        this.MI.setContentView(this.MH);
        this.MI.setCanceledOnTouchOutside(false);
        this.MI.setCancelable(true);
        this.MI.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                ServerRunner.ei();
                if (DialogParse.this.MZ != null) {
                    DialogParse.this.MZ.onDismiss();
                }
                if (!DialogParse.this.Ni && DialogParse.this.Na != null) {
                    DialogParse.this.Na.dD();
                    DialogParse.this.Ni = false;
                }
                if (DialogParse.this.Nl != null) {
                    DialogParse.this.Nl.ez();
                    DialogParse.this.Nl = null;
                }
                if (DialogParse.this.Nm != null) {
                    DialogParse.this.Nm.ez();
                    DialogParse.this.Nm = null;
                }
                if (DialogParse.this.Nn != null) {
                    DialogParse.this.Nn.clear();
                }
            }
        });
        ew();
        this.rvProgress.setItemAnimator(null);
        this.rvProgress.setLayoutManager(new LinearLayoutManager(this.MJ, 1, false));
        this.No = new ParsingAdapter(this.MJ, new ParsingAdapter.OnItemClickListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.4
            @Override // me.tvspark.adapter.ParsingAdapter.OnItemClickListener
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, String str) {
                if (i == ParsingAdapter.Et) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, DialogParse.this.videoTitle, false, false);
                    DialogParse.this.dismiss();
                } else if (i == ParsingAdapter.Eu) {
                    if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ)) {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, DialogParse.this.episodeUrl);
                    } else {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, DialogParse.this.episodeUrl, true);
                    }
                    DialogParse.this.dismiss();
                } else if (i == ParsingAdapter.Es) {
                    DialogParse.this.snifferType = 2;
                    if (DialogParse.this.Nm != null) {
                        DialogParse.this.Nm.ez();
                        DialogParse.this.Nm = null;
                    }
                    DialogParse.this.ew();
                    DialogParse.this.et();
                    DialogParse.this.Kkkkkkkk(DialogParse.this.snifferType);
                } else if (i == ParsingAdapter.Er) {
                    if (TextUtils.isEmpty(str)) {
                        ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, "地址不能为空");
                        return;
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(DialogParse.this.MJ);
                    builder.setTitle("校对");
                    final EditText editText = new EditText(DialogParse.this.MJ);
                    editText.setHint("不能为空");
                    editText.setText(str);
                    builder.setView(editText);
                    builder.setPositiveButton("校对完毕", new DialogInterface.OnClickListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.4.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            if (TextUtils.isEmpty(editText.getText().toString())) {
                                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, "不能为空");
                                return;
                            }
                            UIUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, editText);
                            DialogParse.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, DialogParse.this.Nh, editText.getText().toString());
                        }
                    });
                    builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.4.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            UIUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse.this.MJ, editText);
                            dialogInterface.dismiss();
                        }
                    });
                    AlertDialog create = builder.create();
                    create.setCanceledOnTouchOutside(false);
                    create.setView(editText, 0, 0, 0, 0);
                    create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.4.3
                        @Override // android.content.DialogInterface.OnShowListener
                        public void onShow(DialogInterface dialogInterface) {
                            ((InputMethodManager) DialogParse.this.MJ.getSystemService("input_method")).showSoftInput(editText, 1);
                        }
                    });
                    create.show();
                }
            }
        });
        this.rvProgress.setAdapter(this.No);
        if (this.Nj) {
            this.No.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.Ng);
            this.tvDialogTitle.setText(this.Nb);
        } else {
            this.No.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.Nf);
            this.tvDialogTitle.setText(this.Nb);
        }
        this.Nk = new PaseResultSnifferCallback() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.5
            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultSnifferCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i, String str) {
                if (DialogParse.this.Nl != null) {
                    DialogParse.this.Nl.ez();
                    DialogParse.this.Nl = null;
                }
                if (DialogParse.this.Nm != null) {
                    DialogParse.this.Nm.ez();
                    DialogParse.this.Nm = null;
                }
                DialogParse.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, i, str);
            }

            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultSnifferCallback
            public final void ey() {
                if (DialogParse.this.Nl != null) {
                    DialogParse.this.Nl.ez();
                    DialogParse.this.Nl = null;
                }
                if (DialogParse.this.Nm != null) {
                    DialogParse.this.Nm.ez();
                    DialogParse.this.Nm = null;
                }
                if (DialogParse.this.snifferType != 2 || DialogParse.this.Nn == null || DialogParse.this.Nn.isEmpty()) {
                    DialogParse.this.ex();
                } else if (DialogParse.this.No != null) {
                    ParsingAdapter parsingAdapter = DialogParse.this.No;
                    List list = DialogParse.this.Nn;
                    parsingAdapter.Eo.clear();
                    if (list != null && !list.isEmpty()) {
                        parsingAdapter.Ep = ParsingAdapter.Er;
                        List<String> list2 = parsingAdapter.Eo;
                        list2.add(parsingAdapter.Ez + list.size() + " 条，请分别点击链接校对后逐个尝试，【点我】查看校对规则");
                        parsingAdapter.Eo.addAll(list);
                    } else {
                        parsingAdapter.Eo.add(parsingAdapter.Ey);
                    }
                    parsingAdapter.notifyDataSetChanged();
                    DialogParse.this.tvDialogTitle.setText(DialogParse.this.Ne);
                } else {
                    DialogParse.this.ex();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ew() {
        if (this.isCanIframe && this.snifferType == 1) {
            return;
        }
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.MX = new AdViewBanner(this.MJ);
        AdViewBanner adViewBanner = this.MX;
        adViewBanner.Li = "1106432147";
        adViewBanner.Lj = "1030852542008578";
        adViewBanner.ek();
        this.flytBanner.addView(this.MX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int i, String str) {
        this.tvDialogTitle.setText(this.Nd);
        if (this.MY != null) {
            this.MY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i, str, z);
        }
        switch (i) {
            case -1:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    ((ClipboardManager) this.MJ.getSystemService("clipboard")).setText(str);
                    Toast.makeText(this.MJ, "已复制：".concat(String.valueOf(str)), 0).show();
                    if (z) {
                        return;
                    }
                    dismiss();
                    return;
                }
                ex();
                return;
            case 0:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ)) {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ, str, this.videoTitle, this.episodeNum, this.baseUrl, this.detailUrl, this.episodeUrl, this.isCanIframe, this.Nj);
                    } else {
                        ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ, str, this.episodeUrl, this.detailUrl, this.videoTitle, this.episodeNum, this.baseUrl, this.isCanIframe, this.Nj);
                    }
                } else if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ)) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ, str, this.videoTitle, this.episodeNum, this.baseUrl, this.detailUrl, this.episodeUrl, this.isCanIframe, this.Nj);
                } else {
                    Activity activity = this.MJ;
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity, str, this.videoTitle + "-" + this.episodeNum, this.detailUrl);
                }
                if (z) {
                    return;
                }
                dismiss();
                return;
            case 1:
                if (!str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    ex();
                    return;
                } else if (this.Ii == null) {
                    if (this.Na != null) {
                        this.Na.dD();
                        return;
                    }
                    return;
                } else {
                    this.Ii.setDebug(false);
                    this.Ii.initHpplayLink(this.MJ, "3a05f0893eaf86e1c4490dde68dfef24");
                    if (this.mHpplayWindowPlayCallBack == null) {
                        this.mHpplayWindowPlayCallBack = new HpplayWindowPlayCallBack() { // from class: me.tvspark.utils.wrapper.dialog.DialogParse.6
                            @Override // com.hpplay.callback.HpplayWindowPlayCallBack
                            public void onIsConnect(boolean z2) {
                            }

                            @Override // com.hpplay.callback.HpplayWindowPlayCallBack
                            public void onIsPlaySuccess(boolean z2) {
                            }

                            @Override // com.hpplay.callback.HpplayWindowPlayCallBack
                            public void onHpplayWindowDismiss() {
                                DialogParse.this.mHpplayWindowPlayCallBack = null;
                                if (DialogParse.this.Na != null) {
                                    DialogParse.this.Na.dD();
                                }
                            }
                        };
                        this.Ni = true;
                        dismiss();
                        this.Ii.showHpplayWindow(this.MJ, str, 0, this.mHpplayWindowPlayCallBack, 4);
                        if (this.Na != null) {
                            this.Na.dC();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 2:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    if (!z) {
                        dismiss();
                    }
                    ActivityJump.Wwwwwwwwwwwwwwwwwww(this.MJ, str);
                    return;
                }
                ex();
                return;
            case 3:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    if (this.rvProgress != null) {
                        this.rvProgress.setVisibility(View.GONE);
                    }
                    if (this.tvIp != null) {
                        TextView textView = this.tvIp;
                        textView.setText("播放地址：http://" + AppUtils.OO000000000(this.MJ) + ":" + Defaults.getPort());
                    }
                    if (this.llytPcPlay != null) {
                        this.llytPcPlay.setVisibility(View.VISIBLE);
                    }
                    ServerRunner.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.videoTitle + "-" + this.episodeNum, CApplication.VIP_PARSE_URL, str);
                    return;
                }
                ex();
                return;
            case 4:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ, str, this.episodeUrl, this.detailUrl, this.videoTitle, this.episodeNum, this.baseUrl, this.isCanIframe, this.Nj);
                } else if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ)) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.MJ, str, this.videoTitle, this.episodeNum, this.baseUrl, this.detailUrl, this.episodeUrl, this.isCanIframe, this.Nj);
                } else {
                    Activity activity2 = this.MJ;
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity2, str, this.videoTitle + "-" + this.episodeNum, this.detailUrl);
                }
                if (z) {
                    return;
                }
                dismiss();
                return;
            case 5:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    if (!z) {
                        dismiss();
                    }
                    ActivityJump.Wwwwwwwwwwwwwwwwww(this.MJ, str);
                    return;
                }
                ex();
                return;
            case 6:
                if (str.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    if (!z) {
                        dismiss();
                    }
                    ActivityJump.Wwwwwwwwwwwwwwwww(this.MJ, str);
                    return;
                }
                ex();
                return;
            default:
                if (z) {
                    return;
                }
                dismiss();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ex() {
        this.tvDialogTitle.setText(this.Nc);
        switch (this.snifferType) {
            case 1:
                if (this.No != null) {
                    this.No.Kkkkkkkkkkkkkkkk(ParsingAdapter.Es);
                    break;
                }
                break;
            case 2:
                if (this.Nj) {
                    if (this.No != null) {
                        this.No.Kkkkkkkkkkkkkkkk(ParsingAdapter.Eu);
                        break;
                    }
                } else if (this.No != null) {
                    this.No.Kkkkkkkkkkkkkkkk(ParsingAdapter.Et);
                    break;
                }
                break;
        }
        if (this.MY != null) {
            this.MY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, String str4, String str5, String str6, int i, HpplayLinkControl hpplayLinkControl) {
        this.Nh = i;
        this.baseUrl = str;
        this.Ii = hpplayLinkControl;
        this.videoTitle = str3;
        this.episodeNum = str6;
        this.episodeUrl = str4;
        this.detailUrl = str5;
        if (this.Na != null) {
            this.Na.dC();
        }
        if (i == 3) {
            Wwwwwwwwwwwwwwwwwwww(false);
        }
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, i, str2);
    }

    public final void dismiss() {
        if (this.MI != null && this.MI.isShowing()) {
            this.MI.dismiss();
        }
        if (this.Na != null) {
            this.Na.dD();
        }
    }
}
