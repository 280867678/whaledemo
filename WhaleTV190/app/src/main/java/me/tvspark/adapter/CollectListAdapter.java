package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
//import androidx.appcompat.app.AlertDialog;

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
import me.tvspark.data.sql.VideoCollectData;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.RoundImageView;
import me.tvspark.R;

/* loaded from: classes.dex */
public class CollectListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<VideoCollectData> Cw = new ArrayList();
    private Context context;



    public CollectListAdapter(Context context, List<VideoCollectData> list) {
        this.context = context;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
    }

    public final CollectListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoCollectData> list) {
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
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_collect_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final VideoCollectData videoCollectData = this.Cw.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvTitle.setText(videoCollectData.getTitle());
        viewHolder2.tvDesc.setText(videoCollectData.getDesc());
        if (videoCollectData.getVideoType() == 2) {
            TextView textView = viewHolder2.tvType;
            textView.setText("剧集（" + videoCollectData.getSiteName() + "）");
        } else if (videoCollectData.getVideoType() == 1) {
            TextView textView2 = viewHolder2.tvType;
            textView2.setText("电影（" + videoCollectData.getSiteName() + "）");
        } else if (videoCollectData.getVideoType() == 3) {
            TextView textView3 = viewHolder2.tvType;
            textView3.setText("综艺（" + videoCollectData.getSiteName() + "）");
        } else if (videoCollectData.getVideoType() == 4) {
            TextView textView4 = viewHolder2.tvType;
            textView4.setText("动漫（" + videoCollectData.getSiteName() + "）");
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.CollectListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CollectListAdapter.this.context, videoCollectData.getBaseUrl(), videoCollectData.getUrl(), videoCollectData.getTitle(), videoCollectData.getCoverUrl(), videoCollectData.getVideoType());
            }
        });
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: me.tvspark.adapter.CollectListAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                new AlertDialog.Builder(CollectListAdapter.this.context).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: me.tvspark.adapter.CollectListAdapter.2.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                }).setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: me.tvspark.adapter.CollectListAdapter.2.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        LitePalUtils.Kk(videoCollectData.getUrl());
                        CollectListAdapter.this.Cw.remove(i);
                        CollectListAdapter.this.notifyDataSetChanged();
                    }
                }).setTitle("删除").setMessage("是否删除当前项？").show();
                return false;
            }
        });
        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, videoCollectData.getCoverUrl(), viewHolder2.ivGallery, videoCollectData.getImgReferer());
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        RoundImageView ivGallery;
        @BindView(R.id.tv_desc)
        TextView tvDesc;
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
