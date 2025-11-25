package com.example.whaletv.adapter;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.whaletv.R;
import com.example.whaletv.activity.DetailActivity;
import com.example.whaletv.activity.KSYPlayerActivity;
import com.example.whaletv.bean.EpisodeParcel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;


/* loaded from: classes2.dex */
public class EpisodeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Activity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public List<EpisodeParcel> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new ArrayList();
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwww = 0;

    /* loaded from: classes2.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_episode)
        public TextView tvEpisode;

        public ViewHolder(EpisodeAdapter episodeAdapter, View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }


    /* loaded from: classes2.dex */
    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
    }

    /* loaded from: classes2.dex */
    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, List<EpisodeParcel> list, int i);
    }

    /* loaded from: classes2.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnLongClickListener {
        public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final /* synthetic */ EpisodeParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = episodeParcel;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            EpisodeAdapter episodeAdapter = EpisodeAdapter.this;
            if (episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww || (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) == null) {
                return false;
            }
            EpisodeParcel episodeParcel = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            List<EpisodeParcel> list = episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            ut0 ut0Var = (ut0) wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            AlertDialog.Builder builder = new AlertDialog.Builder(DetailActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ut0Var.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww));
//            builder.setTitle(episodeParcel.getCount());
//            builder.setItems(new String[]{"※ 嗅探网页浏览", "※ 缓存下载本集", "※ QQ浏览器去下载", "※ 云播投屏播放", "※ DLNA投屏播放"}, new tt0(ut0Var, episodeParcel, list));
//            builder.setCancelable(true);
//            builder.create().show();
            Toast.makeText(view.getContext(), "EpisodeAdapter.onLongClick:86", Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
        public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final /* synthetic */ EpisodeParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EpisodeParcel episodeParcel, int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = episodeParcel;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toast.makeText(view.getContext(), "EpisodeAdapter.onClick:103", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(view.getContext(), KSYPlayerActivity.class);
            intent.putExtra("key_string", "");
            intent.putExtra("key_string_one", Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLink());
            view.getContext().startActivity(intent);

            EpisodeAdapter episodeAdapter = EpisodeAdapter.this;
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
                wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, episodeAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                EpisodeAdapter episodeAdapter2 = EpisodeAdapter.this;
                if (episodeAdapter2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                    return;
                }
                episodeAdapter2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getCount();
                EpisodeAdapter episodeAdapter3 = EpisodeAdapter.this;
                episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwww = episodeAdapter3.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
                episodeAdapter3.notifyDataSetChanged();
            }
        }
    }

    public EpisodeAdapter(Activity activity, List<EpisodeParcel> list, boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = "";
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = activity;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = z;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = list.get(0).getCount();
    }

    public EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int i) {
        if (i >= 0 && i < getItemCount()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getCount();
            notifyDataSetChanged();
        }
        return this;
    }

    public EpisodeAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list, int i, int i2) {
        if (list == null || list.isEmpty()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
        } else {
            if (TextUtils.isEmpty(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = list.get(0).getCount();
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);
        }
        if (i2 != -1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = i2;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        notifyDataSetChanged();
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<EpisodeParcel> list = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        int i2;
        EpisodeParcel episodeParcel = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
        ((ViewHolder) viewHolder).tvEpisode.setText(episodeParcel.getCount());
        viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeParcel, i));
        viewHolder.itemView.setOnLongClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(episodeParcel, i));
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww == this.Wwwwwwwwwwwwwwwwwwwwwwwwwww && !TextUtils.isEmpty(episodeParcel.getCount()) && this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.equals(episodeParcel.getCount())) {
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                textView = viewHolder2.tvEpisode;
                i2 = R.drawable.bg_episode_frame_sel_player;
            } else {
                viewHolder2.tvEpisode.setTextColor(ContextCompat.getColor(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, R.color.green));
                textView = viewHolder2.tvEpisode;
                i2 = R.drawable.bg_episode_frame_sel;
            }
        } else {
            ViewHolder viewHolder3 = (ViewHolder) viewHolder;
            if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                textView = viewHolder3.tvEpisode;
                i2 = R.drawable.bg_episode_frame_nor_player;
            } else {
                viewHolder3.tvEpisode.setTextColor(ContextCompat.getColor(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, R.color.text_black));
                textView = viewHolder3.tvEpisode;
                i2 = R.drawable.bg_episode_frame_nor;
            }
        }
        textView.setBackgroundResource(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater from;
        int i2;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            from = LayoutInflater.from(viewGroup.getContext());
            i2 = R.layout.item_episode_player;
        } else {
            from = LayoutInflater.from(viewGroup.getContext());
            i2 = R.layout.item_episode;
        }
        return new ViewHolder(this, from.inflate(i2, viewGroup, false));
    }
}
