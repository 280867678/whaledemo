package me.tvspark.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
//import androidx.core.content.ContextCompat;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class CategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    OnItemClickListener CI;
    private int CJ = 0;
    private int[] CK;
    private String[] CL;
    private Context context;

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void cD();
    }



    public CategoryAdapter(Context context, int[] iArr, String[] strArr) {
        this.context = context;
        this.CK = iArr;
        this.CL = strArr;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_category, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, @SuppressLint("RecyclerView") final int i) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvCategory.setText(this.CL[i]);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.CategoryAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CategoryAdapter.this.CI != null) {
                    OnItemClickListener onItemClickListener = CategoryAdapter.this.CI;
                    int[] unused = CategoryAdapter.this.CK;
                    String[] unused2 = CategoryAdapter.this.CL;
                    onItemClickListener.cD();
                    CategoryAdapter.this.CJ = i;
                    CategoryAdapter.this.notifyDataSetChanged();
                }
            }
        });
        if (this.CJ == i) {
            viewHolder2.tvCategory.setTextColor(ContextCompat.getColor(this.context, R.color.white));
            viewHolder2.tvCategory.setBackgroundResource(R.drawable.shape_bg_category);
            return;
        }
        viewHolder2.tvCategory.setTextColor(ContextCompat.getColor(this.context, R.color.black));
        viewHolder2.tvCategory.setBackgroundResource(R.drawable.shape_trans);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.CL == null) {
            return 0;
        }
        return this.CL.length;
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
