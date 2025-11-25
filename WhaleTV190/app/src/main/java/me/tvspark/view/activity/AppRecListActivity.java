package me.tvspark.view.activity;

import android.os.Bundle;
import  androidx.recyclerview.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.stub.StubApp;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.adapter.AppRecListAdapter;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.bean.AppRecParcel;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.R;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class AppRecListActivity extends BaseActivity {
    private AdViewBanner MX;
    private AppRecListAdapter Ow;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    @BindView(R.id.llyt_all_retry)
    LinearLayout llytAllRetry;
    @BindView(R.id.pb_all)
    ProgressBar pbAll;
    @BindView(R.id.rv_content)
    RecyclerView rvContent;
    @BindView(R.id.toolbar)
    Toolbar toolbar;

    static {
        StubApp.interface11(6495);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_collect;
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

    private void eF() {
        this.rvContent.setVisibility(View.GONE);
        this.pbAll.setVisibility(View.VISIBLE);
        this.llytAllRetry.setVisibility(View.GONE);
        BaseModelImpl.Wwwwwww(CApplication.URL_REC_APP).get(CApplication.URL_REC_APP).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.view.activity.AppRecListActivity.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    List list = (List) JSON.parseObject(response.body().string(), new TypeReference<List<AppRecParcel>>() { // from class: me.tvspark.view.activity.AppRecListActivity.1.1
                    }, new Feature[0]);
                    if (list != null) {
                        AppRecListActivity appRecListActivity = AppRecListActivity.this;
                        AppRecListAdapter appRecListAdapter = new AppRecListAdapter(AppRecListActivity.this.Fe, list);
                        appRecListAdapter.Cx = new AppRecListAdapter.OnItemClickListener() { // from class: me.tvspark.view.activity.AppRecListActivity.1.2
                            @Override // me.tvspark.adapter.AppRecListAdapter.OnItemClickListener
                            public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppRecParcel appRecParcel) {
                                ActivityJump.Wwwwwwwwwwwwwwwwwwww(AppRecListActivity.this.Fe, appRecParcel.getWebUrl());
                            }
                        };
                        appRecListActivity.Ow = appRecListAdapter;
                        AppRecListActivity.this.rvContent.setAdapter(AppRecListActivity.this.Ow);
                    }
                    AppRecListActivity.this.rvContent.setVisibility(View.VISIBLE);
                    AppRecListActivity.this.pbAll.setVisibility(View.GONE);
                    AppRecListActivity.this.llytAllRetry.setVisibility(View.GONE);
                } catch (Exception e) {
                    e.printStackTrace();
                    AppRecListActivity.this.rvContent.setVisibility(View.GONE);
                    AppRecListActivity.this.pbAll.setVisibility(View.GONE);
                    AppRecListActivity.this.llytAllRetry.setVisibility(View.VISIBLE);
                }
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable th) {
                th.printStackTrace();
                AppRecListActivity.this.rvContent.setVisibility(View.GONE);
                AppRecListActivity.this.pbAll.setVisibility(View.GONE);
                AppRecListActivity.this.llytAllRetry.setVisibility(View.VISIBLE);
            }
        });
    }

    @OnClick({R.id.llyt_all_retry})
    public void onViewClicked(View view) {
        if (view.getId() != R.id.llyt_all_retry) {
            return;
        }
        eF();
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
