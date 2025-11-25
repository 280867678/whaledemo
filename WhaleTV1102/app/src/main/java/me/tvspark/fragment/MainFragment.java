package me.tvspark.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.androidkun.xtablayout.XTabLayout;
import com.jaeger.library.StatusBarUtil;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.litepal.LitePal;
import org.litepal.crud.callback.FindCallback;

import butterknife.BindView;
import butterknife.ButterKnife;
import me.tvspark.CApplication;
import me.tvspark.R;
import me.tvspark.adapter.MyViewPagerAdapter;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.VersionParcel;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.dialog.DialogLines;
import me.tvspark.module.WebSourceManager;

public class MainFragment extends Fragment {
    public CategoryFragment Wwwwwwwwwwwwwwwww;
    public CategoryFragment Wwwwwwwwwwwwwwwwww;
    public CategoryFragment Wwwwwwwwwwwwwwwwwww;
    public CategoryFragment Wwwwwwwwwwwwwwwwwwww;
    public IndexFragment Wwwwwwwwwwwwwwwwwwwww;
    public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww Wwwwwwwwwwwwwwwwwwwwwwww;
    @BindView(R.id.llyt_line)
    public LinearLayout llytLine;
    @BindView(R.id.rlyt_top_bar)
    public RelativeLayout rlytTopBar;
    @BindView(R.id.tablayout)
    public XTabLayout tablayout;
    @BindView(R.id.tv_line)
    public TextView tvLine;
    @BindView(R.id.viewpager)
    public ViewPager viewpager;
    public SparseArray<Fragment> Wwwwwwwwwwwwwwwwwwwwwww = new SparseArray<>();
    public String[] Wwwwwwwwwwwwwwwwwwwwww = {"首页", "电影", "剧集", "综艺", "动漫"};


    public MainFragment() {
        // Required empty public constructor
    }

    public static MainFragment newInstance(String param1, String param2) {
        MainFragment fragment = new MainFragment();

        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_main, container, false);
        ButterKnife.bind(this,v);
        EventBus.getDefault().register(this);
        return v;
    }

    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww extends MyViewPagerAdapter {
        public /* synthetic */ Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager, SparseArray sparseArray) {
            super(fragmentManager, sparseArray);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return MainFragment.this.Wwwwwwwwwwwwwwwwwwwwww[i];
        }
    }

    private static int getStatusBarHeight(Context context) {
        // 获得状态栏高度
        int resourceId = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return context.getResources().getDimensionPixelSize(resourceId);
    }
    public static int dpx(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        //        设置状态栏全透明
//        StatusBarUtil.setTransparent(getActivity());
        this.rlytTopBar.getLayoutParams().height =getStatusBarHeight(getActivity()) + dpx(45);
        this.rlytTopBar.setPadding(0, getStatusBarHeight(getActivity()), 0, 0);

//        this.rlytTopBar.getLayoutParams().height = ds0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww) + r40.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(45);
//        this.rlytTopBar.setPadding(0, ds0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww), 0, 0);
        IndexFragment indexFragment = new IndexFragment();
        this.Wwwwwwwwwwwwwwwwwwwww = indexFragment;
        this.Wwwwwwwwwwwwwwwwwwwwwww.put(0, indexFragment);
       tablayout.addTab(tablayout.newTab().setText(this.Wwwwwwwwwwwwwwwwwwwwww[0]));
        CategoryFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1);
        this.Wwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
        this.Wwwwwwwwwwwwwwwwwwwwwww.put(1, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2);
        tablayout.addTab(tablayout.newTab().setText(this.Wwwwwwwwwwwwwwwwwwwwww[1]));
        CategoryFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3 = CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2);
        this.Wwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3;
        this.Wwwwwwwwwwwwwwwwwwwwwww.put(2, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3);
        tablayout.addTab(tablayout.newTab().setText(this.Wwwwwwwwwwwwwwwwwwwwww[2]));
        CategoryFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4 = CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3);
        this.Wwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4;
        this.Wwwwwwwwwwwwwwwwwwwwwww.put(3, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4);
        tablayout.addTab(tablayout.newTab().setText(this.Wwwwwwwwwwwwwwwwwwwwww[3]));
        CategoryFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww5 = CategoryFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4);
        this.Wwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww5;
        this.Wwwwwwwwwwwwwwwwwwwwwww.put(4, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww5);
        tablayout.addTab(tablayout.newTab().setText(this.Wwwwwwwwwwwwwwwwwwwwww[4]));
        this.Wwwwwwwwwwwwwwwwwwwwwwww = new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getChildFragmentManager(), this.Wwwwwwwwwwwwwwwwwwwwwww);
        this.viewpager.setOffscreenPageLimit(5);
        this.viewpager.setAdapter(this.Wwwwwwwwwwwwwwwwwwwwwwww);
        this.tablayout.setupWithViewPager(this.viewpager);
        this.viewpager.setCurrentItem(0);
//        if (WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() != null) {
//            String webSourceSiteName = WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww().getWebSourceSiteName();
//            if (!TextUtils.isEmpty(webSourceSiteName)) {
//                this.tvLine.setText(webSourceSiteName);
//                textView = this.tvLine;
//                color = ContextCompat.getColor(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww, R.color.colorPrimary);
//                textView.setTextColor(color);
//                this.llytLine.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww());
//            }
//        }

        tvLine.setTextColor(ContextCompat.getColor(getContext(), R.color.red));
        this.llytLine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new DialogLines(getActivity(),new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww()).show();
            }
        });
        tvLine.setText("镜看看");
    }




    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWebSourceChange(ChangeBaseUrlEvent changeBaseUrlEvent) {

        this.tvLine.setText(changeBaseUrlEvent.getWebSourceSiteName());
        this.tvLine.setTextColor(ContextCompat.getColor(getContext(), R.color.colorPrimary));
    }

    public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements DialogLines.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        @Override
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogLines dialogLines, GenreParcel genreParcel, int i) {
            Toast.makeText(getContext(), ""+genreParcel.getName(), Toast.LENGTH_SHORT).show();
//            AlertDialog.Builder builder = new AlertDialog.Builder(MainFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//            StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("是否删除自定义网站 ");
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(genreParcel.getName());
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(" ？");
//            builder.setMessage(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toString()).setPositiveButton("删除", new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, genreParcel, dialogLines)).setNegativeButton("取消", new DialogInterface$OnClickListenerC0319Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)).create().show();
        }
    }







}