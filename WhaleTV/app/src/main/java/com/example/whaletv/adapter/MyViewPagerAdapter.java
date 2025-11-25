package com.example.whaletv.adapter;

import android.util.SparseArray;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;



/* loaded from: classes2.dex */
public class MyViewPagerAdapter extends FragmentPagerAdapter {
    public SparseArray<Fragment> Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    public MyViewPagerAdapter(FragmentManager fragmentManager, SparseArray<Fragment> sparseArray) {
        super(fragmentManager);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new SparseArray<>();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = sparseArray;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        return (Fragment) super.instantiateItem(viewGroup, i);
    }
}
