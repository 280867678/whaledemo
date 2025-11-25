package com.example.whaletv.ban;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class BanerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>{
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
        try{
            notifyDataSetChanged();
        }catch (Exception e){
            Log.e("FUCK+++++++",e.toString());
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




    public BanerAdapter(Context context, List<IndexParcel> list) {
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

    public BanerAdapter context(List<IndexParcel> list, String str) {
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
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Log.e("onBindViewHolder:", String.valueOf(i) + "  && " +getItemViewType(i));
        TextView textView;
        IndexParcel indexParcel3 = this.listIndexParcel.get(i);
        BannerImgAdapter bannerImgAdapter = this.bannerImgAdapter;
        String str = "These violent delights have violent ends.";
        if (bannerImgAdapter == null) {
            this.bannerImgAdapter = new BannerImgAdapter(this.context, listIndexParcel);
            ViewHolderBanner viewHolderBanner = (ViewHolderBanner) viewHolder;
            if (viewHolderBanner.viewpager.getAdapter() == null) {
                viewHolderBanner.viewpager.setAdapter(this.bannerImgAdapter);
            }
            viewHolderBanner.indicator.setViewPager(viewHolderBanner.viewpager);
            textView = viewHolderBanner.tvIndicator;
        } else {
            List<IndexParcel> videoList = listIndexParcel;
            bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwww = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            List<IndexParcel> arrayList = videoList == null ? new ArrayList() : videoList;
            bannerImgAdapter.imageIdList = arrayList;
            if (arrayList.isEmpty()) {
                bannerImgAdapter.imageIdList.add(new IndexParcel());
            }
            bannerImgAdapter.notifyDataSetChanged();
            ViewHolderBanner viewHolderBanner2 = (ViewHolderBanner) viewHolder;
            if (listIndexParcel.size() <= viewHolderBanner2.viewpager.getCurrentItem() || listIndexParcel.get(viewHolderBanner2.viewpager.getCurrentItem()) == null || TextUtils.isEmpty(listIndexParcel.get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle())) {
                textView = viewHolderBanner2.tvIndicator;
            } else {
                textView = viewHolderBanner2.tvIndicator;
                str = listIndexParcel.get(viewHolderBanner2.viewpager.getCurrentItem()).getTitle();
            }
        }
        textView.setText(str);
        OnBannerChangeListener onBannerChangeListener = this.onBannerChangeListener;
        if (onBannerChangeListener == null) {
            ViewHolderBanner viewHolderBanner3 = (ViewHolderBanner) viewHolder;
            OnBannerChangeListener onBannerChangeListener2 = new OnBannerChangeListener(viewHolderBanner3.tvIndicator, listIndexParcel);
            this.onBannerChangeListener = onBannerChangeListener2;
            viewHolderBanner3.viewpager.addOnPageChangeListener(onBannerChangeListener2);
        } else {
//                    List<IndexParcel> videoList2 = indexParcel3.getVideoList();
            onBannerChangeListener.onBannerChangeListener.clear();
            onBannerChangeListener.onBannerChangeListener.addAll(listIndexParcel);
        }
        ViewHolderBanner viewHolderBanner4 = (ViewHolderBanner) viewHolder;
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
            AutoScrollViewPager autoScrollViewPager = viewHolderBanner4.viewpager;
            autoScrollViewPager.isAutoScroll = false;
            autoScrollViewPager.handler.removeMessages(0);
        } else if (viewHolderBanner4.viewpager.isCycle) {
        } else {
            if (listIndexParcel.size() > viewHolderBanner4.viewpager.getCurrentItem() && listIndexParcel.get(viewHolderBanner4.viewpager.getCurrentItem()) != null) {
                viewHolderBanner4.tvIndicator.setText(listIndexParcel.get(viewHolderBanner4.viewpager.getCurrentItem()).getTitle());
            }
//            viewHolderBanner4.viewpager.startAutoScroll();
        }

    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {

        return new ViewHolderBanner(inflater.inflate( R.layout.item_index_list_banner_s, viewGroup, false));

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
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText("");
            } else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setText(this.onBannerChangeListener.get(i).getTitle());
            }
        }
    }





}
