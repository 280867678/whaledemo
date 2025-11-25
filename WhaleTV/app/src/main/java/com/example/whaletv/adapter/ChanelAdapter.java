package com.example.whaletv.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.whaletv.R;
import com.example.whaletv.activity.DetailActivity;
import com.example.whaletv.bean.ChanelParcel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;


/* loaded from: classes2.dex */
public class ChanelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public List<ChanelParcel> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new ArrayList();
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;

    /* loaded from: classes2.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_chanel)
        public TextView tvChanel;
        @BindView(R.id.view_line)
        public View viewLine;

        public ViewHolder(ChanelAdapter chanelAdapter, View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }



    /* loaded from: classes2.dex */
    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
    }

    /* loaded from: classes2.dex */
    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements View.OnClickListener {
        public final /* synthetic */ int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public final /* synthetic */ ChanelParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//        public final /* synthetic */ DetailActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new DetailActivity();
        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChanelParcel chanelParcel, int i) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = chanelParcel;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toast.makeText(view.getContext(), "ChanelAdapter.onClick:69", Toast.LENGTH_SHORT).show();
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = ChanelAdapter.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            notifyDataSetChanged();
            if (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
                ((st0) wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getEpisodeList(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, -1);

                ChanelAdapter chanelAdapter = ChanelAdapter.this;
                chanelAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                chanelAdapter.notifyDataSetChanged();
            }
        }
    }

    public ChanelAdapter(Context context, List<ChanelParcel> list) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = context;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);
    }

    public ChanelAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ChanelParcel> list, int i) {
        if (list != null && !list.isEmpty()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = i;
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ChanelParcel> list = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        View view;
        int i2;
        ChanelParcel chanelParcel = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
        ((ViewHolder) viewHolder).tvChanel.setText(chanelParcel.getChanel());
        viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chanelParcel, i));
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == i) {
            viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, R.color.black));
            view = viewHolder2.viewLine;
            i2 = 0;
        } else {
            viewHolder2.tvChanel.setTextColor(ContextCompat.getColor(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, R.color.text_gray));
            view = viewHolder2.viewLine;
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(this, xxx(viewGroup, (int) R.layout.item_chanel, viewGroup, false));
    }

    public static View xxx(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }




    public class st0 implements ChanelAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        public final /* synthetic */ DetailActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public st0(DetailActivity detailActivity) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = detailActivity;
        }
    }
}
