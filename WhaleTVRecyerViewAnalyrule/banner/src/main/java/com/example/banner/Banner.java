package com.example.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.banner.adapter.BannerImgAdapter;
import com.example.banner.bean.BannerBean;
import com.example.banner.indicator.CirclePageIndicator;
import com.example.banner.listener.OnBannerChangeListener;
import com.example.banner.viewpage.AutoScrollViewPager;

import java.util.ArrayList;
import java.util.List;

public class Banner extends FrameLayout {
    public Context context;
    public BannerImgAdapter bannerImgAdapter;

    public List<BannerBean> listIndexParcel = new ArrayList();

    public OnBannerChangeListener onBannerChangeListener = null;

    public CirclePageIndicator indicator;

    public TextView tvIndicator;

    public AutoScrollViewPager viewpager;


    public Banner(@NonNull Context context) {
        super(context);
        this.context = context;
    }

    public Banner(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public Banner(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        init(context);
    }

    public Banner(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.context = context;
    }

    public void setBannerList(List<BannerBean> list) {
        bannerImgAdapter.imageIdList.clear();
        bannerImgAdapter.imageIdList.addAll(list);
        bannerImgAdapter.notifyDataSetChanged();
    }

    private void init(Context context) {
        View v = View.inflate(context, R.layout.item_index_list_banner, this);
        indicator = v.findViewById(R.id.viewpager_indicator);
        tvIndicator = v.findViewById(R.id.tv_indicator_title);
        viewpager = v.findViewById(R.id.viewpager_content);
//        this.bannerImgAdapter = new BannerImgAdapter(this.context, listIndexParcel);
//        viewpager.setAdapter(this.bannerImgAdapter);
//        indicator.setViewPager(viewpager);
//        tvIndicator.setText(listIndexParcel.get(viewpager.getCurrentItem()).getTitle());
//        this.onBannerChangeListener = new OnBannerChangeListener(tvIndicator, listIndexParcel);
//        onBannerChangeListener.onBannerChangeListener.clear();
//        onBannerChangeListener.onBannerChangeListener.addAll(listIndexParcel);
//        viewpager.addOnPageChangeListener(onBannerChangeListener);
//        viewpager.startAutoScroll();

        RelativeLayout r = new RelativeLayout(context);
        r.setBackgroundResource(R.color.transparent);
        LinearLayout l = new LinearLayout(context);
//        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, 34);
//        l.setlay
        viewpager = new AutoScrollViewPager(context);

    }
    public Banner setAdapter(BannerImgAdapter adapter) {
        if (adapter == null) {
            throw new NullPointerException("getContext().getString(R.string.banner_adapter_null_error)");
        }
//        this.bannerImgAdapter = adapter;
////        if (!isInfiniteLoop()) {
////            getAdapter().setIncreaseCount(0);
////        }
////        getAdapter().registerAdapterDataObserver(mAdapterDataObserver);
//        viewpager.setAdapter(adapter);
//        indicator.setViewPager(viewpager);

        viewpager.setAdapter(this.bannerImgAdapter);
        indicator.setViewPager(viewpager);
        tvIndicator.setText(adapter.imageIdList.get(viewpager.getCurrentItem()).getTitle());
        this.onBannerChangeListener = new OnBannerChangeListener(tvIndicator, adapter.imageIdList);
        onBannerChangeListener.onBannerChangeListener.clear();
        onBannerChangeListener.onBannerChangeListener.addAll(adapter.imageIdList);
        viewpager.addOnPageChangeListener(onBannerChangeListener);
        viewpager.startAutoScroll();
        return this;
    }

}
