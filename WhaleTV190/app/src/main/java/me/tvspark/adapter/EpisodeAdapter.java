package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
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
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.R;

/* loaded from: classes.dex */
public class EpisodeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Activity Db;
    public OnItemClickListener Dc;
    public OnItemLongClickListener Dd;
    private boolean De;
    public EpisodeParcel Df;
    public List<EpisodeParcel> CS = new ArrayList();
    public int CJ = 0;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i);
    }

    /* loaded from: classes.dex */
    public interface OnItemLongClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel);
    }



    public EpisodeAdapter(Activity activity, List<EpisodeParcel> list, boolean z) {
        this.Db = activity;
        this.De = z;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.CS.clear();
        this.CS.addAll(list);
    }

    public final EpisodeParcel cF() {
        return this.Df == null ? new EpisodeParcel() : this.Df;
    }

    public final EpisodeAdapter Wwwwwwww(String str) {
        if (!TextUtils.isEmpty(str) && this.CS != null && !this.CS.isEmpty()) {
            int i = 0;
            while (true) {
                if (i >= this.CS.size()) {
                    break;
                } else if (str.equals(this.CS.get(i).getCount())) {
                    this.CJ = i;
                    this.Df = this.CS.get(i);
                    break;
                } else {
                    i++;
                }
            }
            notifyDataSetChanged();
        }
        return this;
    }

    public final EpisodeAdapter Kkkkkkkkkkkkkkkkk(int i) {
        if (i >= 0 && i < getItemCount() && this.CJ != i) {
            this.CJ = i;
            this.Df = this.CS.get(i);
            notifyDataSetChanged();
        }
        return this;
    }

    public final EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list) {
        if (list != null && !list.isEmpty()) {
            this.CS.clear();
            this.CS.addAll(list);
            if (this.CJ < this.CS.size()) {
                this.Df = this.CS.get(this.CJ);
            }
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        if (this.De) {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_episode_player, viewGroup, false);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_episode, viewGroup, false);
        }
        return new ViewHolder(inflate);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final EpisodeParcel episodeParcel = this.CS.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvEpisode.setText(episodeParcel.getCount());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.EpisodeAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EpisodeAdapter.this.Dc != null) {
                    EpisodeAdapter.this.Dc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeParcel, EpisodeAdapter.this.CS, i);
                    if (EpisodeAdapter.this.De) {
                        return;
                    }
                    EpisodeAdapter.this.CJ = i;
                    EpisodeAdapter.this.Df = episodeParcel;
                    EpisodeAdapter.this.notifyDataSetChanged();
                }
            }
        });
        viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: me.tvspark.adapter.EpisodeAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (EpisodeAdapter.this.De || EpisodeAdapter.this.Dd == null) {
                    return false;
                }
                EpisodeAdapter.this.Dd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeParcel);
                EpisodeAdapter.this.CJ = i;
                EpisodeAdapter.this.Df = episodeParcel;
                EpisodeAdapter.this.notifyDataSetChanged();
                return false;
            }
        });
        if (this.CJ == i) {
            if (this.De) {
                viewHolder2.tvEpisode.setBackgroundResource(R.drawable.bg_episode_frame_sel_player);
                return;
            }
            viewHolder2.tvEpisode.setTextColor(ContextCompat.getColor(this.Db, R.color.green));
            viewHolder2.tvEpisode.setBackgroundResource(R.drawable.bg_episode_frame_sel);
        } else if (this.De) {
            viewHolder2.tvEpisode.setBackgroundResource(R.drawable.bg_episode_frame_nor_player);
        } else {
            viewHolder2.tvEpisode.setTextColor(ContextCompat.getColor(this.Db, R.color.text_black));
            viewHolder2.tvEpisode.setBackgroundResource(R.drawable.bg_episode_frame_nor);
        }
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
        @BindView(R.id.tv_episode)
        TextView tvEpisode;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
