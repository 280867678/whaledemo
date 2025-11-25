package com.example.whaletv.ban;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;


import com.example.whaletv.R;



import java.util.ArrayList;
import java.util.List;

/**
 * ImagePagerAdapter
 *
 * @author <a href="http://www.trinea.cn" target="_blank">Trinea</a> 2014-2-23
 */
/* loaded from: classes2.dex */
public class BannerImgAdapter extends RecyclingPagerAdapter {
    public String Wwwwwwwwwwwwwwwwwwwwwwwwww = "NONE";
    public Context       context;
    public List<IndexParcel> imageIdList;

    public int           size;
    public boolean       isInfiniteLoop;

    public BannerImgAdapter(Context context, List<IndexParcel> imageIdList) {
        this.context = context;
        this.imageIdList = imageIdList == null ? new ArrayList() : new ArrayList(imageIdList);
        this.size = imageIdList == null ? 0 : imageIdList.size();
        if (size == 0) {
            this.imageIdList.add(new IndexParcel());
        }
        isInfiniteLoop = false;
    }

    @Override
    public int getCount() {
        // Infinite loop
//        return isInfiniteLoop ? Integer.MAX_VALUE : ListUtils.getSize(imageIdList);
//        List<IndexParcel> list = this.imageIdList;
        int size = this.imageIdList == null ? 0 : this.imageIdList.size();
        if (this.isInfiniteLoop) {
            return Integer.MAX_VALUE;
        }
        return size;
    }

    /**
     * get really position
     *
     * @param position
     * @return
     */
    private int getPosition(int position) {
        return isInfiniteLoop ? position % size : position;
    }

    @Override
    public View getView(int position, View view, ViewGroup container) {
        ViewHolder holder;
        if (view == null) {
            holder = new ViewHolder();

//            view = holder.imageView = new ImageView(context);
//            view.setTag(holder);
            view = LayoutInflater.from(this.context).inflate(R.layout.item_banner_img_s, container, false);
            holder.imageView = (ImageView) view.findViewById(R.id.imageview);
            holder.frameLayout = (FrameLayout) view.findViewById(R.id.flyt_ad);
            view.setTag(holder);
        } else {
            holder = (ViewHolder)view.getTag();
        }
//        holder.imageView.setImageResource(imageIdList.get(getPosition(position)));
        holder.frameLayout.setVisibility(View.GONE);
        holder.imageView.setVisibility(View.VISIBLE);
//        this.e = CApplication.BASE_URL_INDEX.equals("http://m.babayu.com") | CApplication.BASE_URL_INDEX.equals("http://m.kkkkmao.com") | CApplication.BASE_URL_INDEX.equals("https://m.kankanwu.com");
        holder.imageView.setOnClickListener(new View.OnClickListener() { // from class: me.tvspark.wrapper.adapter.BannerImgAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Toast.makeText(context,"位置"+position+"",Toast.LENGTH_SHORT).show();
//                ActivityJump.a(BannerImgAdapter.this.b, BannerImgAdapter.this.e, ((VideoParcel) BannerImgAdapter.this.a.get(position)).getLink(), ((VideoParcel) BannerImgAdapter.this.a.get(position)).getTitle(), ((VideoParcel) BannerImgAdapter.this.a.get(position)).getCoverUrl(), ((VideoParcel) BannerImgAdapter.this.a.get(position)).getVideoType(), ((VideoParcel) BannerImgAdapter.this.a.get(position)).getType());
            }
        });
        ImageLoader.a(this.context, this.imageIdList.get(position).getCoverUrl(), holder.imageView);
        return view;
    }

    private static class ViewHolder {

        ImageView imageView;
        FrameLayout frameLayout;
    }

    /**
     * @return the isInfiniteLoop
     */
    public boolean isInfiniteLoop() {
        return isInfiniteLoop;
    }

    /**
     * @param isInfiniteLoop the isInfiniteLoop to set
     */
    public BannerImgAdapter setInfiniteLoop(boolean isInfiniteLoop) {
        this.isInfiniteLoop = isInfiniteLoop;
        return this;
    }
}

