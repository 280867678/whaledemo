package me.tvspark.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.utils.ActivityJump;
import me.tvspark.utils.ImageLoader;
import me.tvspark.utils.wrapper.autoScrollPager.adapter.RecyclingPagerAdapter;
import me.tvspark.R;

/* loaded from: classes.dex */
public class BannerImgAdapter extends RecyclingPagerAdapter {
    List<VideoParcel> CD;
    private boolean CE;
    private Context context;
    private int size;
    private final int CF = -9900;
    String imgReferer = "none";

    public BannerImgAdapter(Context context, List<VideoParcel> list) {
        this.context = context;
        this.CD = list == null ? new ArrayList() : new ArrayList(list);
        this.size = list == null ? 0 : list.size();
        if (this.size == 0) {
            VideoParcel videoParcel = new VideoParcel();
            videoParcel.setVideoType(-9900);
            this.CD.add(videoParcel);
        }
        this.CE = false;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        int size = this.CD == null ? 0 : this.CD.size();
        if (this.CE) {
            return Integer.MAX_VALUE;
        }
        return size;
    }

    @Override // me.tvspark.utils.wrapper.autoScrollPager.adapter.RecyclingPagerAdapter
    public final View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        ViewHolder viewHolder;
        VideoParcel videoParcel = this.CD.get(i);
        if (view == null) {
            viewHolder = new ViewHolder((byte) 0);
            view2 = LayoutInflater.from(this.context).inflate(R.layout.item_banner_img, viewGroup, false);
            viewHolder.CH = (ImageView) view2.findViewById(R.id.imageview);
            viewHolder.flytAD = (FrameLayout) view2.findViewById(R.id.flyt_ad);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        if (videoParcel != null && videoParcel.isADPos) {
            viewHolder.flytAD.setVisibility(View.VISIBLE);
            viewHolder.CH.setVisibility(View.GONE);
            NativeExpressADView nativeExpressADView = videoParcel.getNativeExpressADView();
            if (nativeExpressADView != null && (viewHolder.flytAD.getChildCount() <= 0 || viewHolder.flytAD.getChildAt(0) != nativeExpressADView)) {
                try {
                    if (viewHolder.flytAD.getChildCount() > 0) {
                        viewHolder.flytAD.removeAllViews();
                    }
                    if (nativeExpressADView.getParent() != null) {
                        ((ViewGroup) nativeExpressADView.getParent()).removeView(nativeExpressADView);
                    }
                    viewHolder.flytAD.addView(nativeExpressADView);
                    nativeExpressADView.render();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            viewHolder.flytAD.setVisibility(View.GONE);
            viewHolder.CH.setVisibility(View.VISIBLE);
            viewHolder.CH.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.adapter.BannerImgAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    if (BannerImgAdapter.this.CD.get(i) == null || ((VideoParcel) BannerImgAdapter.this.CD.get(i)).getVideoType() == -9900) {
                        return;
                    }
                    ActivityJump.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BannerImgAdapter.this.context, "", ((VideoParcel) BannerImgAdapter.this.CD.get(i)).getLink(), ((VideoParcel) BannerImgAdapter.this.CD.get(i)).getTitle(), ((VideoParcel) BannerImgAdapter.this.CD.get(i)).getCoverUrl(), ((VideoParcel) BannerImgAdapter.this.CD.get(i)).getVideoType());
                }
            });
            if (this.CD.get(i) == null || this.CD.get(i).getVideoType() == -9900) {
                ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, viewHolder.CH);
            } else {
                ImageLoader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, this.CD.get(i).getCoverUrl(), viewHolder.CH, this.imgReferer);
            }
        }
        return view2;
    }

    /* loaded from: classes.dex */
    static class ViewHolder {
        ImageView CH;
        FrameLayout flytAD;

        private ViewHolder() {
        }

        /* synthetic */ ViewHolder(byte b) {
            this();
        }
    }
}
