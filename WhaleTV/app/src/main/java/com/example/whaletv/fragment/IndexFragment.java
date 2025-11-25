package com.example.whaletv.fragment;

import android.content.res.Resources;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.whaletv.R;
//import com.example.whaletv.adapter.IndexListAdapter;
import com.example.whaletv.adapter.IndexAdapter;
import com.example.whaletv.bean.IndexParcel;
import com.example.whaletv.bean.VideoParcel;
import com.example.whaletv.model.AnalyzeRule;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.orhanobut.logger.Logger;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link IndexFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class IndexFragment extends Fragment {
    @BindView(R.id.llyt_error)
    public LinearLayout llytError;
    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerView;
    @BindView(R.id.refresh_layout)
    public SwipeRefreshLayout mRefreshLayout;
    @BindView(R.id.rlyt_bg)
    public RelativeLayout rlytBg;
    @BindView(R.id.tv_change_web)
    public TextView tvChangeWeb;
    @BindView(R.id.tv_go_origin_web)
    public TextView tvGoOriginWeb;
    @BindView(R.id.tv_retry)
    public TextView tvRetry;
    IndexAdapter adapter;

    private View mView;
    //    public IndexListAdapter Wwwwwwwwwwwwwwwwwwwwww;
    public List<IndexParcel> Wwwwwwwwwwwwwwwwwwwww = new ArrayList();

    public IndexFragment() {
        // Required empty public constructor
    }


    public static IndexFragment newInstance(String param1, String param2) {
        IndexFragment fragment = new IndexFragment();
//        Bundle args = new Bundle();
//        args.putString(ARG_PARAM1, param1);
//        args.putString(ARG_PARAM2, param2);
//        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        if (getArguments() != null) {
//            mParam1 = getArguments().getString(ARG_PARAM1);
//            mParam2 = getArguments().getString(ARG_PARAM2);
//        }
        Log.e("onCreate", "onCreate");


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        this.mView = inflater.inflate(R.layout.fragment_index, container, false);
        ButterKnife.bind(this, this.mView);
        Log.e("onCreateView", "onCreateView");

        return mView;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.e("onViewCreated", "onViewCreated");
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Log.e("onActivityCreated", "onActivityCreated");
        initView();
    }

    private void initView() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mRefreshLayout.getLayoutParams();
        layoutParams.setMargins((int) (5 * Resources.getSystem().getDisplayMetrics().density), 0, (int) (5 * Resources.getSystem().getDisplayMetrics().density), 0);
        this.mRefreshLayout.setLayoutParams(layoutParams);
        this.mRecyclerView.setItemAnimator(null);
//        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
//        linearLayoutManager.setOrientation(1);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(),3));
//        IndexListAdapter indexListAdapter = new IndexListAdapter(getContext(), new ArrayList());
//        this.Wwwwwwwwwwwwwwwwwwwwww = indexListAdapter;
        adapter = new IndexAdapter(getContext());
        this.mRecyclerView.setAdapter(adapter);
        initData();
    }

    private void initData() {
        OkGo.<String>get("https://www.pianmas.com")
                .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str1 = response.body();
//                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = str1;
                        List<Object> elements;
                        int i;
//                        IndexParcel indexParcel;
//                        int i2;
                        int i3;
                        int[] iArr;
                        String str;
                        String str2 = "";
//                        ArrayList arrayList = new ArrayList();

                        char c = 0;


                        AnalyzeRule analyzeRule = new AnalyzeRule();
                        List<Object> elements2 = analyzeRule.setContent(str1).getElements("class.stui-vodlist clearfix.0@class.stui-vodlist__box");
                        ArrayList arrayList2 = new ArrayList();
//                        IndexParcel indexParcel2 = new IndexParcel();
                        if (elements2 != null && elements2.size() > 0) {
                            int[] iArr2 = {0};
                            int i4 = 0;
                            while (i4 < elements2.size()) {
                                if (iArr2[c] >= 8) {
                                    str = str2;
                                    i3 = i4;
                                    iArr = iArr2;
                                } else {
                                    VideoParcel videoParcel = new VideoParcel();
                                    Object obj = elements2.get(i4);
                                    videoParcel.setTitle(analyzeRule.setContent(obj).getString("tag.a.0@title").replaceAll("^\\[", str2).replaceAll("]$", str2));
                                    i3 = i4;
                                    iArr = iArr2;
                                    str = str2;
//                                            gp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel.getTitle(), new nn0(this, videoParcel, analyzeRule, obj, iArr2, arrayList2));



                                    /**
                                     *
                                     */

                                    videoParcel.setLink("https://www.pianmas.com" + analyzeRule.setContent(obj).getString("tag.a.0@href"));
                                    try {
                                        if (!videoParcel.getLink().startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                                            StringBuilder sb2;
                                            if (videoParcel.getLink().startsWith("/")) {
                                                videoParcel = videoParcel;
                                                sb2 = new StringBuilder();
                                                sb2.append("https://www.pianmas.com");
                                                sb2.append(videoParcel.getLink());
                                            } else {
                                                videoParcel = videoParcel;
                                                sb2 = new StringBuilder();
                                                sb2.append("https://www.pianmas.com");
                                                sb2.append("/");
                                                sb2.append(videoParcel.getLink());
                                            }
                                            videoParcel.setLink(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    videoParcel.setCoverUrl(analyzeRule.setContent(obj).getString("tag.a.0@data-original"));
                                    try {
                                        if (!videoParcel.getCoverUrl().startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                                            StringBuilder sb;
                                            if (videoParcel.getCoverUrl().startsWith("/")) {

                                                sb = new StringBuilder();
                                                sb.append("https://www.pianmas.com");
                                                sb.append(videoParcel.getCoverUrl());
                                            } else {

                                                sb = new StringBuilder();
                                                sb.append("https://www.pianmas.com");
                                                sb.append("/");
                                                sb.append(videoParcel.getCoverUrl());
                                            }
                                            videoParcel.setCoverUrl(sb.toString());
                                        }
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                    arrayList2.add(videoParcel);
///////////////////////////////////////////////////////////////////////////////////

                                }
                                i4 = i3 + 1;
                                iArr2 = iArr;
                                str2 = str;
                                c = 0;
                            }
                        }

                        String[] strArr = {"class.stui-vodlist clearfix.2@tag.li", "class.stui-vodlist clearfix.1@tag.li", "class.stui-vodlist clearfix.4@tag.li", "class.stui-vodlist clearfix.3@tag.li"};
//                                int[] iArr3 = {this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getIndex1VideoTypeId(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getIndex2VideoTypeId(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getIndex3VideoTypeId(), this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.getIndex4VideoTypeId()};
                        int i5 = 0;
                        for (int i6 = 4; i5 < i6; i6 = 4) {
                            if (TextUtils.isEmpty(strArr[i5]) || (elements = analyzeRule.setContent(str1).getElements(strArr[i5])) == null || elements.size() <= 0) {
                                i = i5;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                IndexParcel indexParcel4 = new IndexParcel();
                                int i7 = 0;
                                while (i7 < elements.size()) {
                                    VideoParcel videoParcel2 = new VideoParcel();
                                    Object obj2 = elements.get(i7);
                                    videoParcel2.setTitle(analyzeRule.setContent(obj2).getString("tag.a.0@title"));
                                    ArrayList arrayList4 = arrayList3;
//                                    gp0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel2.getTitle(), new on0(this, videoParcel2, analyzeRule, obj2, arrayList4));
                                    /**
                                     *
                                     */
                                    videoParcel2.setLink("https://www.pianmas.com" + analyzeRule.setContent(obj2).getString("tag.a.0@href"));
                                    try {
                                        if (!videoParcel2.getLink().startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                                            StringBuilder sb2;
                                            if (videoParcel2.getLink().startsWith("/")) {

                                                sb2 = new StringBuilder();
                                                sb2.append("https://www.pianmas.com");
                                                sb2.append(videoParcel2.getLink());
                                            } else {

                                                sb2 = new StringBuilder();
                                                sb2.append("https://www.pianmas.com");
                                                sb2.append("/");
                                                sb2.append(videoParcel2.getLink());
                                            }
                                            videoParcel2.setLink(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    videoParcel2.setCoverUrl(analyzeRule.setContent(obj2).getString("tag.a.0@data-original"));
                                    try {
                                        if (!videoParcel2.getCoverUrl().startsWith("http") && !TextUtils.isEmpty("https://www.pianmas.com")) {
                                            StringBuilder sb;
                                            if (videoParcel2.getCoverUrl().startsWith("/")) {

                                                sb = new StringBuilder();
                                                sb.append("https://www.pianmas.com");
                                                sb.append(videoParcel2.getCoverUrl());
                                            } else {

                                                sb = new StringBuilder();
                                                sb.append("https://www.pianmas.com");
                                                sb.append("/");
                                                sb.append(videoParcel2.getCoverUrl());
                                            }
                                            videoParcel2.setCoverUrl(sb.toString());
                                        }
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                    arrayList2.add(videoParcel2);
///////////////////////////////////////////////////////////////////////////////////
                                    i7++;
//                                    i5 = i5;
                                    arrayList3 = arrayList4;
//                                    indexParcel4 = indexParcel4;
//                                    elements = elements;
                                }

                                i = i5;


                            }
                            i5 = i + 1;
                        }


                        adapter.add(arrayList2);
                        adapter.notifyDataSetChanged();
                    }
                });


    }
}