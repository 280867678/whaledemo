package me.tvspark.adapter;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
//import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.LinearLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.adapter.CategoryAdapter;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.RoundImageView;
import me.tvspark.utils.wrapper.decoration.SpacesItemDecoration;
import me.tvspark.R;

/* loaded from: classes.dex */
public class OtherListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private boolean Ef;
    private OnCategoryClickListener Eg;
    private CategoryAdapter Eh;
    public GetedIMGWidthHeightCallback Ei;
    private boolean Ej;
    private Context context;
    private String imgReferer;
    private final int TYPE_DATA = 0;
    private final int DG = 1;
    private final int DH = 2;
    public List<VideoParcel> Cw = new ArrayList();
    private String baseUrl = "";

    /* loaded from: classes.dex */
    public interface GetedIMGWidthHeightCallback {
        void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2);
    }

    /* loaded from: classes.dex */
    public interface OnCategoryClickListener {
    }





    public OtherListAdapter(boolean z, List<VideoParcel> list, Context context, boolean z2, String str) {
        this.imgReferer = "none";
        this.imgReferer = str;
        this.context = context;
        this.Ej = z;
        if (list != null && !list.isEmpty()) {
            this.Cw.clear();
            this.Cw.addAll(list);
        }
        this.Ef = z2;
    }

    public final OtherListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list) {
        if (list != null && !list.isEmpty()) {
            this.Cw.clear();
            this.Cw.addAll(list);
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.Cw.get(i).isADPos()) {
            return 1;
        }
        return this.Cw.get(i).isCategory ? 2 : 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.Ef) {
            if (this.Cw == null) {
                return 0;
            }
            if (this.Cw.size() >= 9 || this.Cw.size() < 6) {
                if (this.Cw.size() > 9) {
                    return 9;
                }
                return this.Cw.size();
            }
            return 6;
        } else if (this.Cw == null) {
            return 0;
        } else {
            return this.Cw.size();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new ViewHolderAD(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ad_content_video_list, viewGroup, false));
        }
        if (i == 2) {
            return new ViewHolderCategory(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_category_list, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_list, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, int i) {
        final VideoParcel videoParcel = this.Cw.get(i);
        if (getItemViewType(i) == 1) {
            try {
                NativeExpressADView nativeExpressADView = videoParcel.getNativeExpressADView();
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
                    if (this.Ej) {
                        ((ViewHolderAD) viewHolder).tvNumber.setVisibility(View.GONE);
                        ((ViewHolderAD) viewHolder).tvType.setText("更新第6集");
                    }
                    nativeExpressADView.render();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (getItemViewType(i) == 2) {
            if (videoParcel.getCategotyListName() == null || videoParcel.getCategotyListName().length == 0) {
                ((ViewHolderCategory) viewHolder).llytRoot.setVisibility(View.GONE);
                return;
            }
            ViewHolderCategory viewHolderCategory = (ViewHolderCategory) viewHolder;
            viewHolderCategory.llytRoot.setVisibility(View.VISIBLE);
            if (this.Eh == null) {
                CategoryAdapter categoryAdapter = new CategoryAdapter(this.context, videoParcel.getCategotyListId(), videoParcel.getCategotyListName());
                categoryAdapter.CI = new CategoryAdapter.OnItemClickListener() { // from class: me.tvspark.adapter.OtherListAdapter.1
                    @Override // me.tvspark.adapter.CategoryAdapter.OnItemClickListener
                    public final void cD() {
                        if (OtherListAdapter.this.Eg != null) {
                            OnCategoryClickListener unused = OtherListAdapter.this.Eg;
                        }
                    }
                };
                this.Eh = categoryAdapter;
            }
            if (viewHolderCategory.rvContent.getAdapter() == null) {
                viewHolderCategory.rvContent.setAdapter(this.Eh);
            }
        } else {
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
            if (this.Ej) {
                viewHolder2.tvNumber.setVisibility(View.GONE);
                if (TextUtils.isEmpty(videoParcel.getNumber())) {
                    viewHolder2.tvType.setVisibility(View.GONE);
                } else {
                    viewHolder2.tvType.setVisibility(View.VISIBLE);
                    viewHolder2.tvType.setText(videoParcel.getNumber());
                }
            }
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.OtherListAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OtherListAdapter.this.context, OtherListAdapter.this.baseUrl, videoParcel.getLink(), videoParcel.getTitle(), videoParcel.getCoverUrl(), videoParcel.getVideoType());
                }
            });
            ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, videoParcel.getCoverUrl(), this.imgReferer, viewHolder2.ivGallery, new ImageLoader.ImgLoadCallback() { // from class: me.tvspark.adapter.OtherListAdapter.3
                @Override // me.tvspark.utils.ImageLoader.ImgLoadCallback
                public final void onReady() {
                    if (OtherListAdapter.this.Ei != null) {
                        OtherListAdapter.this.Ei.Wwwwwwwwwwwwwwwwwwwwwww(((ViewHolder) viewHolder).ivGallery.getWidth(), ((ViewHolder) viewHolder).ivGallery.getHeight());
                    }
                }
            });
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
    public class ViewHolderCategory extends RecyclerView.ViewHolder {
        @BindView(R.id.llyt_root)
        LinearLayout llytRoot;
        @BindView(R.id.rv_content)
        RecyclerView rvContent;

        public ViewHolderCategory(View view) {
            super(view);
            ButterKnife.bind(this, view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(OtherListAdapter.this.context);
            linearLayoutManager.setOrientation(0);
            this.rvContent.setLayoutManager(linearLayoutManager);
            this.rvContent.addItemDecoration(new SpacesItemDecoration(ViewUtil.dpToPx(5)));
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
