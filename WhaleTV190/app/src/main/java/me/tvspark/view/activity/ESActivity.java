package me.tvspark.view.activity;

import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.fastjson.JSON;
import com.stub.StubApp;
import java.util.ArrayList;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.sql.WebSourceCategoryData;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.data.sql.WebSourceSeasonData;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.ToastUtils;
import me.tvspark.R;
import org.litepal.crud.callback.SaveCallback;

/* loaded from: classes.dex */
public class ESActivity extends BaseActivity {
    private String Ph = "首页规则";
    private String Pi = "分类规则";
    private String Pj = "直播规则";
    private String Pk = "下载规则";
    private String Pl = "详情规则";
    private ArrayList<String> Pm = new ArrayList<String>() { // from class: me.tvspark.view.activity.ESActivity.1
        {
            add(ESActivity.this.Ph);
            add(ESActivity.this.Pi);
            add(ESActivity.this.Pj);
            add(ESActivity.this.Pk);
            add(ESActivity.this.Pl);
        }
    };
    private int Pn = 0;
    @BindView(R.id.btn_commit)
    Button btnCommit;
    @BindView(R.id.sp_mode)
    Spinner spMode;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_mode)
    TextView tvMode;
    @BindView(R.id.tx_content)
    EditText txContent;

    static {
        StubApp.interface11(6535);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_es;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public native void onCreate(Bundle bundle);

    /* renamed from: me.tvspark.view.activity.ESActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        AnonymousClass2() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            ESActivity.this.Pn = i;
        }
    }

    @OnClick({R.id.btn_commit})
    public void onViewClicked(View view) {
        if (view.getId() != R.id.btn_commit) {
            return;
        }
        String obj = this.txContent.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, "data error");
        } else if (this.Pm.get(this.Pn).equals(this.Ph)) {
            try {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceIndexData) JSON.parseObject(obj, WebSourceIndexData.class), new SaveCallback() { // from class: me.tvspark.view.activity.ESActivity.3
                    @Override // org.litepal.crud.callback.SaveCallback
                    public void onFinish(boolean z) {
                        if (z) {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "restart to take effect");
                        } else {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "data error");
                        }
                    }
                });
            } catch (Exception e) {
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, e.getMessage());
            }
        } else if (this.Pm.get(this.Pn).equals(this.Pi)) {
            try {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceCategoryData) JSON.parseObject(obj, WebSourceCategoryData.class), new SaveCallback() { // from class: me.tvspark.view.activity.ESActivity.4
                    @Override // org.litepal.crud.callback.SaveCallback
                    public void onFinish(boolean z) {
                        if (z) {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "restart to take effect");
                        } else {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "data error");
                        }
                    }
                });
            } catch (Exception e2) {
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, e2.getMessage());
            }
        } else if (this.Pm.get(this.Pn).equals(this.Pj)) {
            try {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceLiveData) JSON.parseObject(obj, WebSourceLiveData.class), new SaveCallback() { // from class: me.tvspark.view.activity.ESActivity.5
                    @Override // org.litepal.crud.callback.SaveCallback
                    public void onFinish(boolean z) {
                        if (z) {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "restart to take effect");
                        } else {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "data error");
                        }
                    }
                });
            } catch (Exception e3) {
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, e3.getMessage());
            }
        } else if (this.Pm.get(this.Pn).equals(this.Pk)) {
            try {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceDownloadData) JSON.parseObject(obj, WebSourceDownloadData.class), new SaveCallback() { // from class: me.tvspark.view.activity.ESActivity.6
                    @Override // org.litepal.crud.callback.SaveCallback
                    public void onFinish(boolean z) {
                        if (z) {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "restart to take effect");
                        } else {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "data error");
                        }
                    }
                });
            } catch (Exception e4) {
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, e4.getMessage());
            }
        } else if (this.Pm.get(this.Pn).equals(this.Pl)) {
            try {
                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceSeasonData) JSON.parseObject(obj, WebSourceSeasonData.class), new SaveCallback() { // from class: me.tvspark.view.activity.ESActivity.7
                    @Override // org.litepal.crud.callback.SaveCallback
                    public void onFinish(boolean z) {
                        if (z) {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "restart to take effect");
                        } else {
                            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESActivity.this.Fe, "data error");
                        }
                    }
                });
            } catch (Exception e5) {
                ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, e5.getMessage());
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
