package me.tvspark.view.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import  androidx.recyclerview.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.BindView;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.adapter.HistoryListAdapter;
import me.tvspark.common.mvp.IPresenter;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.data.sql.VideoHistoryData;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.R;
import org.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes.dex */
public class HistoryActivity extends BaseActivity {
    private AdViewBanner MX;
    private List<VideoHistoryData> OD = new ArrayList();
    private HistoryListAdapter Px;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    @BindView(R.id.rv_content)
    RecyclerView rvContent;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_subtitle)
    TextView tvSubtitle;

    static {
        StubApp.interface11(6546);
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

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindMultiCallback<VideoHistoryData>() { // from class: me.tvspark.view.activity.HistoryActivity.1
            @Override // org.litepal.crud.callback.FindMultiCallback
            public void onFinish(List<VideoHistoryData> list) {
                if (list == null || list.isEmpty()) {
                    return;
                }
                HistoryActivity.this.OD.clear();
                HistoryActivity.this.OD.addAll(list);
                HistoryActivity.this.Px.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HistoryActivity.this.OD);
            }
        });
    }

    @Override // me.tvspark.common.view.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_del, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_del) {
            new AlertDialog.Builder(this.Fe).setTitle("删除").setMessage("确定删除全部观看记录？").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.HistoryActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                    LitePalUtils.dY();
                    HistoryActivity.this.OD.clear();
                    HistoryActivity.this.Px.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HistoryActivity.this.OD);
                }
            }).create().show();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
