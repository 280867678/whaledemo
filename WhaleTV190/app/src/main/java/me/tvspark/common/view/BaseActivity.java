package me.tvspark.common.view;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.FragmentManager;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.app.AppCompatDelegate;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import butterknife.ButterKnife;
//import com.umeng.analytics.MobclickAgent;
import java.io.File;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.event.BaseEvent;
import me.tvspark.utils.AppUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public abstract class BaseActivity<T extends IPresenter> extends AppCompatActivity implements IView {
    public BaseActivity Fe;
    protected FragmentManager Ff;
    public ProgressDialog Fg = null;
    public String Fh = "";
    public T Fi;

    /* JADX INFO: Access modifiers changed from: protected */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
    }

    protected abstract int cO();

    protected abstract boolean cP();

    protected abstract T cQ();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(BaseEvent baseEvent) {
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Fe = this;
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setNavigationBarColor(-16777216);
        }
        if (cO() != 0) {
            setContentView(cO());
        }
        this.Fi = cQ();
        if (this.Fi != null) {
            this.Fi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        EventBus.getDefault().register(this);
        ButterKnife.bind(this);
        this.Ff = getSupportFragmentManager();
        this.Fh = "/data/data/" + this.Fe.getPackageName() + "/cache/webviewCache";
        this.Fg = new ProgressDialog(this.Fe, 3);
        this.Fg.setCanceledOnTouchOutside(false);
        this.Fg.setMessage("Loading...");
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!cP()) {
//            //MobclickAgent.Wwwwwwwwwwwwwwwwwwwwwwww(getClass().getSimpleName());
        }
        //MobclickAgent.Wwwwwwwww(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!cP()) {
            //MobclickAgent.Wwwwwwwwwwwwwwwwwwwwwww(getClass().getSimpleName());
        }
        //MobclickAgent.Wwwwwwwwww(this);
    }

    @Override // me.tvspark.common.mvp.IView
    public Context getContext() {
        return this.Fe;
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.Fi != null) {
            this.Fi.cM();
        }
        EventBus.getDefault().unregister(this);
        if (this.Fg == null || !this.Fg.isShowing()) {
            return;
        }
        this.Fg.dismiss();
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        if (z) {
            if (this.Fg.isShowing() || isFinishing()) {
                return;
            }
            this.Fg.setCanceledOnTouchOutside(false);
            this.Fg.setMessage("加载中...");
            this.Fg.show();
        } else if (this.Fg.isShowing()) {
            this.Fg.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void cR() {
        new DelCacheThread().start();
    }

    /* loaded from: classes.dex */
    class DelCacheThread extends Thread {
        DelCacheThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                BaseActivity.this.deleteDatabase("webview.db");
                BaseActivity.this.deleteDatabase("webviewCache.db");
                BaseActivity.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseActivity.this.getExternalFilesDir("VideoCache"));
                BaseActivity.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new File(Environment.getExternalStorageDirectory().toString() + "/VideoCache/" + BaseActivity.this.Fe.getPackageName()));
                if (TextUtils.isEmpty(BaseActivity.this.Fh)) {
                    return;
                }
                BaseActivity.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new File(BaseActivity.this.Fh));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isFile()) {
                        file.delete();
                    } else if (file.isDirectory()) {
                        for (File file2 : file.listFiles()) {
                            Wwwwwwwwwwwwwwwwwwwwwwwwww(file2);
                        }
                    }
                    file.delete();
                    new StringBuilder("delete file path=").append(file.getAbsolutePath());
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        new StringBuilder("delete file no exists ").append(file.getAbsolutePath());
    }

    public final boolean cK() {
        boolean IIllllllll = AppUtils.IIllllllll(this.Fe);
        if (IIllllllll) {
            Toast.makeText(this.Fe, "请关闭网络代理后重试", Toast.LENGTH_LONG).show();
        }
        return IIllllllll;
    }

    @SuppressLint("WrongConstant")
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText) {
        try {
            this.Fe.getWindow().setSoftInputMode(3);
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
