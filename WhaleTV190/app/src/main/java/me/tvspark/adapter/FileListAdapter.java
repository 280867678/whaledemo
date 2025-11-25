package me.tvspark.adapter;

import android.content.ClipboardManager;
import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import java.util.List;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.R;

/* loaded from: classes.dex */
public class FileListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<GenreParcel> Cw;
    private Context mContext;



    public FileListAdapter(List<GenreParcel> list, Context context) {
        this.Cw = list;
        this.mContext = context;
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
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_download_file_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final GenreParcel genreParcel = this.Cw.get(i);
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.tvTitle.setText(genreParcel.getName());
        viewHolder2.tvTitle.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.FileListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((ClipboardManager) FileListAdapter.this.mContext.getSystemService("clipboard")).setText(genreParcel.getLink());
                Context context = FileListAdapter.this.mContext;
                Toast.makeText(context, "已复制：" + genreParcel.getLink(), 1).show();
            }
        });
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
