package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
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
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.R;

/* loaded from: classes.dex */
public class CategoryMovieAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private int CJ = 0;
    OnItemClickListener CO;
    private List<GenreParcel> CP;
    private Context context;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel);
    }



    public CategoryMovieAdapter(Context context, List<GenreParcel> list) {
        this.CP = new ArrayList();
        this.context = context;
        this.CP = list;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_category, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        if (TextUtils.isEmpty(this.CP.get(i).getName())) {
            ((ViewHolder) viewHolder).tvCategory.setText("全部");
        } else {
            ((ViewHolder) viewHolder).tvCategory.setText(this.CP.get(i).getName().replace(",", "-"));
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.CategoryMovieAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CategoryMovieAdapter.this.CO != null) {
                    CategoryMovieAdapter.this.CO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((GenreParcel) CategoryMovieAdapter.this.CP.get(i));
                    CategoryMovieAdapter.this.CJ = i;
                    CategoryMovieAdapter.this.notifyDataSetChanged();
                }
            }
        });
        if (this.CJ == i) {
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            viewHolder2.tvCategory.setTextColor(ContextCompat.getColor(this.context, R.color.white));
            viewHolder2.tvCategory.setBackgroundResource(R.drawable.shape_bg_category);
            return;
        }
        ViewHolder viewHolder3 = (ViewHolder) viewHolder;
        viewHolder3.tvCategory.setTextColor(ContextCompat.getColor(this.context, R.color.black));
        viewHolder3.tvCategory.setBackgroundResource(R.drawable.shape_trans);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.CP == null) {
            return 0;
        }
        return this.CP.size();
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_category)
        TextView tvCategory;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
