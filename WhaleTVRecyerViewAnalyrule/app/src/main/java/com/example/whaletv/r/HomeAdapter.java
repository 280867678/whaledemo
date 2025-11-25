package com.example.whaletv.r;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class HomeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<Home> mDataList;
    private LayoutInflater inflater;
    private Context mContext;

    public HomeAdapter(List<Home> list, GridLayoutManager gridLayoutManager, Context context) {
        this.mDataList = list;
        mContext = context;
        inflater = LayoutInflater.from(mContext);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xing.mita.movie.adapter.HomeAdapter.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                return HomeAdapter.this.getItemViewType(i) == 0 ? 3 : 1;
            }
        });
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder viewHolder = null;
        switch (viewType) {
            case 0:
                viewHolder = new ViewHolderindex(inflater.inflate(R.layout.item_index_list, parent, false));
                break;
            case 1:
                viewHolder = new ViewHoldervideo(inflater.inflate(R.layout.item_video_list, parent, false));
                break;
        }
        return viewHolder;

    }

    @Override
    public int getItemViewType(int position) {

        if (mDataList.get(position).getItemType() == 0) {
            return 0;
        } else {//(mDataList.get(position).getItemType() == 1)
            return 1;
        }
//            return 0;

    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int itemType = getItemViewType(position);
        if (itemType == 0) {
            ViewHolderindex vh = (ViewHolderindex)holder;
            vh.tvTitle.setText(mDataList.get(position).getTitle());
//            vh.ivIcon.setBackgroundResource(mDataList.get(position).getTitleIcon());
            vh.tvMore.setText("更多-->");
//            vh.tvWebName.setText("[ getWenUrl() ]");
            Log.e("getMoreIcon:", String.valueOf(mDataList.get(position).getMoreIcon()));
            if (mDataList.get(position).getMoreIcon() != 0) {
                vh.ivIcon.setBackgroundResource(mDataList.get(position).getMoreIcon());
            }
        } else {
            ViewHoldervideo vh = (ViewHoldervideo)holder;
            vh.tvTitle.setText(mDataList.get(position).getContentName());
            vh.tvActor.setText(mDataList.get(position).getContentLabel());
            vh.ivGallery.setRectAdius((int) (3 * Resources.getSystem().getDisplayMetrics().density));
            Glide.with(mContext).load(mDataList.get(position).getContentPic()).into(vh.ivGallery);
        }


    }


    @Override
    public int getItemCount() {
        if (mDataList == null) {
            return 0;
        }
        return mDataList.size();
    }

    public class ViewHolderindex extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_icon)
        public ImageView ivIcon;
        @BindView(R.id.tv_title)
        public TextView tvTitle;
        @BindView(R.id.tv_web_name)
        public TextView tvWebName;
        @BindView(R.id.tv_more)
        public TextView tvMore;
        public ViewHolderindex(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }


    public class ViewHoldervideo extends RecyclerView.ViewHolder {
        @BindView(R.id.iv_gallery)
        public RoundImageView ivGallery;
        @BindView(R.id.tv_actor)
        public TextView tvActor;
        @BindView(R.id.tv_title)
        public TextView tvTitle;

        public ViewHoldervideo(View view) {
            super(view);
            ButterKnife.bind(this, view);

        }
    }


}
