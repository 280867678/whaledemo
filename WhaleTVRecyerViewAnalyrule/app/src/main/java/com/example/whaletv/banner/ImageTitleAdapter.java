package com.example.whaletv.banner;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;
import com.example.whaletv.r.Ban;
import com.youth.banner.adapter.BannerAdapter;

import java.util.List;

/**
 * banner轮播图适配器 图片+标题
 */

public class ImageTitleAdapter extends BannerAdapter<Ban,TitleHolder> {


    public ImageTitleAdapter(List<Ban> datas) {
        super(datas);
    }


    @Override
    public TitleHolder onCreateHolder(ViewGroup parent, int viewType) {
        return new TitleHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.banner_title_image,parent,false));

    }

    @Override
    public void onBindView(TitleHolder holder, Ban data, int position, int size) {
        Glide.with(holder.imageView)
                .load(data.getImgUrl())
                .thumbnail(Glide.with(holder.itemView).load(R.drawable.loading))
                .into(holder.imageView);
        holder.textView.setText(data.getTitle());
    }


}
