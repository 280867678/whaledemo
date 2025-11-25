package me.tvspark.adapter;

import android.content.Context;
//import androidx.annotation.CallSuper;
//import androidx.annotation.CallSuper;
//import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.ArrayList;
import java.util.List;

import me.tvspark.R;
import me.tvspark.data.bean.AppRecParcel;
import me.tvspark.utils.ImageLoader;
//import me.tvspark.R;

/* loaded from: classes.dex */
public class AppRecListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<AppRecParcel> Cw = new ArrayList();
    public OnItemClickListener Cx;
    private Context context;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppRecParcel appRecParcel);
    }




    public AppRecListAdapter(Context context, List<AppRecParcel> list) {
        this.context = context;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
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
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_app_rec_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final AppRecParcel appRecParcel = this.Cw.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvTitle.setText(appRecParcel.getTitle());
        viewHolder2.tvDesc.setText(appRecParcel.getDesc());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.AppRecListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AppRecListAdapter.this.Cx != null) {
                    AppRecListAdapter.this.Cx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appRecParcel);
                }
            }
        });
        ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, appRecParcel.getIcon(), viewHolder2.ivGallery, "none");
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        ImageView ivGallery;
        @BindView(R.id.tv_desc)
        TextView tvDesc;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
