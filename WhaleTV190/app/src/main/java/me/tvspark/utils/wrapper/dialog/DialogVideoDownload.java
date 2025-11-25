package me.tvspark.utils.wrapper.dialog;

import android.app.Activity;
import android.app.Dialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import java.util.List;
import me.tvspark.adapter.FileListAdapter;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.utils.SPUtils;
import me.tvspark.utils.wrapper.AdViewBanner;
import me.tvspark.R;

/* loaded from: classes.dex */
public class DialogVideoDownload implements View.OnClickListener {
    public View MH;
    public Dialog MI;
    private Activity MJ;
    private AdViewBanner MX;
    private List<GenreParcel> downloadList;
    @BindView(R.id.flyt_banner)
    FrameLayout flytBanner;
    @BindView(R.id.rv_file)
    RecyclerView rvFile;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public DialogVideoDownload(Activity activity, List<GenreParcel> list) {
        this.MJ = activity;
        this.downloadList = list;
        this.MH = LayoutInflater.from(activity).inflate(R.layout.dialog_video_download_detail, (ViewGroup) null);
        ButterKnife.bind(this, this.MH);
        this.MI = new Dialog(activity, R.style.Dialog_style);
        this.MI.requestWindowFeature(1);
        this.MI.setContentView(this.MH);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        linearLayoutManager.setOrientation(1);
        this.rvFile.setLayoutManager(linearLayoutManager);
        this.rvFile.setAdapter(new FileListAdapter(this.downloadList, this.MJ));
        this.rvFile.setNestedScrollingEnabled(false);
        this.rvFile.hasFixedSize();
        SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JN);
        this.MX = new AdViewBanner(this.MJ);
        AdViewBanner adViewBanner = this.MX;
        adViewBanner.Li = "1106432147";
        adViewBanner.Lj = "6030356592203517";
        adViewBanner.ek();
        this.flytBanner.addView(this.MX);
    }
}
