package me.tvspark.adapter;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.annotation.UiThread;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.utils.ViewUtil;
import me.tvspark.utils.wrapper.RoundImageView;
import me.tvspark.utils.wrapper.decoration.SpacesItemDecoration;
import me.tvspark.R;

/* loaded from: classes.dex */
public class MovieTvAnimArtListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public OnCategoryClickListener DI;
    public OnMoreCategoryClickListener DJ;
    private CategoryMovieAdapter DK;
    private CategoryMovieAdapter DL;
    private CategoryMovieAdapter DM;
    public GetedIMGWidthHeightCallback DN;
    private GenreParcel DO;
    private GenreParcel DQ;
    private GenreParcel DR;
    private boolean DT;
    private boolean DU;
    private boolean DV;
    private Context context;
    private final int TYPE_DATA = 0;
    private final int DG = 1;
    private final int DH = 2;
    public List<VideoParcel> Cw = new ArrayList();
    private boolean DS = false;
    private int DW = 0;
    private String imgReferer = "none";

    /* loaded from: classes.dex */
    public interface GetedIMGWidthHeightCallback {
        void Wwwwwwwwwwwwwwwwwwwwwww(int i, int i2);
    }

    /* loaded from: classes.dex */
    public interface OnCategoryClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GenreParcel genreParcel, GenreParcel genreParcel2, GenreParcel genreParcel3);
    }

    /* loaded from: classes.dex */
    public interface OnMoreCategoryClickListener {
        void cH();
    }



    public MovieTvAnimArtListAdapter(List<VideoParcel> list, Context context, GenreParcel genreParcel, GenreParcel genreParcel2, GenreParcel genreParcel3) {
        this.context = context;
        this.DO = genreParcel;
        this.DQ = genreParcel2;
        this.DR = genreParcel3;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.Cw.clear();
        this.Cw.addAll(list);
        cG();
    }

    public final MovieTvAnimArtListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        this.imgReferer = str;
        if (z) {
            notifyDataSetChanged();
        }
        return this;
    }

    public final MovieTvAnimArtListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list) {
        if (list != null && !list.isEmpty()) {
            this.Cw.clear();
            this.Cw.addAll(list);
            cG();
        }
        return this;
    }

    private void cG() {
        if (this.Cw == null || this.Cw.isEmpty()) {
            return;
        }
        boolean z = false;
        VideoParcel videoParcel = this.Cw.get(0);
        if (videoParcel.isCategory) {
            this.DW = 0;
            this.DT = (videoParcel.getTypeList() == null || videoParcel.getTypeList().isEmpty() || videoParcel.getTypeList().size() == 1) ? false : true;
            this.DU = (videoParcel.getAreaList() == null || videoParcel.getAreaList().isEmpty() || videoParcel.getAreaList().size() == 1) ? false : true;
            if (videoParcel.getYearList() != null && !videoParcel.getYearList().isEmpty() && videoParcel.getYearList().size() != 1) {
                z = true;
            }
            this.DV = z;
            if (this.DT) {
                this.DW++;
            }
            if (this.DU) {
                this.DW++;
            }
            if (this.DV) {
                this.DW++;
            }
        }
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
        if (this.Cw == null) {
            return 0;
        }
        return this.Cw.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new ViewHolderAD(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ad_content_video_list, viewGroup, false));
        }
        if (i == 2) {
            return new ViewHolderCategory(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_category_movie_list, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_list, viewGroup, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x018f, code lost:
        if (r6.DV != false) goto L57;
     */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(final android.support.v7.widget.RecyclerView.ViewHolder r7, int r8) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: me.tvspark.adapter.MovieTvAnimArtListAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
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
        @BindView(R.id.iv_more)
        ImageView ivMore;
        @BindView(R.id.llyt_more)
        LinearLayout llytMore;
        @BindView(R.id.llyt_root)
        LinearLayout llytRoot;
        @BindView(R.id.rv_area)
        RecyclerView rvArea;
        @BindView(R.id.rv_type)
        RecyclerView rvType;
        @BindView(R.id.rv_year)
        RecyclerView rvYear;

        public ViewHolderCategory(View view) {
            super(view);
            ButterKnife.bind(this, view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MovieTvAnimArtListAdapter.this.context);
            linearLayoutManager.setOrientation(0);
            this.rvType.setLayoutManager(linearLayoutManager);
            this.rvType.addItemDecoration(new SpacesItemDecoration(ViewUtil.dpToPx(5)));
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(MovieTvAnimArtListAdapter.this.context);
            linearLayoutManager2.setOrientation(0);
            this.rvArea.setLayoutManager(linearLayoutManager2);
            this.rvArea.addItemDecoration(new SpacesItemDecoration(ViewUtil.dpToPx(5)));
            LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(MovieTvAnimArtListAdapter.this.context);
            linearLayoutManager3.setOrientation(0);
            this.rvYear.setLayoutManager(linearLayoutManager3);
            this.rvYear.addItemDecoration(new SpacesItemDecoration(ViewUtil.dpToPx(5)));
            this.llytMore.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.MovieTvAnimArtListAdapter.ViewHolderCategory.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (MovieTvAnimArtListAdapter.this.DS) {
                        ViewHolderCategory.this.ivMore.setBackgroundResource(R.drawable.ic_more_down);
                    } else {
                        ViewHolderCategory.this.ivMore.setBackgroundResource(R.drawable.ic_more_up);
                    }
                    MovieTvAnimArtListAdapter.this.notifyItemChanged(0);
                    MovieTvAnimArtListAdapter.this.DS = !MovieTvAnimArtListAdapter.this.DS;
                    if (MovieTvAnimArtListAdapter.this.DJ != null) {
                        OnMoreCategoryClickListener onMoreCategoryClickListener = MovieTvAnimArtListAdapter.this.DJ;
                        boolean unused = MovieTvAnimArtListAdapter.this.DS;
                        onMoreCategoryClickListener.cH();
                    }
                }
            });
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
