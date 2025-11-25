package com.example.whale.fragment;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public abstract class BaseFragment extends Fragment {

    protected Boolean isInitData = false; //标志位,判断数据是否初始化
    protected Boolean isVisibleToUser = false; //标志位,判断fragment是否可见
    protected Boolean isPrepareView = false; //标志位,判断view已经加载完成 避免空指针操作
    /**
     * 表示是否已经加载过了
     */
//    private boolean isLoaded = false;
    /**
     * 表示是否可见
     */
//    private boolean isVisible = false;


    protected View mRootView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (mRootView == null) {
            mRootView = inflater.inflate(getLayoutId(), container, false);
            initView();
        }
        return mRootView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        isPrepareView=true;//此时view已经加载完成，设置其为true
    }
    /**
     * 懒加载方法
     */
    public void lazyInitData(){
//        Log.e("isInitData", String.valueOf(isInitData));
//        Log.e("isVisibleToUser", String.valueOf(isVisibleToUser));
//        Log.e("isPrepareView", String.valueOf(isPrepareView));
        if(!isInitData && isVisibleToUser && isPrepareView){//如果数据还没有被加载过，并且fragment已经可见，view已经加载完成
            initData();//加载数据
            isInitData=true;//是否已经加载数据标志重新赋值为true
        }
    }


    @Override
    public void onResume() {
        super.onResume();
        isVisibleToUser = true;
        lazyInitData();
    }



    @Override
    public void onDestroy() {
        super.onDestroy();
        isVisibleToUser = false;
        isPrepareView = false;
    }
//————————————————
//    版权声明：本文为CSDN博主「明天的增加」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//    原文链接：https://blog.csdn.net/studyofandroid/article/details/108851275


//    @Override
//    public void setUserVisibleHint(boolean isVisibleToUser) {
//        super.setUserVisibleHint(isVisibleToUser);
//        Log.e("setUserVisibleHint：","setUserVisibleHint");
//        this.isVisibleToUser=isVisibleToUser;//将fragment是否可见值赋给标志isVisibleToUser
//        lazyInitData();//懒加载
//
//    }

    /**
     * fragment生命周期中onViewCreated之后的方法 在这里调用一次懒加载 避免第一次可见不加载数据
     * @param savedInstanceState
     */
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        lazyInitData();//懒加载
    }

    /**
     * 由子类实现
     * @return 返回子类的布局id
     */
    public abstract int getLayoutId();

    /**
     * 加载数据的方法，由子类实现
     */
    public abstract void initData();

    protected abstract void initView();



    public void showToastSync(String msg) {
        Looper.prepare();
        Toast.makeText(getActivity(), msg, Toast.LENGTH_SHORT).show();
        Looper.loop();
    }
}
