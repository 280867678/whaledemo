package me.tvspark.common.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AppCompatDelegate;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import butterknife.ButterKnife;
//import com.umeng.analytics.MobclickAgent;
import java.io.File;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.mvp.IView;
import me.tvspark.data.event.BaseEvent;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.litepal.LitePal;

/* loaded from: classes.dex */
public abstract class BaseFragment<T extends IPresenter> extends Fragment implements IView {
    public BaseActivity Fe;
    public T Fi;
    protected boolean Fl;
    private View mView;
    protected boolean Fk = false;
    public String Fh = "";

    /* JADX INFO: Access modifiers changed from: protected */
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
    }

    protected int cO() {
        return 0;
    }

    protected abstract T cQ();

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(BaseEvent baseEvent) {
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.Fe = (BaseActivity) activity;
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBus.getDefault().register(this);
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        this.Fi = cQ();
        if (this.Fi != null) {
            this.Fi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mView = layoutInflater.inflate(cO(), viewGroup, false);
        ButterKnife.bind(this, this.mView);
        this.Fk = true;
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.Fh = "/data/data/" + this.Fe.getPackageName() + "/cache/webviewCache";
        return this.mView;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        if (this.Fi != null) {
            this.Fi.cM();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        //MobclickAgent.Wwwwwwwwwwwwwwwwwwwwwwww(getClass().getSimpleName());
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        //MobclickAgent.Wwwwwwwwwwwwwwwwwwwwwww(getClass().getSimpleName());
    }

    @Override // android.support.v4.app.Fragment, me.tvspark.common.mvp.IView
    public Context getContext() {
        return this.Fe;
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
                LitePal.deleteDatabase("webview.db");
                LitePal.deleteDatabase("webviewCache.db");
                BaseFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseFragment.this.Fe.getExternalFilesDir("VideoCache"));
                BaseFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new File(Environment.getExternalStorageDirectory().toString() + "/VideoCache/" + BaseFragment.this.Fe.getPackageName()));
                if (TextUtils.isEmpty(BaseFragment.this.Fh)) {
                    return;
                }
                BaseFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwww(new File(BaseFragment.this.Fh));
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
}
