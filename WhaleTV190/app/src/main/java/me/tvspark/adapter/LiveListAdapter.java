package me.tvspark.adapter;

import android.app.Activity;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.LiveParcel;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.AppUtils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class LiveListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public OnItemClickListener DA;
    private Activity Db;
    private boolean isLeft;
    public List<LiveParcel> Cw = new ArrayList();
    public String DC = "";

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveParcel liveParcel);
    }



    public LiveListAdapter(Activity activity, boolean z) {
        this.Db = activity;
        this.isLeft = z;
    }

    public final LiveListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, List<LiveParcel> list) {
        this.DC = str;
        if (list != null) {
            this.Cw.clear();
            this.Cw.addAll(list);
        }
        notifyDataSetChanged();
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
        View inflate;
        if (this.isLeft) {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_live_list_left, viewGroup, false);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_live_list_right, viewGroup, false);
        }
        return new ViewHolder(inflate);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final LiveParcel liveParcel = this.Cw.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvTitle.setText(liveParcel.getChanelName());
        if (this.isLeft && this.DC.equals(liveParcel.getChanelName())) {
            viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(this.Db, R.color.colorPrimary));
        } else {
            viewHolder2.tvTitle.setTextColor(ContextCompat.getColor(this.Db, R.color.text_black));
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.LiveListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LiveListAdapter.this.DA != null) {
                    LiveListAdapter.this.DA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveParcel);
                }
            }
        });
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: me.tvspark.adapter.LiveListAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db)) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db, liveParcel.getChanelUrl());
                    return false;
                }
                ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db, liveParcel.getChanelUrl(), true);
                return false;
            }
        });
        viewHolder2.ivWebview.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.LiveListAdapter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db)) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db, liveParcel.getChanelUrl());
                } else {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveListAdapter.this.Db, liveParcel.getChanelUrl(), true);
                }
            }
        });
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_webview)
        ImageView ivWebview;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
