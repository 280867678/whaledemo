package me.tvspark.common.mvp;

//import androidx.annotation.NonNull;
import android.widget.Toast;

import androidx.annotation.NonNull;

import me.tvspark.common.mvp.IView;
import me.tvspark.utils.AppUtils;

/* loaded from: classes.dex */
public abstract class BasePresenterImpl<T extends IView> implements IPresenter {
    public T EX;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me.tvspark.common.mvp.IPresenter
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(@NonNull IView iView) {
        this.EX = iView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean cK() {
        boolean IIllllllll = AppUtils.IIllllllll(this.EX.getContext());
        if (IIllllllll) {
            Toast.makeText(this.EX.getContext(), "请关闭网络代理后重试", Toast.LENGTH_LONG).show();
        }
        return IIllllllll;
    }
}
