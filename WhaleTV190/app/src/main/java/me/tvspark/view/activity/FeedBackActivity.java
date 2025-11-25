package me.tvspark.view.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AlertDialog;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import butterknife.BindView;
import butterknife.OnClick;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.StringUtils;
import me.tvspark.utils.ToastUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.R;

/* loaded from: classes.dex */
public class FeedBackActivity extends BaseActivity {
    @BindView(R.id.btn_commit)
    Button btnCommit;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tx_contact)
    EditText txContact;
    @BindView(R.id.tx_content)
    EditText txContent;

    @Override // me.tvspark.common.view.BaseActivity
    public final int cO() {
        return R.layout.activity_feedback;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final boolean cP() {
        return false;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final IPresenter cQ() {
        return null;
    }

    @Override // me.tvspark.common.view.BaseActivity
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle);
        this.toolbar.setTitleTextColor(ContextCompat.getColor(this.Fe, R.color.white));
        setSupportActionBar(this.toolbar);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_arrow_back_white);
        getSupportActionBar().setElevation(ViewUtil.dpToPx(4));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("邮件反馈");
    }

    @OnClick({R.id.btn_commit})
    public void onClickCommit(View view) {
        final String obj = this.txContent.getText().toString();
        String obj2 = this.txContact.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "请输入您的建议反馈!");
        } else if (TextUtils.isEmpty(obj2) || !StringUtils.Illllllllllllllllllllll(obj2)) {
            ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "请输入正确的邮箱地址，以便回复!");
        } else {
            AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Fe, "《建议反馈》", obj, obj2, new AppUtils.EmailCallback() { // from class: me.tvspark.view.activity.FeedBackActivity.1
                @Override // me.tvspark.utils.AppUtils.EmailCallback
                public final void start() {
                    FeedBackActivity.this.btnCommit.setClickable(false);
                    FeedBackActivity.this.btnCommit.setEnabled(false);
                    FeedBackActivity feedBackActivity = FeedBackActivity.this;
                    if (feedBackActivity.Fg != null) {
                        feedBackActivity.Fg.setMessage("发送中...");
                        if (feedBackActivity.Fg.isShowing() || feedBackActivity.isFinishing()) {
                            return;
                        }
                        feedBackActivity.Fg.setCanceledOnTouchOutside(false);
                        feedBackActivity.Fg.show();
                    }
                }

                @Override // me.tvspark.utils.AppUtils.EmailCallback
                public final void Wwwwwwwwwwwwwwwwwwwww(boolean z) {
                    FeedBackActivity.this.Wwwwwwwwwwwwwwwwwwwwwwww(false);
                    if (!z) {
                        final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeedBackActivity.this.Fe);
                        FeedBackActivity.this.btnCommit.setClickable(true);
                        FeedBackActivity.this.btnCommit.setEnabled(true);
                        new AlertDialog.Builder(FeedBackActivity.this.Fe).setTitle("发送失败").setMessage("是否调用邮件继续反馈？").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.FeedBackActivity.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeedBackActivity.this.Fe, "建议反馈", obj, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                                dialogInterface.dismiss();
                            }
                        }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.FeedBackActivity.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        }).create().show();
                        return;
                    }
                    FeedBackActivity.this.btnCommit.setClickable(true);
                    FeedBackActivity.this.btnCommit.setEnabled(true);
                    ToastUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeedBackActivity.this.Fe, "发送成功");
                    FeedBackActivity.this.onSupportNavigateUp();
                }
            });
        }
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.txContent);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.txContact);
        onBackPressed();
        return true;
    }
}
