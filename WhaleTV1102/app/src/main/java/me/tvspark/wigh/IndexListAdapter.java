package me.tvspark.wigh;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.R;
import me.tvspark.activity.DetailActivity;

public class IndexListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public BannerImgAdapter bannerImgAdapter;
    public Context context;
    public List<IndexParcel> listIndexParcel = new ArrayList();
//    public List<Banbean> listBanbean = new ArrayList();
    public OnBannerChangeListener onBannerChangeListener = null;

    private LayoutInflater inflater;

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = false;
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = "NONE";


    public void add(List<IndexParcel> list) {
        this.listIndexParcel.clear();
        this.listIndexParcel.addAll(list);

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
//            this.rvContent.setLayoutManager(new GridLayoutManager(context, 3));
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

    public IndexListAdapter(Context context, List<IndexParcel> list) {
        this.context = context;
        inflater = LayoutInflater.from(context);
        if (list == null || list.isEmpty() ) {
            return;
        }
        this.listIndexParcel.clear();
        this.listIndexParcel.addAll(list);

//        this.listBanbean.clear();
//        this.listBanbean.addAll(list2);
//        this.listIndexParcel =list;
//                this.listBanbean = list2;
    }

    public IndexListAdapter context(List<IndexParcel> list, String str) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = str;
        if (list != null && !list.isEmpty()) {
            this.listIndexParcel.clear();
            this.listIndexParcel.addAll(list);
            notifyDataSetChanged();
        }
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<IndexParcel> list = this.listIndexParcel;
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
//        Log.e("getItemViewType:", String.valueOf(i) + "  **  " + this.listIndexParcel.size());
        if(this.listIndexParcel.size()>0){
            if (this.listIndexParcel.get(i).getType() == 0) {
                return 0;
            }
            if (this.listIndexParcel.get(i).getType() == 1) {
                return 1;
            }
            if (this.listIndexParcel.get(i).getType() == 2) {
                return 2;
            }
            if (this.listIndexParcel.get(i).getType() == 3) {
                return 3;
            }
            return 999;
        }else {
            return 999;
        }
    }





    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
//        Log.e("onBindViewHolder:", String.valueOf(i) + "  && " +getItemViewType(i));
        TextView textView;
            if (getItemViewType(i) == 0) {
                IndexParcel indexParcel3 = this.listIndexParcel.get(i);
                BannerImgAdapter bannerImgAdapter = this.bannerImgAdapter;
                String str = "These violent delights have violent ends.";
                if (bannerImgAdapter == null) {
                    this.bannerImgAdapter = new BannerImgAdapter(this.context, listIndexParcel.get(i).getListBan());
                    ViewHolderBanner viewHolderBanner = (ViewHolderBanner) viewHolder;
                    if (viewHolderBanner.viewpager.getAdapter() == null) {
                        viewHolderBanner.viewpager.setAdapter(this.bannerImgAdapter);
                    }
                    viewHolderBanner.indicator.setViewPager(viewHolderBanner.viewpager);
                    textView = viewHolderBanner.tvIndicator;
                } else {
                    List<IndexParcel> videoList = listIndexParcel.get(i).getListBan();
                    bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//                    List<IndexParcel> arrayList = videoList == null ? new ArrayList() : videoList;
//                    bannerImgAdapter.imageIdList = arrayList;
//                    if (arrayList.isEmpty()) {
//                        bannerImgAdapter.imageIdList.add(new IndexParcel());
//                    }
                    bannerImgAdapter.notifyDataSetChanged();
                    ViewHolderBanner viewHolderBanner2 = (ViewHolderBanner) viewHolder;
                    if (listIndexParcel.get(i).getListBan().size() <= viewHolderBanner2.viewpager.getCurrentItem() || listIndexParcel.get(i).getListBan().get(viewHolderBanner2.viewpager.getCurrentItem()) == null || TextUtils.isEmpty(listIndexParcel.get(i).getListBan().get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle())) {
                        textView = viewHolderBanner2.tvIndicator;
                    } else {
                        textView = viewHolderBanner2.tvIndicator;
                        str = listIndexParcel.get(i).getListBan().get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle();
                    }
                }
                textView.setText(str);
                OnBannerChangeListener onBannerChangeListener = this.onBannerChangeListener;
                if (onBannerChangeListener == null) {
                    ViewHolderBanner viewHolderBanner3 = (ViewHolderBanner) viewHolder;
                    OnBannerChangeListener onBannerChangeListener2 = new OnBannerChangeListener(viewHolderBanner3.tvIndicator, listIndexParcel.get(i).getListBan());
                    this.onBannerChangeListener = onBannerChangeListener2;
                    viewHolderBanner3.viewpager.addOnPageChangeListener(onBannerChangeListener2);
                } else {
//                    List<IndexParcel> videoList2 = indexParcel3.getVideoList();
                    onBannerChangeListener.onBannerChangeListener.clear();
                    onBannerChangeListener.onBannerChangeListener.addAll(listIndexParcel.get(i).getListBan());
                }
                ViewHolderBanner viewHolderBanner4 = (ViewHolderBanner) viewHolder;
                if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
                    AutoScrollViewPager autoScrollViewPager = viewHolderBanner4.viewpager;
                    autoScrollViewPager.isAutoScroll = false;
                    autoScrollViewPager.handler.removeMessages(0);
                } else if (viewHolderBanner4.viewpager.isCycle) {
                    viewHolderBanner4.viewpager.startAutoScroll();
                } else {
                    if (listIndexParcel.get(i).getListBan().size() > viewHolderBanner4.viewpager.getCurrentItem() && listIndexParcel.get(i).getListBan().get(viewHolderBanner4.viewpager.getCurrentItem()) != null) {
                        viewHolderBanner4.tvIndicator.setText(listIndexParcel.get(i).getListBan().get(viewHolderBanner4.viewpager.getCurrentItem()).getTitle());
                    }
                    viewHolderBanner4.viewpager.startAutoScroll();
                }
            }else if (getItemViewType(i) == 1) {
                IndexParcel indexParcel = this.listIndexParcel.get(i);
                ViewHolderMarquee viewHolderMarquee = (ViewHolderMarquee) viewHolder;
                viewHolderMarquee.tvMarquee.setText(indexParcel.getColumnTitle());
//                viewHolderMarquee.itemView.setOnClickListener(new context(indexParcel));
            } else if (getItemViewType(i) == 2) {
                IndexParcel indexParcel2 = this.listIndexParcel.get(i);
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
                StringBuilder context2 =new StringBuilder("[ ");
                context2.append(indexParcel2.getWenUrl());
                context2.append(" ]");
                textView2.setText(context2.toString());
//                viewHolder2.tvWebName.setOnClickListener(new listIndexParcel(indexParcel2));
            } else if (getItemViewType(i) == 3) {
                ViewHolderVideo viewHolder2 = (ViewHolderVideo) viewHolder;
                IndexParcel indexParcel2 = this.listIndexParcel.get(i);
                viewHolder2.tvTitle.setText(indexParcel2.getTitle());
                viewHolder2.tvActor.setText(indexParcel2.getActor());
                Glide.with(((ViewHolderVideo) viewHolder).ivGallery.getContext()).load(indexParcel2.getCoverUrl()).into(((ViewHolderVideo) viewHolder).ivGallery);
//                viewHolder.itemView.setOnClickListener(new context(videoParcel));
//                context(this.context, indexParcel2.getCoverUrl(), indexParcel2.getTitle(), ((ViewHolderVideo) viewHolder).ivGallery, new listIndexParcel(viewHolder));

                viewHolder2.itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        Toast.makeText(viewHolder2.ivGallery.getContext(), indexParcel2.getTitle()+indexParcel2.getLink(), Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(context, DetailActivity.class);
                        intent.putExtra("key_string", indexParcel2.getLink());
                        intent.putExtra("key_integer", indexParcel2.getType());
                        intent.putExtra("key_string_one", indexParcel2.getTitle());
                        intent.putExtra("key_string_two", indexParcel2.getCoverUrl());
                        intent.putExtra("key_string_4", "");//baseUrl
                        context.startActivity(intent);
                        viewHolder2.ivGallery.getContext().startActivity(new Intent(viewHolder2.ivGallery.getContext(), DetailActivity.class));
                    }
                });
            }else {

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
                viewHolder = new ViewHolderIndex(inflater.inflate(R.layout.item_index_list, viewGroup, false));
                break;
            case 3:
                viewHolder = new ViewHolderVideo(inflater.inflate(  R.layout.item_video_list, viewGroup, false));
                break;
        }
        return viewHolder;

    }



    public class OnBannerChangeListener implements ViewPager.OnPageChangeListener {
        public TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public List<IndexParcel> onBannerChangeListener;

        public OnBannerChangeListener(TextView textView, List<IndexParcel> list) {
            this.onBannerChangeListener = list;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = textView;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (i >= this.onBannerChangeListener.size() || this.onBannerChangeListener.get(i) == null) {
//                onBannerChangeListener = listIndexParcel.get(i).listBan;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText("00000");
            } else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText(this.onBannerChangeListener.get(i).getTitle());
            }
        }
    }


    public static View viewUtil(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }



//    public class listIndexParcel implements onBannerChangeListener {
//        public final /* synthetic */ RecyclerView.ViewHolder context;
//
//        public listIndexParcel(RecyclerView.ViewHolder viewHolder) {
//            this.context = viewHolder;
//        }
//
//        @Override // me.tvspark.hp0.onBannerChangeListener
//        public void listIndexParcel() {
//        }
//
//        @Override // me.tvspark.hp0.onBannerChangeListener
//        public void context() {
//            bannerImgAdapter bannerImgAdapter = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            if (bannerImgAdapter != null) {
//                NewestContentFragment.context(NewestContentFragment.this, ((ViewHolder) this.context).ivGallery.getWidth(), ((ViewHolder) this.context).ivGallery.getHeight());
//            }
//        }
//    }
//
//    public interface onBannerChangeListener {
//        void listIndexParcel();
//
//        void context();
//    }

}
