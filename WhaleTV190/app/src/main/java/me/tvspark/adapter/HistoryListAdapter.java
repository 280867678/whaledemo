package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.app.AlertDialog;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.sql.VideoHistoryData;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.RoundImageView;
import me.tvspark.R;

/* loaded from: classes.dex */
public class HistoryListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<VideoHistoryData> Cw = new ArrayList();
    private Context context;



    public HistoryListAdapter(Context context, List<VideoHistoryData> list) {
        this.context = context;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
    }

    public final HistoryListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoHistoryData> list) {
        if (list != null) {
            this.Cw.clear();
            this.Cw.addAll(list);
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.Cw == null) {
            return 0;
        }
        return this.Cw.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_history_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final VideoHistoryData videoHistoryData = this.Cw.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvTitle.setText(videoHistoryData.getTitle());
        TextView textView = viewHolder2.tvLastEpisode;
        textView.setText("上次观看到：" + videoHistoryData.getLastEpisode());
        if (videoHistoryData.getVideoType() == 2) {
            TextView textView2 = viewHolder2.tvType;
            textView2.setText("剧集（" + videoHistoryData.getSiteName() + "）");
        } else if (videoHistoryData.getVideoType() == 1) {
            TextView textView3 = viewHolder2.tvType;
            textView3.setText("电影（" + videoHistoryData.getSiteName() + "）");
        } else if (videoHistoryData.getVideoType() == 3) {
            TextView textView4 = viewHolder2.tvType;
            textView4.setText("综艺（" + videoHistoryData.getSiteName() + "）");
        } else if (videoHistoryData.getVideoType() == 4) {
            TextView textView5 = viewHolder2.tvType;
            textView5.setText("动漫（" + videoHistoryData.getSiteName() + "）");
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.HistoryListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HistoryListAdapter.this.context, videoHistoryData.getBaseUrl(), videoHistoryData.getDetailUrl(), videoHistoryData.getTitle(), videoHistoryData.getCoverUrl(), videoHistoryData.getVideoType());
            }
        });
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: me.tvspark.adapter.HistoryListAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                new AlertDialog.Builder(HistoryListAdapter.this.context).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: me.tvspark.adapter.HistoryListAdapter.2.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                }).setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: me.tvspark.adapter.HistoryListAdapter.2.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        LitePalUtils.Illllllllllllllllllllllllllll(videoHistoryData.getDetailUrl());
                        HistoryListAdapter.this.Cw.remove(i);
                        HistoryListAdapter.this.notifyDataSetChanged();
                    }
                }).setTitle("删除").setMessage("是否删除当前项？").show();
                return false;
            }
        });
        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, videoHistoryData.getCoverUrl(), viewHolder2.ivGallery, videoHistoryData.getImgReferer());
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        RoundImageView ivGallery;
        @BindView(R.id.tv_last_episode)
        TextView tvLastEpisode;
        @BindView(R.id.tv_title)
        TextView tvTitle;
        @BindView(R.id.tv_type)
        TextView tvType;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
            this.ivGallery.setRectAdius(ViewUtil.dpToPx(1));
        }
    }
}
