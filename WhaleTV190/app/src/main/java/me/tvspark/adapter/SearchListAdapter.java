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
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.RoundImageView;
import me.tvspark.R;

/* loaded from: classes.dex */
public class SearchListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public GetedIMGWidthHeightCallback EO;
    private String baseUrl;
    private Context context;
    private String imgReferer;
    private final int TYPE_DATA = 0;
    private final int DG = 1;
    private final int EF = 2;
    public List<VideoParcel> Cw = new ArrayList();

    /* loaded from: classes.dex */
    public interface GetedIMGWidthHeightCallback {
        void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2);
    }







    public SearchListAdapter(List<VideoParcel> list, Context context, String str, String str2) {
        this.imgReferer = "none";
        this.baseUrl = "";
        this.imgReferer = str2;
        this.baseUrl = str;
        this.context = context;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
    }

    public final SearchListAdapter cJ() {
        this.Cw.clear();
        notifyDataSetChanged();
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 2;
        }
        return this.Cw.get(i - 1).isADPos() ? 1 : 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.Cw == null) {
            return 1;
        }
        return this.Cw.size() + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return new ViewHolderTXT(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_txt, viewGroup, false));
        }
        if (i == 1) {
            return new ViewHolderAD(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ad_content_video_list, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 2) {
            TextView textView = ((ViewHolderTXT) viewHolder).tvTitle;
            textView.setText(this.context.getResources().getString(R.string.search_from) + this.baseUrl);
        } else if (getItemViewType(i) == 1) {
            try {
                NativeExpressADView nativeExpressADView = this.Cw.get(i - 1).getNativeExpressADView();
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
            final VideoParcel videoParcel = this.Cw.get(i - 1);
            ViewHolder viewHolder2 = (ViewHolder) viewHolder;
            viewHolder2.tvTitle.setText(videoParcel.getTitle());
            viewHolder2.tvActor.setText(videoParcel.getActor());
            if (TextUtils.isEmpty(videoParcel.getType())) {
                viewHolder2.tvType.setVisibility(View.GONE);
            } else {
                viewHolder2.tvType.setVisibility(View.VISIBLE);
                viewHolder2.tvType.setText(videoParcel.getType());
            }
            if (TextUtils.isEmpty(videoParcel.getNumber())) {
                viewHolder2.tvNumber.setVisibility(View.GONE);
            } else {
                viewHolder2.tvNumber.setVisibility(View.VISIBLE);
                viewHolder2.tvNumber.setText(videoParcel.getNumber());
            }
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.SearchListAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SearchListAdapter.this.context, SearchListAdapter.this.baseUrl, videoParcel.getLink(), videoParcel.getTitle(), videoParcel.getCoverUrl(), videoParcel.getVideoType());
                }
            });
            ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, videoParcel.getCoverUrl(), this.imgReferer, viewHolder2.ivGallery, new ImageLoader.ImgLoadCallback() { // from class: me.tvspark.adapter.SearchListAdapter.2
                @Override // me.tvspark.utils.ImageLoader.ImgLoadCallback
                public final void onReady() {
                    if (SearchListAdapter.this.EO != null) {
                        SearchListAdapter.this.EO.Wwwwwwwwwwwwwwwwwwwwwww(((ViewHolder) viewHolder).ivGallery.getWidth(), ((ViewHolder) viewHolder).ivGallery.getHeight());
                    }
                }
            });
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
        @BindView(R.id.tv_number)
        TextView tvNumber;
        @BindView(R.id.tv_type)
        TextView tvType;

        public ViewHolderAD(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        RoundImageView ivGallery;
        @BindView(R.id.tv_actor)
        TextView tvActor;
        @BindView(R.id.tv_number)
        TextView tvNumber;
        @BindView(R.id.tv_title)
        TextView tvTitle;
        @BindView(R.id.tv_type)
        TextView tvType;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
            this.ivGallery.setRectAdius(ViewUtil.dpToPx(1));
        }
    }
}
