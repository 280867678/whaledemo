package com.example.whaletv.util;

import android.text.TextUtils;

import java.util.List;

public class nn0 {

//    public final /* synthetic */ AnalyzeIndex analyzeIndex;
//    public final /* synthetic */ List list;
//    public final /* synthetic */ int[] intList;
//    public final /* synthetic */ Object obj;
//    public final /* synthetic */ AnalyzeRule analyzeRule;
//    public final /* synthetic */ VideoParcel videoParcel;
//
//    public nn0(AnalyzeIndex analyzeIndexVar, VideoParcel videoParcel, AnalyzeRule analyzeRule, Object obj, int[] iArr, List list) {
//        this.analyzeIndex = analyzeIndexVar;
//        this.videoParcel = videoParcel;
//        this.analyzeRule = analyzeRule;
//        this.obj = obj;
//        this.intList = iArr;
//        this.list = list;
//    }
//
//    @Override // org.litepal.crud.callback.FindCallback
//    public void onFinish(Boolean bool) {
//        VideoParcel videoParcel;
//        StringBuilder sb;
//        VideoParcel videoParcel2;
//        StringBuilder sb2;
//        if (bool.booleanValue()) {
//            return;
//        }
//        VideoParcel videoParcel3 = this.videoParcel;
//        videoParcel3.setLink(this.analyzeIndex.analyzeIndex.getIndexBannerLinkPrefix() + this.analyzeRule.setContent(this.obj).getString(this.analyzeIndex.analyzeIndex.getRuleIndexBannerLink()));
//        try {
//            if (!this.videoParcel.getLink().startsWith("http") && !TextUtils.isEmpty(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl())) {
//                if (this.videoParcel.getLink().startsWith("/")) {
//                    videoParcel2 = this.videoParcel;
//                    sb2 = new StringBuilder();
//                    sb2.append(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl());
//                    sb2.append(this.videoParcel.getLink());
//                } else {
//                    videoParcel2 = this.videoParcel;
//                    sb2 = new StringBuilder();
//                    sb2.append(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl());
//                    sb2.append("/");
//                    sb2.append(this.videoParcel.getLink());
//                }
//                videoParcel2.setLink(sb2.toString());
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        this.videoParcel.setCoverUrl(gp0.videoParcel(this.analyzeIndex.analyzeIndex.getIndexBannerCoverPrefix(), this.analyzeRule.setContent(this.obj).getString(this.analyzeIndex.analyzeIndex.getRuleIndexBannerCover())));
//        try {
//            if (!this.videoParcel.getCoverUrl().startsWith("http") && !TextUtils.isEmpty(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl())) {
//                if (this.videoParcel.getCoverUrl().startsWith("/")) {
//                    videoParcel = this.videoParcel;
//                    sb = new StringBuilder();
//                    sb.append(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl());
//                    sb.append(this.videoParcel.getCoverUrl());
//                } else {
//                    videoParcel = this.videoParcel;
//                    sb = new StringBuilder();
//                    sb.append(this.analyzeIndex.analyzeIndex.getWebSourceBaseUrl());
//                    sb.append("/");
//                    sb.append(this.videoParcel.getCoverUrl());
//                }
//                videoParcel.setCoverUrl(sb.toString());
//            }
//        } catch (Exception e2) {
//            e2.printStackTrace();
//        }
//        if (TextUtils.isEmpty(this.videoParcel.getCoverUrl())) {
//            return;
//        }
//        int[] iArr = this.intList;
//        iArr[0] = iArr[0] + 1;
//        this.list.add(this.videoParcel);
//    }
//
    
}
