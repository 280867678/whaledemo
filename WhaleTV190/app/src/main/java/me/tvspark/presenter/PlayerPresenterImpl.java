package me.tvspark.presenter;

import android.app.Activity;
import com.hpplay.link.HpplayLinkControl;
import com.tencent.sonic.sdk.SonicSession;
import java.util.HashMap;
import me.tvspark.common.mvp.BasePresenterImpl;
import me.tvspark.presenter.contract.PlayerContract;
import me.tvspark.utils.wrapper.dialog.DialogParse;

/* loaded from: classes.dex */
public class PlayerPresenterImpl extends BasePresenterImpl<PlayerContract.View> implements PlayerContract.Presenter {
    private HashMap<String, String> Ih = new HashMap<>();
    private HpplayLinkControl Ii;

    @Override // me.tvspark.common.mvp.IPresenter
    public final void cM() {
        if (this.Ih != null) {
            this.Ih.clear();
        }
        if (this.Ii != null) {
            this.Ii.castDisconnectDevice();
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String str, String str2) {
        if (z) {
            this.Ih.put(str, str2);
        } else {
            this.Ih.remove(str);
        }
    }

    @Override // me.tvspark.presenter.contract.PlayerContract.Presenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, final String str3, String str4, final String str5, boolean z, int i, int i2) {
        if (cK()) {
            return;
        }
        if (this.Ii == null) {
            this.Ii = HpplayLinkControl.getInstance();
        }
        ((PlayerContract.View) this.EX).dP();
        if (this.Ih.containsKey(str3)) {
            DialogParse dialogParse = new DialogParse((Activity) ((PlayerContract.View) this.EX).getContext());
            dialogParse.Na = new DialogParse.PlayerOperateCallback() { // from class: me.tvspark.presenter.PlayerPresenterImpl.2
                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PlayerOperateCallback
                public final void dC() {
                    ((PlayerContract.View) PlayerPresenterImpl.this.EX).dM();
                }

                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PlayerOperateCallback
                public final void dD() {
                    ((PlayerContract.View) PlayerPresenterImpl.this.EX).dN();
                }
            };
            dialogParse.MY = new DialogParse.PaseResultDialogCallback() { // from class: me.tvspark.presenter.PlayerPresenterImpl.1
                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i3, String str6, boolean z2) {
                    if (!z2 && str6.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                        PlayerPresenterImpl.this.Ih.put(str3, str6);
                    }
                    ((PlayerContract.View) PlayerPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str3, str5, i3, str6);
                }

                @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
                public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse dialogParse2) {
                    dialogParse2.dismiss();
                    ((PlayerContract.View) PlayerPresenterImpl.this.EX).dO();
                }
            };
            dialogParse.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", this.Ih.get(str3), str2, str3, str4, str5, i, this.Ii);
            return;
        }
        DialogParse dialogParse2 = new DialogParse((Activity) ((PlayerContract.View) this.EX).getContext(), i2, str, str4, str3, str2, str5, i, z, false, this.Ii);
        dialogParse2.Na = new DialogParse.PlayerOperateCallback() { // from class: me.tvspark.presenter.PlayerPresenterImpl.4
            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PlayerOperateCallback
            public final void dC() {
                ((PlayerContract.View) PlayerPresenterImpl.this.EX).dM();
            }

            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PlayerOperateCallback
            public final void dD() {
                ((PlayerContract.View) PlayerPresenterImpl.this.EX).dN();
            }
        };
        dialogParse2.MY = new DialogParse.PaseResultDialogCallback() { // from class: me.tvspark.presenter.PlayerPresenterImpl.3
            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i3, String str6, boolean z2) {
                if (!z2 && str6.startsWith(SonicSession.OFFLINE_MODE_HTTP)) {
                    PlayerPresenterImpl.this.Ih.put(str3, str6);
                }
                ((PlayerContract.View) PlayerPresenterImpl.this.EX).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str3, str5, i3, str6);
            }

            @Override // me.tvspark.utils.wrapper.dialog.DialogParse.PaseResultDialogCallback
            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogParse dialogParse3) {
                dialogParse3.dismiss();
                ((PlayerContract.View) PlayerPresenterImpl.this.EX).dO();
            }
        };
        dialogParse2.eu();
    }
}
