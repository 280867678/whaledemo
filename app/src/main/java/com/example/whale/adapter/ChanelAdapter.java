package com.example.whale.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.whale.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;


import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;


public class ChanelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private int CJ = 0;
    public List<ChanelParcel> CS = new ArrayList();
    public OnItemClickListener CT;
    private Context context;

    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<EpisodeParcel> list);
    }


    public ChanelAdapter(Context context2) {
        this.context = context2;
    }

    public void add(List<ChanelParcel> list){
        CS.addAll(list);
        notifyDataSetChanged();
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

    @SuppressLint("WrongConstant")
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        final ChanelParcel chanelParcel = this.CS.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvChanel.setText(chanelParcel.getChanel());
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            /* class me.tvspark.adapter.ChanelAdapter.AnonymousClass1 */

            public void onClick(View view) {
                if (ChanelAdapter.this.CT != null) {
                    ChanelAdapter.this.CT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chanelParcel.getEpisodeList());
                    ChanelAdapter.this.CJ = i;
                    ChanelAdapter.this.notifyDataSetChanged();
                }
            }
        });
//        viewHolder2.ivChanel.setBackgroundResource(chanelParcel.getIcon());
        if (this.CJ == i) {
            viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.context, R.color.black));
            viewHolder2.viewLine.setVisibility(0);
            return;
        } else {
            viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.context, R.color.text_gray));

        }
        viewHolder2.viewLine.setVisibility(8);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.CS == null) {
            return 0;
        }
        return this.CS.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_chanel)
        public TextView tvChanel;
        @BindView(R.id.view_line)
        public View viewLine;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
