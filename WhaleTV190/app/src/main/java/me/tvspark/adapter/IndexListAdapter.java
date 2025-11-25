package me.tvspark.adapter;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
//import androidx.recyclerview.widget.GridLayoutManager;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.GridLayoutManager;
import  androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.tvspark.data.bean.IndexParcel;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.autoScrollPager.OnBannerChangeListener;
import me.tvspark.utils.wrapper.autoScrollPager.indicator.CirclePageIndicator;
import me.tvspark.utils.wrapper.autoScrollPager.viewpager.AutoScrollViewPager;
import me.tvspark.utils.wrapper.decoration.GridSpanDecoration;
import me.tvspark.R;

/* loaded from: classes.dex */
public class IndexListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private BannerImgAdapter Dr;
    public MoreClickListener Du;
    private Context context;
    private List<IndexParcel> CS = new ArrayList();
    private Map<Integer, OtherListAdapter> Dq = new HashMap();
    private OnBannerChangeListener Ds = null;
    private boolean Dt = false;
    private String imgReferer = "none";

    /* loaded from: classes.dex */
    public interface MoreClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IndexParcel indexParcel);
    }





    public IndexListAdapter(Context context, List<IndexParcel> list) {
        this.context = context;
        this.Dq.clear();
        if (list.isEmpty()) {
            return;
        }
        this.CS.clear();
        this.CS.addAll(list);
    }

    public final IndexListAdapter Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        this.Dt = z;
        notifyItemChanged(0);
        return this;
    }

    public final IndexListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<IndexParcel> list, String str) {
        this.imgReferer = str;
        if (list != null && !list.isEmpty()) {
            this.Dq.clear();
            this.CS.clear();
            this.CS.addAll(list);
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.CS.get(i).getType() == -1) {
            return -1;
        }
        if (this.CS.get(i).isADPos) {
            return 5;
        }
        return TbsLog.TBSLOG_CODE_SDK_INIT;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -1) {
            return new ViewHolderBanner(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_index_list_banner, viewGroup, false));
        }
        if (i == 5) {
            return new ViewHolderAD(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ad_index_video_list, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_index_list, viewGroup, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ff  */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(RecyclerView.ViewHolder r9, int r10) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: me.tvspark.adapter.IndexListAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.CS == null) {
            return 0;
        }
        return this.CS.size();
    }

    /* loaded from: classes.dex */
    public class ViewHolderBanner extends RecyclerView.ViewHolder {
        @BindView(R.id.viewpager_indicator)
        CirclePageIndicator indicator;
        @BindView(R.id.tv_indicator_title)
        TextView tvIndicator;
        @BindView(R.id.viewpager_content)
        AutoScrollViewPager viewpager;

        public ViewHolderBanner(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_icon)
        ImageView ivIcon;
        @BindView(R.id.llyt_more)
        LinearLayout llytMore;
        @BindView(R.id.rv_content)
        RecyclerView rvContent;
        @BindView(R.id.tv_more)
        TextView tvMore;
        @BindView(R.id.tv_title)
        TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
            this.rvContent.addItemDecoration(new GridSpanDecoration(ViewUtil.dpToPx(6)));
            this.rvContent.setNestedScrollingEnabled(false);
            this.rvContent.setLayoutManager(new GridLayoutManager(IndexListAdapter.this.context, 3));
        }
    }

    /* loaded from: classes.dex */
    public class ViewHolderAD extends RecyclerView.ViewHolder {
        @BindView(R.id.flyt_ad)
        FrameLayout flytAD;

        public ViewHolderAD(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }
}
