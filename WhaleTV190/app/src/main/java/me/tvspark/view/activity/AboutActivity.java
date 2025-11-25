package me.tvspark.view.activity;

import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import com.stub.StubApp;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.SPUtils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class AboutActivity extends BaseActivity {
    private int Ot = 0;
    @BindView(R.id.app_bar)
    AppBarLayout appBar;
    @BindView(R.id.collapsing_toolbar)
    CollapsingToolbarLayout collapsingToolbar;
    @BindView(R.id.frameLayout)
    CoordinatorLayout frameLayout;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_email)
    TextView tvEmail;
    @BindView(R.id.tv_god)
    TextView tvGod;
    @BindView(R.id.tv_mianze)
    TextView tvMianze;
    @BindView(R.id.tv_version)
    TextView tvVersion;

    static {
        StubApp.interface11(6490);
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_about;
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

    static /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutActivity aboutActivity) {
        int i = aboutActivity.Ot;
        aboutActivity.Ot = i + 1;
        return i;
    }

    /* renamed from: me.tvspark.view.activity.AboutActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!AppUtils.dS()) {
                AboutActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutActivity.this);
                if (AboutActivity.this.Ot == 12) {
                    AboutActivity.this.Ot = 0;
                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JT, -4);
                    Toast.makeText(AboutActivity.this.Fe, "emm 1", 0).show();
                    ActivityJump.O0000(AboutActivity.this.Fe);
                    return;
                }
                return;
            }
            AboutActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutActivity.this);
            if (AboutActivity.this.Ot == 12) {
                AboutActivity.this.Ot = 0;
                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JT, 0);
                Toast.makeText(AboutActivity.this.Fe, "emm 0", 0).show();
                ActivityJump.O0000(AboutActivity.this.Fe);
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
