package com.example.whaletv.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.view.PointerIconCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;
import com.example.whaletv.activity.DetailActivity;
import com.example.whaletv.activity.WebSnifferActivity;
import com.example.whaletv.bean.VideoParcel;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class IndexAdapter extends RecyclerView.Adapter<IndexAdapter.ViewHolder> {
    private List<VideoParcel> mVideoParcelList = new ArrayList<>();  //数据源，在new此类的时候传入
    private Context mContext;

    //静态内部类， 每个条目对应的布局
    static class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_head)
        public ImageView ivHead;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);//此处进行绑定
        }

    }

    //IndexAdapter的构造方法，加入了数据源参数，在构造的时候赋值给mFruitList
    public IndexAdapter(Context context) {
        mContext = context;
    }

    //用于创建ViewHolder实例,并把加载的布局传入到ViewHolder的构造函数去
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Log.e("IndexAdapter:onCreateViewHolder:", String.valueOf(viewType));
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_home_main, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    //是用于对子项的数据进行赋值,会在每个子项被滚动到屏幕内时执行。position得到当前项的Fruit实例
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        VideoParcel video = mVideoParcelList.get(position);
//        holder.fruitImage.setImageResource(fruit.getImageId());
//        holder.fruitName.setText(fruit.getName());
//        holder.ivHead.setImageResource(fruit.getRes());
        holder.tvTitle.setText(video.getTitle());
        Glide.with(mContext).load(video.getCoverUrl()).into(holder.ivHead);

        holder.ivHead.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("ResourceType")
            @Override
            public void onClick(View view) {
//                Intent intent = new Intent(mContext, WebSnifferActivity.class);
//                intent.putExtra("key_string", video.getLink());
//                intent.putExtra("key_boolean", true);
//                mContext.startActivity(intent);

                Intent intent = new Intent(mContext, DetailActivity.class);
                intent.putExtra("key_string", "");
                intent.putExtra("key_string_one", video.getLink());
                intent.putExtra("key_string_two", video.getTitle());
                intent.putExtra("key_string_4", video.getCoverUrl());
                mContext.startActivity(intent);

            }
        });

    }

    //返回RecyclerView的子项数目
    @Override
    public int getItemCount() {
        return mVideoParcelList.size();
    }


    public void add(List<VideoParcel> list){
        mVideoParcelList.addAll(list);
        notifyDataSetChanged();
    }


}