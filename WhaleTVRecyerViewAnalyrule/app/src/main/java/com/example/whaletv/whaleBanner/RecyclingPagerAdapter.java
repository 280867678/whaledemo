package com.example.whaletv.whaleBanner;


import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.example.whaletv.R;

/* loaded from: classes2.dex */
public abstract class RecyclingPagerAdapter extends PagerAdapter {
    public final RecycleBin Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public RecyclingPagerAdapter() {
        RecycleBin recycleBinVar = new RecycleBin();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = recycleBinVar;
        SparseArray<View>[] sparseArrayArr = new SparseArray[1];
        for (int i = 0; i < 1; i++) {
            sparseArrayArr[i] = new SparseArray<>();
        }
        recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 1;
        recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = sparseArrayArr[0];
        recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = sparseArrayArr;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        RecycleBin recycleBinVar = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        (recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 1 ? recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww : recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww[0]).put(i, view);
        view.setAccessibilityDelegate(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        View view = null;
        SparseArray<View> sparseArray;
        BannerImgAdapter bannerImgAdapter;
//        View view2 = null;
        BannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        RecycleBin recycleBinVar = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        if (recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 1) {
            sparseArray = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        } else {
            SparseArray<View>[] sparseArrayArr = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            if (sparseArrayArr.length <= 0) {
//                view = null;
                bannerImgAdapter = (BannerImgAdapter) this;
                if (view == null) {
                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new BannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
                    view = LayoutInflater.from(bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww).inflate(R.layout.item_banner_img, viewGroup, false);
                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (ImageView) view.findViewById(R.id.imageview);
                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (FrameLayout) view.findViewById(R.id.flyt_ad);
                    view.setTag(wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                } else {
//                    view2 = view;
                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (BannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) view.getTag();
                }
                if (i < bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.size()) {
                    if (bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i) == null ) {
                        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setVisibility(View.GONE);
                        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setVisibility(View.VISIBLE);
//                        wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.setOnClickListener(new hm0(bannerImgAdapter, i));
                        if (bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i) == null || TextUtils.isEmpty(bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getLink())) {
                            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
                        } else {
                            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i).getCoverUrl(), wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwww, (int) R.drawable.bg_place_holder_horizontal_small);
                        }
                    } else {

                    }
                }
                viewGroup.addView(view);
                return view;
            }
            sparseArray = sparseArrayArr[0];
        }
        view = RecycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sparseArray, i);

        viewGroup.addView(view);
        return view;




//        View view;
//        RecycleBin recycleBin = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//        if (recycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == 1) {
//            view = RecycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, i);
//        } else if (recycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.length > 0) {
//            view = RecycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recycleBin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww[0], i);
//        } else {
//            view = null;
//        }
//
//        BannerImgAdapter bannerImgAdapter;
//        bannerImgAdapter = (BannerImgAdapter) this;
//        View view2 = LayoutInflater.from(bannerImgAdapter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww).inflate(R.layout.item_banner_img, viewGroup, false);
////                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (ImageView) view2.findViewById(R.id.imageview);
////                    wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = (FrameLayout) view2.findViewById(R.id.flyt_ad);
////                    view2.setTag(wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
////        View view2 = a(i, view, viewGroup);
//        viewGroup.addView(view2);
//        return view2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        RecycleBin recycleBinVar = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        View[] viewArr = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        int[] iArr = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        boolean z = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww > 1;
        SparseArray<View> sparseArray = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        for (int length = viewArr.length - 1; length >= 0; length--) {
            View view = viewArr[length];
            if (view != null) {
                int i = iArr[length];
                viewArr[length] = null;
                iArr[length] = -1;
                if (i >= 0) {
                    if (z) {
                        sparseArray = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww[i];
                    }
                    sparseArray.put(length, view);
                    view.setAccessibilityDelegate(null);
                }
            }
        }
        int length2 = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.length;
        int i2 = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        SparseArray<View>[] sparseArrayArr = recycleBinVar.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        for (int i3 = 0; i3 < i2; i3++) {
            SparseArray<View> sparseArray2 = sparseArrayArr[i3];
            int size = sparseArray2.size();
            int i4 = size - length2;
            int i5 = size - 1;
            int i6 = 0;
            while (i6 < i4) {
                sparseArray2.remove(sparseArray2.keyAt(i5));
                i6++;
                i5--;
            }
        }
        super.notifyDataSetChanged();
    }







    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, ImageView imageView) {
        if (imageView == null) {
            return;
        }
        Glide.with(context).asBitmap().load(Integer.valueOf((int) R.drawable.bg_place_holder_horizontal_small)).thumbnail().into(imageView);

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, ImageView imageView, String str2, int i) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        Glide.with(context).asBitmap().load(Integer.valueOf((int) R.drawable.bg_place_holder_horizontal_small)).thumbnail().into(imageView);

//        Kkkkkkkkkkkkkkkk<Bitmap> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = Kkkkkkkkkkkkkkkkkkk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
//        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.Kkkkkkkkkkkkkkkkkkkkkkkk = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, str2);
//        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.Kkkkkkkkkkkkkkkkkkkkk = true;
//        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(i).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView);
    }


}

