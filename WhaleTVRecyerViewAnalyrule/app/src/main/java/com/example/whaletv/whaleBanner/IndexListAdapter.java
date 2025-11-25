package com.example.whaletv.whaleBanner;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;
import com.example.whaletv.r.HomeAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class IndexListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public BannerImgAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public List<IndexParcel> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new ArrayList();
//    public List<Banbean> listBanbean = new ArrayList();
//    public OnBannerChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = null;

    private LayoutInflater inflater;

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = false;
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = "NONE";

    public void add(List<IndexParcel> list, List<Banbean> banList) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);

//        this.listBanbean.clear();
//        this.listBanbean.addAll(banList);
        notifyDataSetChanged();
    }


    public class ViewHolderIndex extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_icon)
        public ImageView ivIcon;
        @BindView(R.id.rv_content)
        public RecyclerView rvContent;
        @BindView(R.id.tv_title)
        public TextView tvTitle;
        @BindView(R.id.tv_web_name)
        public TextView tvWebName;

        public ViewHolderIndex(View view) {
            super(view);
            ButterKnife.bind(this, view);
//            this.rvContent.addItemDecoration(new GridSpanDecoration((int) (7 * Resources.getSystem().getDisplayMetrics().density)));
//            this.rvContent.setNestedScrollingEnabled(false);
//            this.rvContent.setLayoutManager(new GridLayoutManager(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, 3));
        }
    }



    /* loaded from: classes2.dex */
    public class ViewHolderBanner extends RecyclerView.ViewHolder {
        @BindView(R.id.viewpager_indicator)
        public CirclePageIndicator indicator;
        @BindView(R.id.tv_indicator_title)
        public TextView tvIndicator;
        @BindView(R.id.viewpager_content)
        public AutoScrollViewPager viewpager;

        public ViewHolderBanner( View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }



    /* loaded from: classes2.dex */
    public class ViewHolderMarquee extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_marquee)
        public TextView tvMarquee;

        public ViewHolderMarquee( View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }

    public class ViewHolderVideo extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        public RoundImageView ivGallery;
        @BindView(R.id.tv_actor)
        public TextView tvActor;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public ViewHolderVideo( View view) {
            super(view);
            ButterKnife.bind(this, view);
            this.ivGallery.setRectAdius((int) (3 * Resources.getSystem().getDisplayMetrics().density));
        }
    }

    public IndexListAdapter(Context context, List<IndexParcel> list,List<Banbean> list2) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = context;
        inflater = LayoutInflater.from(context);
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);

//        this.listBanbean.clear();
//        this.listBanbean.addAll(list2);
//        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww =list;
//                this.listBanbean = list2;
    }

    public IndexListAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<IndexParcel> list, String str) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = str;
        if (list != null && !list.isEmpty()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(list);
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<IndexParcel> list = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
//        0==ViewHolderMarquee
//                5==ViewHolderAD
//                        1==ViewHolderAD
//                        -1==ViewHolderBanner
        Log.e("getItemViewType:", String.valueOf(i) + "  **  " + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getType());
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getType() == 0) {
            return 0;
        }
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getType() == 1) {
            return 1;
        }
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getType() == 2) {
            return 2;
        }
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getType() == 3) {
            return 3;
        }
        return 999;
    }





    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Log.e("onBindViewHolder:", String.valueOf(i) + "  && " +getItemViewType(i));
        TextView textView;
            if (getItemViewType(i) == 0) {
                IndexParcel indexParcel3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
                BannerImgAdapter bannerImgAdapter = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                String str = "These violent delights have violent ends.";
                if (bannerImgAdapter == null) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new BannerImgAdapter(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                    ViewHolderBanner viewHolderBanner = (ViewHolderBanner) viewHolder;
                    if (viewHolderBanner.viewpager.getAdapter() == null) {
                        viewHolderBanner.viewpager.setAdapter(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                    }
                    viewHolderBanner.indicator.setViewPager(viewHolderBanner.viewpager);
                    textView = viewHolderBanner.tvIndicator;
                } else {
                    List<IndexParcel> videoList = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                    ArrayList arrayList = videoList == null ? new ArrayList() : new ArrayList(videoList);
                    bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = arrayList;
                    if (arrayList.isEmpty()) {
                        bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.add(new IndexParcel());
                    }
                    bannerImgAdapter.notifyDataSetChanged();
                    ViewHolderBanner viewHolderBanner2 = (ViewHolderBanner) viewHolder;
                    if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() <= viewHolderBanner2.viewpager.getCurrentItem() || Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(viewHolderBanner2.viewpager.getCurrentItem()) == null || TextUtils.isEmpty(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle())) {
                        textView = viewHolderBanner2.tvIndicator;
                    } else {
                        textView = viewHolderBanner2.tvIndicator;
                        str = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle();
                    }
                }
                textView.setText(str);
//                OnBannerChangeListener onBannerChangeListener = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                if (onBannerChangeListener == null) {
//                    ViewHolderBanner viewHolderBanner3 = (ViewHolderBanner) viewHolder;
//                    OnBannerChangeListener onBannerChangeListener2 = new OnBannerChangeListener(viewHolderBanner3.tvIndicator, indexParcel3.getVideoList());
//                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = onBannerChangeListener2;
//                    viewHolderBanner3.viewpager.addOnPageChangeListener(onBannerChangeListener2);
//                } else {
//                    List<VideoParcel> videoList2 = indexParcel3.getVideoList();
//                    onBannerChangeListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.clear();
//                    onBannerChangeListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.addAll(videoList2);
//                }
                ViewHolderBanner viewHolderBanner4 = (ViewHolderBanner) viewHolder;
                if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                    AutoScrollViewPager autoScrollViewPager = viewHolderBanner4.viewpager;
                    autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwww = false;
                    autoScrollViewPager.Wwwwwwwwwwwwwwwwwwwwwww.removeMessages(0);
                } else if (viewHolderBanner4.viewpager.Wwwwwwwwwwwwwwwwwwwwww) {
                } else {
                    if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > viewHolderBanner4.viewpager.getCurrentItem() && Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(viewHolderBanner4.viewpager.getCurrentItem()) != null) {
                        viewHolderBanner4.tvIndicator.setText(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(viewHolderBanner4.viewpager.getCurrentItem()).getTitle());
                    }
                    viewHolderBanner4.viewpager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
                }
            }else if (getItemViewType(i) == 1) {
                IndexParcel indexParcel = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
                ViewHolderMarquee viewHolderMarquee = (ViewHolderMarquee) viewHolder;
                viewHolderMarquee.tvMarquee.setText(indexParcel.getColumnTitle());
//                viewHolderMarquee.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(indexParcel));
            } else if (getItemViewType(i) == 2) {
                IndexParcel indexParcel2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
                ViewHolderIndex viewHolder2 = (ViewHolderIndex) viewHolder;

                viewHolder2.tvTitle.setText(indexParcel2.getColumnTitle());
                if (indexParcel2.getMoreIcon() != 0) {
                    viewHolder2.ivIcon.setBackgroundResource(indexParcel2.getMoreIcon());
                }
                if (TextUtils.isEmpty(indexParcel2.getWenUrl())) {
                    viewHolder2.tvWebName.setVisibility(View.GONE);
                    return;
                }
                viewHolder2.tvWebName.setVisibility(View.VISIBLE);
                TextView textView2 = viewHolder2.tvWebName;
                StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 =new StringBuilder("[ ");
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(indexParcel2.getWenUrl());
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.append(" ]");
                textView2.setText(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.toString());
//                viewHolder2.tvWebName.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(indexParcel2));
            } else if (getItemViewType(i) == 3) {
                ViewHolderVideo viewHolder2 = (ViewHolderVideo) viewHolder;
                IndexParcel indexParcel2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
                viewHolder2.tvTitle.setText(indexParcel2.getTitle());
                viewHolder2.tvActor.setText(indexParcel2.getActor());
                Glide.with(((ViewHolderVideo) viewHolder).ivGallery.getContext()).load(indexParcel2.getCoverUrl()).into(((ViewHolderVideo) viewHolder).ivGallery);
//                viewHolder.itemView.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel));
//                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, indexParcel2.getCoverUrl(), indexParcel2.getTitle(), ((ViewHolderVideo) viewHolder).ivGallery, new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewHolder));
                return;
            }

    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder viewHolder = null;
        switch (i) {
            case 0:
                viewHolder = new ViewHolderBanner(inflater.inflate( R.layout.item_index_list_banner, viewGroup, false));
                break;
            case 1:
                viewHolder = new ViewHolderMarquee(inflater.inflate( R.layout.item_index_list_marquee, viewGroup, false));
                break;
            case 2:
                viewHolder = new ViewHolderIndex(inflater.inflate(R.layout.item_index_list_s, viewGroup, false));
                break;
            case 3:
                viewHolder = new ViewHolderVideo(inflater.inflate(  R.layout.item_video_list_s, viewGroup, false));
                break;
        }
        return viewHolder;

    }

    public static View viewUtil(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }



//    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        public final /* synthetic */ RecyclerView.ViewHolder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerView.ViewHolder viewHolder) {
//            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = viewHolder;
//        }
//
//        @Override // me.tvspark.hp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.hp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            if (wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww != null) {
//                NewestContentFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NewestContentFragment.this, ((ViewHolder) this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).ivGallery.getWidth(), ((ViewHolder) this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww).ivGallery.getHeight());
//            }
//        }
//    }
//
//    public interface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//
//        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//    }

}
