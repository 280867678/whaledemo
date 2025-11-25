package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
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
import java.util.Collections;
import java.util.List;
import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ChanelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public OnItemClickListener CT;
    private Context context;
    public List<ChanelParcel> CS = new ArrayList();
    private int CJ = 0;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list);
    }



    public ChanelAdapter(Context context) {
        this.context = context;
    }

    public final void cE() {
        for (int i = 0; i < this.CS.size(); i++) {
            Collections.reverse(this.CS.get(i).getEpisodeList());
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_chanel, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final ChanelParcel chanelParcel = this.CS.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvChanel.setText(chanelParcel.getChanel());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.ChanelAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ChanelAdapter.this.CT != null) {
                    ChanelAdapter.this.CT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chanelParcel.getEpisodeList());
                    ChanelAdapter.this.CJ = i;
                    ChanelAdapter.this.notifyDataSetChanged();
                }
            }
        });
        viewHolder2.ivChanel.setBackgroundResource(chanelParcel.getIcon());
        if (this.CJ == i) {
            viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.context, R.color.black));
            viewHolder2.viewLine.setVisibility(View.VISIBLE);
            return;
        }
        viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.context, R.color.text_gray));
        viewHolder2.viewLine.setVisibility(View.GONE);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.CS == null) {
            return 0;
        }
        return this.CS.size();
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_chanel)
        ImageView ivChanel;
        @BindView(R.id.tv_chanel)
        TextView tvChanel;
        @BindView(R.id.view_line)
        View viewLine;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
