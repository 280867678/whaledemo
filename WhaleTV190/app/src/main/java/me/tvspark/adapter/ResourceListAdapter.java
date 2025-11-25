package me.tvspark.adapter;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.ResourceParcel;
import me.tvspark.model.WebSourceManager;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ResourceListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private boolean EG;
    private int EH;
    private int EI;
    private String baseUrl;
    private Context context;
    private final int TYPE_DATA = 0;
    private final int DG = 1;
    private final int EF = 2;
    public List<ResourceParcel> Cw = new ArrayList();
    private String imgReferer = "none";







    public ResourceListAdapter(List<ResourceParcel> list, Context context, boolean z, String str) {
        this.baseUrl = "";
        this.context = context;
        this.baseUrl = str;
        this.EG = z;
        if (z) {
            this.EH = -1;
            this.EI = 1;
        } else {
            this.EH = 0;
            this.EI = 0;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
    }

    public final ResourceListAdapter cI() {
        this.Cw.clear();
        notifyDataSetChanged();
        return this;
    }

    public final ResourceListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str) {
        this.baseUrl = str;
        if (list != null && !list.isEmpty()) {
            this.Cw.clear();
            this.Cw.addAll(list);
            notifyDataSetChanged();
        }
        if (WebSourceManager.dj() != null) {
            this.imgReferer = WebSourceManager.dj().getImgReferer();
        }
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.EG && i == 0) {
            return 2;
        }
        return this.Cw.get(i + this.EH).isADPos() ? 1 : 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.Cw == null ? this.EI + 0 : this.Cw.size() + this.EI;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new ViewHolderTXT(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_txt_resource, viewGroup, false));
        }
        if (i == 1) {
            return new ViewHolderAD(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ad_resource_list, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_resource_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 2) {
            TextView textView = ((ViewHolderTXT) viewHolder).tvTitle;
            textView.setText(this.context.getResources().getString(R.string.search_from) + this.baseUrl);
        } else if (getItemViewType(i) == 1) {
            try {
                ResourceParcel resourceParcel = this.Cw.get(this.EH + i);
                ((ViewHolderAD) viewHolder).tvTitle.setText("各位看官老爷们 广告了解一下噻");
                int i2 = i - 2;
                if (i2 >= 0) {
                    ((ViewHolderAD) viewHolder).tvDesc.setText(this.Cw.get(i2).getDesc());
                    ((ViewHolderAD) viewHolder).tvTag.setText(this.Cw.get(i2).getTag());
                }
                ((ViewHolderAD) viewHolder).flytAD.setVisibility(View.VISIBLE);
                ((ViewHolderAD) viewHolder).ivPic.setVisibility(4);
                NativeExpressADView nativeExpressADView = resourceParcel.getNativeExpressADView();
                if (nativeExpressADView == null) {
                    return;
                }
                if (((ViewHolderAD) viewHolder).flytAD.getChildCount() <= 0 || ((ViewHolderAD) viewHolder).flytAD.getChildAt(0) != nativeExpressADView) {
                    if (((ViewHolderAD) viewHolder).flytAD.getChildCount() > 0) {
                        ((ViewHolderAD) viewHolder).flytAD.removeAllViews();
                    }
                    if (nativeExpressADView.getParent() != null) {
                        ((ViewGroup) nativeExpressADView.getParent()).removeView(nativeExpressADView);
                    }
                    ((ViewHolderAD) viewHolder).flytAD.addView(nativeExpressADView);
                    nativeExpressADView.render();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            final ResourceParcel resourceParcel2 = this.Cw.get(i + this.EH);
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            viewHolder2.tvTitle.setText(resourceParcel2.getTitle());
            viewHolder2.tvDesc.setText(resourceParcel2.getDesc());
            TextView textView2 = viewHolder2.tvTag;
            textView2.setText(this.baseUrl + " " + resourceParcel2.getTag());
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.ResourceListAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResourceListAdapter.this.context, resourceParcel2.getLink(), resourceParcel2.getTitle(), resourceParcel2.getCoverUrl());
                }
            });
            if (TextUtils.isEmpty(resourceParcel2.getCoverUrl())) {
                viewHolder2.ivPic.setVisibility(View.GONE);
                return;
            }
            viewHolder2.ivPic.setVisibility(View.VISIBLE);
            ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, resourceParcel2.getCoverUrl(), viewHolder2.ivPic, this.imgReferer);
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolderTXT extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolderTXT(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolderAD extends RecyclerView.ViewHolder {
        @BindView(R.id.flyt_ad)
        FrameLayout flytAD;
        @BindView(R.id.iv_pic)
        ImageView ivPic;
        @BindView(R.id.tv_desc)
        TextView tvDesc;
        @BindView(R.id.tv_tag)
        TextView tvTag;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolderAD(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_pic)
        ImageView ivPic;
        @BindView(R.id.tv_desc)
        TextView tvDesc;
        @BindView(R.id.tv_tag)
        TextView tvTag;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
