package com.example.whaletv;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.whaletv.adapter.MyViewPagerAdapter;
import com.example.whaletv.fragment.IndexFragment;
import com.example.whaletv.view.DialogLines;
import com.example.whaletv.view.GenreParcel;
import com.example.whaletv.view.MyDialogLines;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MainActivity extends AppCompatActivity {
    @BindView(R.id.rlyt_top_bar)
    public RelativeLayout rlytTopBar;
    @BindView(R.id.tv_line)
    public TextView tvLine;
    @BindView(R.id.popup_menu)
    public TextView pm;


    @BindView(R.id.viewpager)
    public ViewPager viewpager;
    @BindView(R.id.llyt_line)
    public LinearLayout llytLine;
    public SparseArray<Fragment> listFragment = new SparseArray<>();
    MyViewPagerAdapter myViewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ButterKnife.bind(this);

        IndexFragment indexFragment = new IndexFragment();
        this.listFragment.put(0, indexFragment);
        myViewPagerAdapter = new MyViewPagerAdapter(getSupportFragmentManager(), this.listFragment);
        pm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                showPopMenu();
            }
        });
        this.viewpager.setOffscreenPageLimit(5);
        this.viewpager.setAdapter(this.myViewPagerAdapter);
//        this.tablayout.setupWithViewPager(this.viewpager);
        this.viewpager.setCurrentItem(0);
        String webSourceSiteName;
            if(APP.ListWebSourceIndexData.size() >0){
                 webSourceSiteName = APP.ListWebSourceIndexData.get(0).getWebSourceSiteName();
            }else {
                webSourceSiteName = "获取失败！";
            }

            if (!TextUtils.isEmpty(webSourceSiteName) ) {
                this.tvLine.setText(webSourceSiteName);

                this.tvLine.setTextColor(ContextCompat.getColor(this, R.color.colorPrimary));
                tvLine.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Toast.makeText(getApplicationContext(),"Fuck",Toast.LENGTH_LONG).show();
                    }
                });
                this.llytLine.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        new DialogLines(MainActivity.this, new MyDialogLines() {
                            @Override
                            public void show(DialogLines dialogLines, GenreParcel genreParcel, int i) {
                                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            StringBuilder sb = new StringBuilder();
                                sb.append("是否删除自定义网站 ");
                                sb.append(genreParcel.getName());
                                sb.append(" ？");
                                builder.setMessage(sb.toString())
                                        .setPositiveButton("删除", new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialogInterface, int i) {
                                                genreParcel.getLink();
                                                Toast.makeText(getApplicationContext(),genreParcel.getLink(),Toast.LENGTH_LONG).show();
                                                dialogInterface.dismiss();
                                            }
                                        })
                                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialogInterface, int i) {
                                                dialogInterface.dismiss();
                                            }
                                        })
                                        .create()
                                        .show();
                            }
                        });
                    }
                });
            }

//        this.llytLine.setOnClickListener(new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww());
    }


    /**
     * 播放源菜单
     */
    private void showPopMenu() {
        PopupMenu popupMenu = new PopupMenu(getApplicationContext(),llytLine);
        final Menu sourceMenu = popupMenu.getMenu();
        int size = APP.ListWebSourceIndexData.size();
        for (int i = 0; i < size; i++) {
            sourceMenu.add(Menu.NONE, Menu.FIRST + i, i, APP.ListWebSourceIndexData.get(i).getWebIndexUrl());
        }
        popupMenu.setOnDismissListener(new PopupMenu.OnDismissListener() {
            @Override
            public void onDismiss(PopupMenu menu) {
                tvLine.setText("切换源");
            }
        });
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int i = item.getItemId() - 1;
                tvLine.setText(APP.ListWebSourceIndexData.get(i).getWebSourceSiteName());
                return true;
            }

        });

        popupMenu.show();
    }






//    public class MyDialogLines implements DialogLines.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
//
//        /* renamed from: me.tvspark.view.fragment.MainFragment$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww */
//        /* loaded from: classes3.dex */
//        public class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements DialogInterface.OnClickListener {
//            public final /* synthetic */ DialogLines Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//            public final /* synthetic */ GenreParcel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
//
//            public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(C0318Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww c0318Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww, GenreParcel genreParcel, DialogLines dialogLines) {
//                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = genreParcel;
//                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = dialogLines;
//            }
//
//            @Override // android.content.DialogInterface.OnClickListener
//            public void onClick(DialogInterface dialogInterface, int i) {
//                r40.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getLink());
//                if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.isAppLine()) {
//                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1);
//                }
//            }
//        }
//
//        /* renamed from: me.tvspark.view.fragment.MainFragment$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww$Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww  reason: collision with other inner class name */
//        /* loaded from: classes3.dex */
//        public class DialogInterface$OnClickListenerC0319Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww implements DialogInterface.OnClickListener {
//            public DialogInterface$OnClickListenerC0319Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(C0318Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww c0318Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) {
//            }
//
//            @Override // android.content.DialogInterface.OnClickListener
//            public void onClick(DialogInterface dialogInterface, int i) {
//                dialogInterface.dismiss();
//            }
//        }
//
//        public C0318Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
//        }
//
//        @Override // me.tvspark.widget.dialog.DialogLines.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww
//        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogLines dialogLines, GenreParcel genreParcel, int i) {
//            AlertDialog.Builder builder = new AlertDialog.Builder(MainFragment.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww);
//            StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("是否删除自定义网站 ");
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(genreParcel.getName());
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(" ？");
//            builder.setMessage(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toString()).setPositiveButton("删除", new Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, genreParcel, dialogLines)).setNegativeButton("取消", new DialogInterface$OnClickListenerC0319Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this)).create().show();
//        }
//    }


}