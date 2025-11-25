package me.tvspark.wrapper;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.R;

public class DialogParse {
    @BindView(R.id.flyt_banner)
    public FrameLayout flytBanner;
    @BindView(R.id.iv_dialog_close)
    public ImageView ivDialogClose;
    @BindView(R.id.iv_quick_sniff)
    public ImageView ivQuickSniff;
    @BindView(R.id.llyt_pc_play)
    public LinearLayout llytPcPlay;
    @BindView(R.id.llyt_quick_sniff)
    public LinearLayout llytQuickSniff;
    @BindView(R.id.rv_progress)
    public RecyclerView rvProgress;
    @BindView(R.id.tv_dialog_title)
    public TextView tvDialogTitle;
    @BindView(R.id.tv_ip)
    public TextView tvIp;
    @BindView(R.id.view_bottom)
    public View viewBottom;

    public DialogParse(Activity activity) {
//        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 2;
//        this.Wwwwwwwwwwwwwwwwwwwwww = "";
//        this.Wwwwwwwwwwwwwwwwwwwww = "";
//        this.Wwwwwwwwwwwwwwwwwwww = "";
//        this.Wwwwwwwwwwwwwwwwwww = "";
//        this.Wwwwwwwwwwwwwwwwww = "嗅探中";
//        this.Wwwwwwwwwwwwwwwww = "嗅探失败";
//        this.Wwwwwwwwwwwwwwww = "嗅探完";
//        this.Wwwwwwwwwwwwwww = "选择设备";
//        this.Wwwwwwwwwwwwww = "需校对";
//        this.Wwwwwwwwwwwww = "开始网页嗅探...";
//        this.Wwwwwwwwwwww = "开始网页嗅探...";
//        this.Wwwwwwwwww = false;
//        this.Wwwwwwww = null;
//        this.Kkkkkkkkkkkkkkkkkkkkkkkkk = null;
//        this.Wwwwwwwwwwwwwwwwwwwwwwww = activity;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.dialog_air_play, (ViewGroup) null);
//        this.Wwwwwwwwwwwwwwwwwwwwwwwwww = inflate;
        ButterKnife.bind(this, inflate);
//        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
    }



}
